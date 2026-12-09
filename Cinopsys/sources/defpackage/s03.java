package defpackage;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
public abstract class s03 {
    public final Object a;

    public s03(byte b) {
        switch (b) {
            case 2:
                this.a = new ConcurrentHashMap();
                break;
            default:
                this.a = new ArrayList();
                break;
        }
    }

    public final boolean a(int i, wu5 wu5Var, Object obj) {
        ArrayList arrayListD = wu5Var.d();
        boolean z = false;
        if (arrayListD != null) {
            int size = arrayListD.size();
            for (int i2 = 0; i2 < size; i2++) {
                Object obj2 = arrayListD.get(i2);
                if (!(obj2 instanceof nu5)) {
                    if (!(obj2 instanceof wu5)) {
                        qp3.i("Unexpected child source info ", obj2);
                        break;
                    }
                    if (a(i, (wu5) obj2, obj)) {
                        b(wu5Var.e(), wu5Var, obj2);
                        return true;
                    }
                } else if (obj2.equals(obj)) {
                    b(wu5Var.e(), wu5Var, obj2);
                    return true;
                }
            }
        } else {
            if (!wu5Var.a()) {
                b(i, wu5Var, null);
                return true;
            }
            int iC = wu5Var.c();
            int iB = wu5Var.b();
            if (obj instanceof Integer) {
                Number number = (Number) obj;
                int iIntValue = number.intValue();
                if ((iC <= iIntValue && iIntValue < iB) || (iC == iB && iC == number.intValue())) {
                    z = true;
                }
                if (z) {
                    b(wu5Var.e(), wu5Var, null);
                }
                return z;
            }
        }
        return false;
    }

    public final void b(int i, wu5 wu5Var, Object obj) {
        ((ArrayList) this.a).add(new t03(i, null, null));
    }

    public abstract boolean c(long j, Object obj);

    public abstract byte d(long j, Object obj);

    public abstract double e(long j, Object obj);

    public abstract float f(long j, Object obj);

    public abstract int g(nu5 nu5Var);

    public final void h(int i, Object obj, wu5 wu5Var, Object obj2) {
        if (e77.i(obj, a13.a)) {
            b(i, wu5Var, null);
        }
    }

    public abstract void i(Object obj, long j, boolean z);

    public abstract void j(long j, Object obj, byte b);

    public abstract void k(Object obj, long j, double d);

    public abstract void l(Object obj, long j, float f);

    public abstract wu5 m(nu5 nu5Var);

    public final wu5 n(Object obj) {
        if (obj instanceof nu5) {
            return m((nu5) obj);
        }
        if (obj instanceof wu5) {
            return (wu5) obj;
        }
        qp3.i("Unexpected child source info ", obj);
        return null;
    }

    public boolean o() {
        Unsafe unsafe = (Unsafe) this.a;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            cls.getMethod("arrayBaseOffset", Class.class);
            cls.getMethod("arrayIndexScale", Class.class);
            Class cls2 = Long.TYPE;
            cls.getMethod("getInt", Object.class, cls2);
            cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
            cls.getMethod("getLong", Object.class, cls2);
            cls.getMethod("putLong", Object.class, cls2, cls2);
            cls.getMethod("getObject", Object.class, cls2);
            cls.getMethod("putObject", Object.class, cls2, Object.class);
            return true;
        } catch (Throwable th) {
            dqi.k(th);
            return false;
        }
    }

    public abstract boolean p();

    public abstract Object q();

    public final Object r(pkk pkkVar, rn3 rn3Var) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        Object obj = concurrentHashMap.get(pkkVar);
        if (obj != null) {
            return obj;
        }
        Object objQ = q();
        Object objPutIfAbsent = concurrentHashMap.putIfAbsent(pkkVar, objQ);
        if (objPutIfAbsent != null) {
            return objPutIfAbsent;
        }
        int iJ0 = rn3Var.j0();
        for (int i = 0; i < iJ0; i++) {
            if (xgl.f.equals(rn3Var.l0(i))) {
                rn3Var.n0(i);
            }
        }
        return objQ;
    }

    public s03(Unsafe unsafe) {
        this.a = unsafe;
    }
}
