package defpackage;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.StringReader;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
public final class f66 implements Closeable {
    public static final WeakHashMap x = new WeakHashMap();
    public static final ReentrantLock y = new ReentrantLock();
    public final ec7 q;
    public final er4 t;
    public final ArrayList u = new ArrayList();
    public gc7 v;
    public String w;

    public f66(er4 er4Var, ec7 ec7Var) {
        this.t = er4Var;
        this.q = ec7Var;
        ec7Var.F = 2;
    }

    public static Field g(Class cls) {
        WeakHashMap weakHashMap = x;
        Field field = null;
        if (cls == null) {
            return null;
        }
        ReentrantLock reentrantLock = y;
        reentrantLock.lock();
        try {
            if (weakHashMap.containsKey(cls)) {
                Field field2 = (Field) weakHashMap.get(cls);
                reentrantLock.unlock();
                return field2;
            }
            Iterator it = Collections.unmodifiableCollection(jg2.b(cls, false).b.values()).iterator();
            while (it.hasNext()) {
                Field field3 = ((pa5) it.next()).b;
                xb7 xb7Var = (xb7) field3.getAnnotation(xb7.class);
                if (xb7Var != null) {
                    qgl.r(field == null, "Class contains more than one field with @JsonPolymorphicTypeMap annotation: %s", cls);
                    qgl.r(mn3.d(field3.getType()), "Field which has the @JsonPolymorphicTypeMap, %s, is not a supported type: %s", cls, field3.getType());
                    wb7[] wb7VarArrTypeDefinitions = xb7Var.typeDefinitions();
                    HashSet hashSet = new HashSet();
                    qgl.p("@JsonPolymorphicTypeMap must have at least one @TypeDef", wb7VarArrTypeDefinitions.length > 0);
                    for (wb7 wb7Var : wb7VarArrTypeDefinitions) {
                        qgl.r(hashSet.add(wb7Var.key()), "Class contains two @TypeDef annotations with identical key: %s", wb7Var.key());
                    }
                    field = field3;
                }
            }
            weakHashMap.put(cls, field);
            reentrantLock.unlock();
            return field;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void c() throws IOException {
        gc7 gc7Var = this.v;
        if (gc7Var == gc7.y || gc7Var == gc7.z) {
            return;
        }
        w46.k("Token is not a number");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.q.close();
    }

    public final gc7 i() throws IOException {
        int iY;
        String strR;
        gc7 gc7Var = this.v;
        ArrayList arrayList = this.u;
        ec7 ec7Var = this.q;
        if (gc7Var != null) {
            int iOrdinal = gc7Var.ordinal();
            if (iOrdinal == 0) {
                int iG = ec7Var.y;
                if (iG == 0) {
                    iG = ec7Var.g();
                }
                if (iG != 3) {
                    throw ec7Var.O("BEGIN_ARRAY");
                }
                ec7Var.z(1);
                ec7Var.E[ec7Var.C - 1] = 0;
                ec7Var.y = (byte) 0;
                arrayList.add(null);
            } else if (iOrdinal == 2) {
                int iG2 = ec7Var.y;
                if (iG2 == 0) {
                    iG2 = ec7Var.g();
                }
                if (iG2 != 1) {
                    throw ec7Var.O("BEGIN_OBJECT");
                }
                ec7Var.z(3);
                ec7Var.y = (byte) 0;
                arrayList.add(null);
            }
        }
        try {
            iY = ec7Var.y();
        } catch (EOFException unused) {
            iY = 10;
        }
        switch (lra.E(iY)) {
            case 0:
                this.w = "[";
                this.v = gc7.q;
                break;
            case 1:
                this.w = "]";
                this.v = gc7.t;
                arrayList.remove(arrayList.size() - 1);
                int iG3 = ec7Var.y;
                if (iG3 == 0) {
                    iG3 = ec7Var.g();
                }
                if (iG3 != 4) {
                    throw ec7Var.O("END_ARRAY");
                }
                int i = ec7Var.C;
                ec7Var.C = i - 1;
                int[] iArr = ec7Var.E;
                int i2 = i - 2;
                iArr[i2] = iArr[i2] + 1;
                ec7Var.y = (byte) 0;
                break;
                break;
            case 2:
                this.w = "{";
                this.v = gc7.u;
                break;
            case 3:
                this.w = "}";
                this.v = gc7.v;
                arrayList.remove(arrayList.size() - 1);
                int iG4 = ec7Var.y;
                if (iG4 == 0) {
                    iG4 = ec7Var.g();
                }
                if (iG4 != 2) {
                    throw ec7Var.O("END_OBJECT");
                }
                int i3 = ec7Var.C;
                int i4 = i3 - 1;
                ec7Var.C = i4;
                ec7Var.D[i4] = null;
                int[] iArr2 = ec7Var.E;
                int i5 = i3 - 2;
                iArr2[i5] = iArr2[i5] + 1;
                ec7Var.y = (byte) 0;
                break;
                break;
            case 4:
                int iG5 = ec7Var.y;
                if (iG5 == 0) {
                    iG5 = ec7Var.g();
                }
                if (iG5 == 14) {
                    strR = ec7Var.w();
                } else if (iG5 == 12) {
                    strR = ec7Var.r('\'');
                } else {
                    if (iG5 != 13) {
                        throw ec7Var.O("a name");
                    }
                    strR = ec7Var.r('\"');
                }
                ec7Var.y = (byte) 0;
                ec7Var.D[ec7Var.C - 1] = strR;
                this.w = strR;
                this.v = gc7.w;
                arrayList.set(arrayList.size() - 1, this.w);
                break;
            case 5:
                this.w = ec7Var.v();
                this.v = gc7.x;
                break;
            case 6:
                String strV = ec7Var.v();
                this.w = strV;
                this.v = strV.indexOf(46) == -1 ? gc7.y : gc7.z;
                break;
            case 7:
                int iG6 = ec7Var.y;
                if (iG6 == 0) {
                    iG6 = ec7Var.g();
                }
                if (iG6 == 5) {
                    ec7Var.y = (byte) 0;
                    int[] iArr3 = ec7Var.E;
                    int i6 = ec7Var.C - 1;
                    iArr3[i6] = iArr3[i6] + 1;
                    this.w = "true";
                    this.v = gc7.A;
                } else {
                    if (iG6 != 6) {
                        throw ec7Var.O("a boolean");
                    }
                    ec7Var.y = (byte) 0;
                    int[] iArr4 = ec7Var.E;
                    int i7 = ec7Var.C - 1;
                    iArr4[i7] = iArr4[i7] + 1;
                    this.w = "false";
                    this.v = gc7.B;
                }
                break;
            case 8:
                this.w = "null";
                this.v = gc7.C;
                int iG7 = ec7Var.y;
                if (iG7 == 0) {
                    iG7 = ec7Var.g();
                }
                if (iG7 != 7) {
                    throw ec7Var.O("null");
                }
                ec7Var.y = (byte) 0;
                int[] iArr5 = ec7Var.E;
                int i8 = ec7Var.C - 1;
                iArr5[i8] = iArr5[i8] + 1;
                break;
                break;
            default:
                this.w = null;
                this.v = null;
                break;
        }
        return this.v;
    }

    public final Object l(Type type, boolean z) {
        try {
            if (!Void.class.equals(type)) {
                w();
            }
            return p(null, type, new ArrayList(), true);
        } finally {
            if (z) {
                close();
            }
        }
    }

    public final void m(ArrayList arrayList, Object obj) throws IOException {
        if (obj instanceof bw5) {
            ((bw5) obj).v = this.t;
        }
        gc7 gc7VarY = y();
        Class<?> cls = obj.getClass();
        jg2 jg2VarB = jg2.b(cls, false);
        boolean zIsAssignableFrom = yv5.class.isAssignableFrom(cls);
        gc7 gc7Var = gc7.w;
        if (!zIsAssignableFrom && Map.class.isAssignableFrom(cls)) {
            Map map = (Map) obj;
            Type typeJ = qsh.j(cls, Map.class, 1);
            gc7 gc7VarY2 = y();
            while (gc7VarY2 == gc7Var) {
                String str = this.w;
                i();
                map.put(str, p(null, typeJ, arrayList, true));
                gc7VarY2 = i();
            }
            return;
        }
        while (gc7VarY == gc7Var) {
            String str2 = this.w;
            i();
            pa5 pa5VarA = jg2VarB.a(str2);
            if (pa5VarA != null) {
                Field field = pa5VarA.b;
                if (Modifier.isFinal(field.getModifiers()) && !pa5VarA.a) {
                    ds.i("final array/object fields are not supported");
                    return;
                }
                int size = arrayList.size();
                arrayList.add(field.getGenericType());
                Object objP = p(field, field.getGenericType(), arrayList, true);
                arrayList.remove(size);
                pa5VarA.e(obj, objP);
            } else if (zIsAssignableFrom) {
                ((yv5) obj).c(str2, p(null, null, arrayList, true));
            } else {
                r();
            }
            gc7VarY = i();
        }
    }

    public final Object p(Field field, Type type, ArrayList arrayList, boolean z) throws IOException {
        Type typeJ;
        Object objG;
        Class clsRef;
        Type typeJ2 = mn3.j(arrayList, type);
        Class cls = typeJ2 instanceof Class ? (Class) typeJ2 : null;
        if (typeJ2 instanceof ParameterizedType) {
            cls = (Class) ((ParameterizedType) typeJ2).getRawType();
        }
        if (cls == Void.class) {
            r();
            return null;
        }
        gc7 gc7Var = this.v;
        try {
            int iOrdinal = gc7Var.ordinal();
            Class cls2 = Double.TYPE;
            Class cls3 = Float.TYPE;
            boolean z2 = false;
            switch (iOrdinal) {
                case 0:
                case 1:
                    boolean zS = qsh.s(typeJ2);
                    qgl.r(typeJ2 == null || zS || (cls != null && qsh.u(cls, Collection.class)), "expected collection or array type but got %s", typeJ2);
                    Collection collectionF = mn3.f(typeJ2);
                    if (zS) {
                        typeJ = qsh.k(typeJ2);
                    } else {
                        typeJ = (cls == null || !Iterable.class.isAssignableFrom(cls)) ? null : qsh.j(typeJ2, Iterable.class, 0);
                    }
                    Type typeJ3 = mn3.j(arrayList, typeJ);
                    gc7 gc7VarY = y();
                    while (gc7VarY != gc7.t) {
                        collectionF.add(p(field, typeJ3, arrayList, true));
                        gc7VarY = i();
                    }
                    return zS ? qsh.J(collectionF, qsh.m(arrayList, typeJ3)) : collectionF;
                case 2:
                case 3:
                case 4:
                    qgl.r(!qsh.s(typeJ2), "expected object or map type but got %s", typeJ2);
                    Field fieldG = z ? g(cls) : null;
                    boolean z3 = cls != null && qsh.u(cls, Map.class);
                    if (fieldG != null) {
                        objG = new bw5();
                    } else {
                        objG = (z3 || cls == null) ? mn3.g(cls) : qsh.y(cls);
                    }
                    int size = arrayList.size();
                    if (typeJ2 != null) {
                        arrayList.add(typeJ2);
                    }
                    if (z3 && !yv5.class.isAssignableFrom(cls)) {
                        Type typeJ4 = Map.class.isAssignableFrom(cls) ? qsh.j(typeJ2, Map.class, 1) : null;
                        if (typeJ4 != null) {
                            Map map = (Map) objG;
                            gc7 gc7VarY2 = y();
                            while (gc7VarY2 == gc7.w) {
                                String str = this.w;
                                i();
                                map.put(str, p(field, typeJ4, arrayList, true));
                                gc7VarY2 = i();
                            }
                            return objG;
                        }
                    }
                    m(arrayList, objG);
                    if (typeJ2 != null) {
                        arrayList.remove(size);
                    }
                    if (fieldG == null) {
                        return objG;
                    }
                    Object obj = ((bw5) objG).get(fieldG.getName());
                    qgl.p("No value specified for @JsonPolymorphicTypeMap field", obj != null);
                    String string = obj.toString();
                    wb7[] wb7VarArrTypeDefinitions = ((xb7) fieldG.getAnnotation(xb7.class)).typeDefinitions();
                    int length = wb7VarArrTypeDefinitions.length;
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            wb7 wb7Var = wb7VarArrTypeDefinitions[i];
                            if (wb7Var.key().equals(string)) {
                                clsRef = wb7Var.ref();
                            } else {
                                i++;
                            }
                        } else {
                            clsRef = null;
                        }
                    }
                    qgl.p("No TypeDef annotation found with key: " + string, clsRef != null);
                    f66 f66Var = new f66(this.t, new ec7(new StringReader(er4.q(objG, false))));
                    f66Var.w();
                    return f66Var.p(field, clsRef, arrayList, false);
                case 5:
                    String lowerCase = this.w.trim().toLowerCase(Locale.US);
                    if ((cls != cls3 && cls != Float.class && cls != cls2 && cls != Double.class) || (!lowerCase.equals("nan") && !lowerCase.equals("infinity") && !lowerCase.equals("-infinity"))) {
                        if (cls == null || !Number.class.isAssignableFrom(cls) || (field != null && field.getAnnotation(fc7.class) != null)) {
                            z2 = true;
                        }
                        qgl.p("number field formatted as a JSON string must use the @JsonString annotation", z2);
                    }
                    return mn3.i(typeJ2, this.w);
                case 6:
                case 7:
                    qgl.p("number type formatted as a JSON number cannot use @JsonString annotation", field == null || field.getAnnotation(fc7.class) == null);
                    if (cls == null || cls.isAssignableFrom(BigDecimal.class)) {
                        c();
                        return new BigDecimal(this.w);
                    }
                    if (cls == BigInteger.class) {
                        c();
                        return new BigInteger(this.w);
                    }
                    if (cls == Double.class || cls == cls2) {
                        c();
                        return Double.valueOf(Double.parseDouble(this.w));
                    }
                    if (cls == Long.class || cls == Long.TYPE) {
                        c();
                        return Long.valueOf(Long.parseLong(this.w));
                    }
                    if (cls == Float.class || cls == cls3) {
                        c();
                        return Float.valueOf(Float.parseFloat(this.w));
                    }
                    if (cls == Integer.class || cls == Integer.TYPE) {
                        c();
                        return Integer.valueOf(Integer.parseInt(this.w));
                    }
                    if (cls == Short.class || cls == Short.TYPE) {
                        c();
                        return Short.valueOf(Short.parseShort(this.w));
                    }
                    if (cls == Byte.class || cls == Byte.TYPE) {
                        c();
                        return Byte.valueOf(Byte.parseByte(this.w));
                    }
                    throw new IllegalArgumentException("expected numeric type but got " + typeJ2);
                case 8:
                case 9:
                    if (typeJ2 == null || cls == Boolean.TYPE || (cls != null && cls.isAssignableFrom(Boolean.class))) {
                        z2 = true;
                    }
                    qgl.r(z2, "expected type Boolean or boolean but got %s", typeJ2);
                    return gc7Var == gc7.A ? Boolean.TRUE : Boolean.FALSE;
                case 10:
                    qgl.p("primitive number field but found a JSON null", cls == null || !cls.isPrimitive());
                    if (cls != null && (cls.getModifiers() & 1536) != 0) {
                        if (qsh.u(cls, Collection.class)) {
                            return mn3.h(mn3.f(typeJ2).getClass());
                        }
                        if (qsh.u(cls, Map.class)) {
                            return mn3.h(mn3.g(cls).getClass());
                        }
                    }
                    return mn3.h(qsh.m(arrayList, typeJ2));
                default:
                    throw new IllegalArgumentException("unexpected JSON node type: " + gc7Var);
            }
        } catch (IllegalArgumentException e) {
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList2 = this.u;
            String str2 = arrayList2.isEmpty() ? null : (String) lra.m(1, arrayList2);
            if (str2 != null) {
                sb.append("key ");
                sb.append(str2);
            }
            if (field != null) {
                if (str2 != null) {
                    sb.append(", ");
                }
                sb.append("field ");
                sb.append(field);
            }
            throw new IllegalArgumentException(sb.toString(), e);
        }
    }

    public final f66 r() throws IOException {
        gc7 gc7Var = this.v;
        if (gc7Var != null) {
            int iOrdinal = gc7Var.ordinal();
            ec7 ec7Var = this.q;
            if (iOrdinal == 0) {
                ec7Var.M();
                this.w = "]";
                this.v = gc7.t;
            } else if (iOrdinal == 2) {
                ec7Var.M();
                this.w = "}";
                this.v = gc7.v;
                return this;
            }
        }
        return this;
    }

    public final String v(Set set) throws IOException {
        gc7 gc7VarY = y();
        while (gc7VarY == gc7.w) {
            String str = this.w;
            i();
            if (set.contains(str)) {
                return str;
            }
            r();
            gc7VarY = i();
        }
        return null;
    }

    public final gc7 w() throws IOException {
        gc7 gc7VarI = this.v;
        if (gc7VarI == null) {
            gc7VarI = i();
        }
        qgl.p("no JSON input found", gc7VarI != null);
        return gc7VarI;
    }

    public final gc7 y() throws IOException {
        gc7 gc7VarW = w();
        int iOrdinal = gc7VarW.ordinal();
        if (iOrdinal == 0) {
            return i();
        }
        if (iOrdinal != 2) {
            return gc7VarW;
        }
        gc7 gc7VarI = i();
        qgl.p(gc7VarI, gc7VarI == gc7.w || gc7VarI == gc7.v);
        return gc7VarI;
    }
}
