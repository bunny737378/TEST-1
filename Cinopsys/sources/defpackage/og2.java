package defpackage;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class og2 {
    public static final og2 c = new og2();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap map, ng2 ng2Var, cs7 cs7Var, Class cls) {
        cs7 cs7Var2 = (cs7) map.get(ng2Var);
        if (cs7Var2 == null) {
            map.put(ng2Var, cs7Var);
            return;
        }
        if (cs7Var == cs7Var2) {
            return;
        }
        String name = ng2Var.b.getName();
        String name2 = cls.getName();
        ds.i(bjb.t(tb2.t("Method ", name, " in ", name2, " already declared with different @OnLifecycleEvent value: previous value "), String.valueOf(cs7Var2), ", new value ", String.valueOf(cs7Var)));
    }

    public final mg2 a(Class cls, Method[] methodArr) {
        int i;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        HashMap map2 = this.a;
        if (superclass != null) {
            mg2 mg2VarA = (mg2) map2.get(superclass);
            if (mg2VarA == null) {
                mg2VarA = a(superclass, null);
            }
            map.putAll(mg2VarA.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            mg2 mg2VarA2 = (mg2) map2.get(cls2);
            if (mg2VarA2 == null) {
                mg2VarA2 = a(cls2, null);
            }
            for (Map.Entry entry : mg2VarA2.b.entrySet()) {
                b(map, (ng2) entry.getKey(), (cs7) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
            }
        }
        boolean z = false;
        for (Method method : methodArr) {
            roa roaVar = (roa) method.getAnnotation(roa.class);
            if (roaVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!ns7.class.isAssignableFrom(parameterTypes[0])) {
                        ds.i("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                    i = 1;
                }
                cs7 cs7VarValue = roaVar.value();
                if (parameterTypes.length > 1) {
                    if (!cs7.class.isAssignableFrom(parameterTypes[1])) {
                        ds.i("invalid parameter type. second arg must be an event");
                        return null;
                    }
                    if (cs7VarValue != cs7.ON_ANY) {
                        ds.i("Second arg is supported only for ON_ANY value");
                        return null;
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    ds.i("cannot have more than 2 params");
                    return null;
                }
                b(map, new ng2(i, method), cs7VarValue, cls);
                z = true;
            }
        }
        mg2 mg2Var = new mg2(map);
        map2.put(cls, mg2Var);
        this.b.put(cls, Boolean.valueOf(z));
        return mg2Var;
    }
}
