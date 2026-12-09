package defpackage;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes2.dex */
public abstract class mn3 {
    public static final ConcurrentHashMap a;

    static {
        Boolean bool = new Boolean(true);
        String str = new String();
        Character ch = new Character((char) 0);
        Byte b = new Byte((byte) 0);
        Short sh = new Short((short) 0);
        Integer num = new Integer(0);
        Float f = new Float(0.0f);
        Long l = new Long(0L);
        Double d = new Double(0.0d);
        BigInteger bigInteger = new BigInteger("0");
        BigDecimal bigDecimal = new BigDecimal("0");
        zs3 zs3Var = new zs3(false, 0L, null);
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        a = concurrentHashMap;
        concurrentHashMap.put(Boolean.class, bool);
        concurrentHashMap.put(String.class, str);
        concurrentHashMap.put(Character.class, ch);
        concurrentHashMap.put(Byte.class, b);
        concurrentHashMap.put(Short.class, sh);
        concurrentHashMap.put(Integer.class, num);
        concurrentHashMap.put(Float.class, f);
        concurrentHashMap.put(Long.class, l);
        concurrentHashMap.put(Double.class, d);
        concurrentHashMap.put(BigInteger.class, bigInteger);
        concurrentHashMap.put(BigDecimal.class, bigDecimal);
        concurrentHashMap.put(zs3.class, zs3Var);
    }

    public static Object a(Object obj) {
        Object objY;
        if (obj == null || d(obj.getClass())) {
            return obj;
        }
        if (obj instanceof yv5) {
            return ((yv5) obj).clone();
        }
        Class<?> cls = obj.getClass();
        if (cls.isArray()) {
            objY = Array.newInstance(cls.getComponentType(), Array.getLength(obj));
        } else if (obj instanceof ue0) {
            objY = ((ue0) obj).clone();
        } else {
            if ("java.util.Arrays$ArrayList".equals(cls.getName())) {
                Object[] array = ((List) obj).toArray();
                b(array, array);
                return Arrays.asList(array);
            }
            objY = qsh.y(cls);
        }
        b(obj, objY);
        return objY;
    }

    public static void b(Object obj, Object obj2) {
        jg2 jg2VarB;
        int i;
        Class<?> cls = obj.getClass();
        int i2 = 0;
        qgl.q(cls == obj2.getClass());
        if (cls.isArray()) {
            qgl.q(Array.getLength(obj) == Array.getLength(obj2));
            Iterator it = qsh.v(obj).iterator();
            while (it.hasNext()) {
                Array.set(obj2, i2, a(it.next()));
                i2++;
            }
            return;
        }
        if (Collection.class.isAssignableFrom(cls)) {
            Collection collection = (Collection) obj;
            if (ArrayList.class.isAssignableFrom(cls)) {
                ((ArrayList) obj2).ensureCapacity(collection.size());
            }
            Collection collection2 = (Collection) obj2;
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                collection2.add(a(it2.next()));
            }
            return;
        }
        boolean zIsAssignableFrom = yv5.class.isAssignableFrom(cls);
        if (zIsAssignableFrom) {
            jg2VarB = ((yv5) obj).u;
        } else {
            if (Map.class.isAssignableFrom(cls)) {
                if (!ue0.class.isAssignableFrom(cls)) {
                    Map map = (Map) obj2;
                    for (Map.Entry entry : ((Map) obj).entrySet()) {
                        map.put(entry.getKey(), a(entry.getValue()));
                    }
                    return;
                }
                ue0 ue0Var = (ue0) obj2;
                ue0 ue0Var2 = (ue0) obj;
                int i3 = ue0Var2.q;
                while (i2 < i3) {
                    Object obj3 = null;
                    if (i2 >= 0 && i2 < ue0Var2.q && (i = (i2 << 1) + 1) >= 0) {
                        obj3 = ue0Var2.t[i];
                    }
                    Object objA = a(obj3);
                    int i4 = ue0Var.q;
                    if (i2 < 0 || i2 >= i4) {
                        throw new IndexOutOfBoundsException();
                    }
                    int i5 = (i2 << 1) + 1;
                    if (i5 >= 0) {
                        Object obj4 = ue0Var.t[i5];
                    }
                    ue0Var.t[i5] = objA;
                    i2++;
                }
                return;
            }
            jg2VarB = jg2.b(cls, false);
        }
        Iterator it3 = jg2VarB.c.iterator();
        while (it3.hasNext()) {
            pa5 pa5VarA = jg2VarB.a((String) it3.next());
            if (!Modifier.isFinal(pa5VarA.b.getModifiers()) && (!zIsAssignableFrom || !pa5VarA.a)) {
                Object objA2 = pa5.a(pa5VarA.b, obj);
                if (objA2 != null) {
                    pa5VarA.e(obj2, a(objA2));
                }
            }
        }
    }

    public static boolean c(Object obj) {
        return obj != null && obj == a.get(obj.getClass());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean d(Class cls) {
        boolean z = cls instanceof WildcardType;
        Object obj = cls;
        if (z) {
            WildcardType wildcardType = (WildcardType) cls;
            Object[] lowerBounds = wildcardType.getLowerBounds();
            obj = lowerBounds.length != 0 ? lowerBounds[0] : wildcardType.getUpperBounds()[0];
        }
        if (obj instanceof Class) {
            Class cls2 = (Class) obj;
            if (cls2.isPrimitive() || cls2 == Character.class || cls2 == String.class || cls2 == Integer.class || cls2 == Long.class || cls2 == Short.class || cls2 == Byte.class || cls2 == Float.class || cls2 == Double.class || cls2 == BigInteger.class || cls2 == BigDecimal.class || cls2 == zs3.class || cls2 == Boolean.class) {
                return true;
            }
        }
        return false;
    }

    public static Map e(Object obj) {
        if (obj == null || c(obj)) {
            return Collections.EMPTY_MAP;
        }
        return obj instanceof Map ? (Map) obj : new wn3(obj, false);
    }

    public static Collection f(Type type) {
        if (type instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) type;
            Type[] lowerBounds = wildcardType.getLowerBounds();
            type = lowerBounds.length != 0 ? lowerBounds[0] : wildcardType.getUpperBounds()[0];
        }
        if (type instanceof ParameterizedType) {
            type = ((ParameterizedType) type).getRawType();
        }
        Class cls = type instanceof Class ? (Class) type : null;
        if (type != null && !(type instanceof GenericArrayType)) {
            if (cls == null) {
                w46.s("unable to create new instance of type: ", type);
                return null;
            }
            if (!cls.isArray() && !cls.isAssignableFrom(ArrayList.class)) {
                if (cls.isAssignableFrom(HashSet.class)) {
                    return new HashSet();
                }
                return cls.isAssignableFrom(TreeSet.class) ? new TreeSet() : (Collection) qsh.y(cls);
            }
        }
        return new ArrayList();
    }

    public static Map g(Class cls) {
        if (cls == null || cls.isAssignableFrom(ue0.class)) {
            return ue0.b();
        }
        return cls.isAssignableFrom(TreeMap.class) ? new TreeMap() : (Map) qsh.y(cls);
    }

    public static Object h(Class cls) {
        Object objY;
        ConcurrentHashMap concurrentHashMap = a;
        Object obj = concurrentHashMap.get(cls);
        if (obj != null) {
            return obj;
        }
        int i = 0;
        if (cls.isArray()) {
            Class componentType = cls;
            do {
                componentType = componentType.getComponentType();
                i++;
            } while (componentType.isArray());
            objY = Array.newInstance((Class<?>) componentType, new int[i]);
        } else if (cls.isEnum()) {
            pa5 pa5VarA = jg2.b(cls, false).a(null);
            Object[] objArr = {cls};
            if (pa5VarA == null) {
                vbd.s(i53.C("enum missing constant with @NullValue annotation: %s", objArr));
                return null;
            }
            Field field = pa5VarA.b;
            objY = Enum.valueOf(field.getDeclaringClass(), field.getName());
        } else {
            objY = qsh.y(cls);
        }
        Object objPutIfAbsent = concurrentHashMap.putIfAbsent(cls, objY);
        return objPutIfAbsent == null ? objY : objPutIfAbsent;
    }

    public static Serializable i(Type type, String str) {
        Serializable serializable;
        Integer num;
        int i;
        int i2;
        int i3;
        int i4;
        Integer numValueOf;
        Integer num2 = null;
        Class cls = type instanceof Class ? (Class) type : null;
        if (type != null && cls == null) {
            serializable = null;
        } else {
            if (cls == Void.class) {
                return null;
            }
            if (str == null || cls == null || cls.isAssignableFrom(String.class)) {
                return str;
            }
            if (cls == Character.class || cls == Character.TYPE) {
                if (str.length() == 1) {
                    return Character.valueOf(str.charAt(0));
                }
                w46.s("expected type Character/char but got ", cls);
                return null;
            }
            if (cls == Boolean.class || cls == Boolean.TYPE) {
                return Boolean.valueOf(str);
            }
            if (cls == Byte.class || cls == Byte.TYPE) {
                return Byte.valueOf(str);
            }
            if (cls == Short.class || cls == Short.TYPE) {
                return Short.valueOf(str);
            }
            if (cls == Integer.class || cls == Integer.TYPE) {
                return Integer.valueOf(str);
            }
            if (cls == Long.class || cls == Long.TYPE) {
                return Long.valueOf(str);
            }
            if (cls == Float.class || cls == Float.TYPE) {
                return Float.valueOf(str);
            }
            if (cls == Double.class || cls == Double.TYPE) {
                return Double.valueOf(str);
            }
            if (cls == zs3.class) {
                Matcher matcher = zs3.w.matcher(str);
                if (!matcher.matches()) {
                    throw new NumberFormatException("Invalid date/time format: ".concat(str));
                }
                int i5 = Integer.parseInt(matcher.group(1));
                int i6 = Integer.parseInt(matcher.group(2)) - 1;
                int i7 = Integer.parseInt(matcher.group(3));
                boolean z = matcher.group(4) != null;
                String strGroup = matcher.group(9);
                boolean z2 = strGroup != null;
                if (z2 && !z) {
                    throw new NumberFormatException("Invalid date/time format, cannot specify time zone shift without specifying time: ".concat(str));
                }
                if (z) {
                    int i8 = Integer.parseInt(matcher.group(5));
                    int i9 = Integer.parseInt(matcher.group(6));
                    int i10 = Integer.parseInt(matcher.group(7));
                    if (matcher.group(8) != null) {
                        String strSubstring = matcher.group(8).substring(1);
                        if (strSubstring.length() >= 9) {
                            num = null;
                        } else {
                            StringBuilder sb = new StringBuilder(9);
                            sb.append(strSubstring);
                            int length = strSubstring.length();
                            while (true) {
                                num = num2;
                                if (length >= 9) {
                                    break;
                                }
                                sb.append('0');
                                length++;
                                num2 = num;
                            }
                            strSubstring = sb.toString();
                        }
                        i = Integer.parseInt(strSubstring);
                    } else {
                        num = null;
                        i = 0;
                    }
                    i3 = i9;
                    i4 = i10;
                    i2 = i8;
                } else {
                    num = null;
                    i = 0;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                }
                GregorianCalendar gregorianCalendar = new GregorianCalendar(zs3.v);
                gregorianCalendar.clear();
                gregorianCalendar.set(i5, i6, i7, i2, i3, i4);
                long timeInMillis = gregorianCalendar.getTimeInMillis();
                if (!z || !z2) {
                    numValueOf = num;
                } else if (Character.toUpperCase(strGroup.charAt(0)) != 'Z') {
                    int i11 = Integer.parseInt(matcher.group(12)) + (Integer.parseInt(matcher.group(11)) * 60);
                    if (matcher.group(10).charAt(0) == '-') {
                        i11 = -i11;
                    }
                    timeInMillis -= ((long) i11) * 60000;
                    numValueOf = Integer.valueOf(i11);
                } else {
                    numValueOf = 0;
                }
                return new zs3(!z, TimeUnit.SECONDS.toMillis(timeInMillis / 1000) + (((long) i) / 1000000), numValueOf);
            }
            serializable = null;
            if (cls == BigInteger.class) {
                return new BigInteger(str);
            }
            if (cls == BigDecimal.class) {
                return new BigDecimal(str);
            }
            if (cls.isEnum()) {
                if (jg2.b(cls, false).c.contains(str)) {
                    Field field = jg2.b(cls, false).a(str).b;
                    return Enum.valueOf(field.getDeclaringClass(), field.getName());
                }
                ds.i(lra.p("given enum name ", str, " not part of enumeration"));
                return null;
            }
        }
        w46.s("expected primitive class, but got: ", type);
        return serializable;
    }

    public static Type j(List list, Type type) {
        if (type instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) type;
            Type[] lowerBounds = wildcardType.getLowerBounds();
            type = lowerBounds.length != 0 ? lowerBounds[0] : wildcardType.getUpperBounds()[0];
        }
        while (type instanceof TypeVariable) {
            Type typeI = qsh.I(list, (TypeVariable) type);
            if (typeI != null) {
                type = typeI;
            }
            if (type instanceof TypeVariable) {
                type = ((TypeVariable) type).getBounds()[0];
            }
        }
        return type;
    }
}
