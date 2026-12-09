package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class pa5 {
    public static final WeakHashMap e = new WeakHashMap();
    public final boolean a;
    public final Field b;
    public final Method[] c;
    public final String d;

    public pa5(Field field, String str) {
        this.b = field;
        this.d = str == null ? null : str.intern();
        this.a = mn3.d(field.getType());
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder("set");
        String strSubstring = field.getName().substring(0, 1);
        int length = strSubstring.length();
        int i = 0;
        while (i < length) {
            char cCharAt = strSubstring.charAt(i);
            if (cCharAt >= 'a' && cCharAt <= 'z') {
                char[] charArray = strSubstring.toCharArray();
                while (i < length) {
                    char c = charArray[i];
                    if (c >= 'a' && c <= 'z') {
                        charArray[i] = (char) (c ^ ' ');
                    }
                    i++;
                }
                strSubstring = String.valueOf(charArray);
                break;
            }
            i++;
        }
        sb.append(strSubstring);
        String string = sb.toString();
        string = field.getName().length() > 1 ? string.concat(field.getName().substring(1)) : string;
        for (Method method : field.getDeclaringClass().getDeclaredMethods()) {
            if (method.getParameterTypes().length == 1) {
                if (method.getName().equals(string)) {
                    arrayList.add(0, method);
                } else if (u6e.p0(method.getName()).equals(u6e.p0(string))) {
                    arrayList.add(method);
                }
            }
        }
        this.c = (Method[]) arrayList.toArray(new Method[0]);
    }

    public static Object a(Field field, Object obj) {
        try {
            return field.get(obj);
        } catch (IllegalAccessException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public static pa5 b(Enum r3) {
        try {
            pa5 pa5VarC = c(r3.getClass().getField(r3.name()));
            qgl.r(pa5VarC != null, "enum constant missing @Value or @NullValue annotation: %s", r3);
            return pa5VarC;
        } catch (NoSuchFieldException e2) {
            w46.n(e2);
            return null;
        }
    }

    public static pa5 c(Field field) {
        String strValue = null;
        if (field == null) {
            return null;
        }
        WeakHashMap weakHashMap = e;
        synchronized (weakHashMap) {
            pa5 pa5Var = (pa5) weakHashMap.get(field);
            boolean zIsEnumConstant = field.isEnumConstant();
            if (pa5Var == null) {
                if (zIsEnumConstant) {
                    jwi jwiVar = (jwi) field.getAnnotation(jwi.class);
                    if (jwiVar != null) {
                        strValue = jwiVar.value();
                    } else if (((cka) field.getAnnotation(cka.class)) == null) {
                        return null;
                    }
                } else if (!Modifier.isStatic(field.getModifiers())) {
                    md7 md7Var = (md7) field.getAnnotation(md7.class);
                    if (md7Var == null) {
                        return null;
                    }
                    strValue = md7Var.value();
                    field.setAccessible(true);
                }
                if ("##default".equals(strValue)) {
                    strValue = field.getName();
                }
                pa5Var = new pa5(field, strValue);
                weakHashMap.put(field, pa5Var);
            }
            return pa5Var;
        }
    }

    public static void d(Field field, Object obj, Object obj2) {
        if (!Modifier.isFinal(field.getModifiers())) {
            try {
                field.set(obj, obj2);
                return;
            } catch (IllegalAccessException e2) {
                throw new IllegalArgumentException(e2);
            } catch (SecurityException e3) {
                throw new IllegalArgumentException(e3);
            }
        }
        Object objA = a(field, obj);
        if (obj2 == null) {
            if (objA == null) {
                return;
            }
        } else if (obj2.equals(objA)) {
            return;
        }
        StringBuilder sb = new StringBuilder("expected final value <");
        sb.append(objA);
        sb.append("> but was <");
        sb.append(obj2);
        String name = field.getName();
        String name2 = obj.getClass().getName();
        sb.append("> on ");
        sb.append(name);
        sb.append(" field in ");
        sb.append(name2);
        throw new IllegalArgumentException(sb.toString());
    }

    public final void e(Object obj, Object obj2) {
        for (Method method : this.c) {
            if (obj2 == null || method.getParameterTypes()[0].isAssignableFrom(obj2.getClass())) {
                try {
                    method.invoke(obj, obj2);
                    return;
                } catch (IllegalAccessException | InvocationTargetException unused) {
                    continue;
                }
            }
        }
        d(this.b, obj, obj2);
    }
}
