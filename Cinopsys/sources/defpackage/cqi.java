package defpackage;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public abstract class cqi {
    public final /* synthetic */ byte a;
    public final Unsafe b;

    public /* synthetic */ cqi(Unsafe unsafe, byte b) {
        this.a = b;
        this.b = unsafe;
    }

    public boolean a(long j, Object obj) {
        if (eqi.e) {
            return eqi.e(j, obj);
        }
        return ((byte) ((eqi.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
    }

    public double b(long j, Object obj) {
        return Double.longBitsToDouble(this.b.getLong(obj, j));
    }

    public float c(long j, Object obj) {
        return Float.intBitsToFloat(this.b.getInt(obj, j));
    }

    public void d(Object obj, long j, boolean z) {
        if (eqi.e) {
            eqi.k(obj, j, z);
        } else {
            eqi.l(obj, j, z);
        }
    }

    public void e(Object obj, long j, double d) {
        this.b.putLong(obj, j, Double.doubleToLongBits(d));
    }

    public void f(Object obj, long j, float f) {
        this.b.putInt(obj, j, Float.floatToIntBits(f));
    }

    public boolean g() {
        byte b = this.a;
        Class cls = Integer.TYPE;
        Class cls2 = Long.TYPE;
        Unsafe unsafe = this.b;
        switch (b) {
            case 0:
                if (unsafe != null) {
                    try {
                        Class<?> cls3 = unsafe.getClass();
                        cls3.getMethod("objectFieldOffset", Field.class);
                        cls3.getMethod("arrayBaseOffset", Class.class);
                        cls3.getMethod("arrayIndexScale", Class.class);
                        cls3.getMethod("getInt", Object.class, cls2);
                        cls3.getMethod("putInt", Object.class, cls2, cls);
                        cls3.getMethod("getLong", Object.class, cls2);
                        cls3.getMethod("putLong", Object.class, cls2, cls2);
                        cls3.getMethod("getObject", Object.class, cls2);
                        cls3.getMethod("putObject", Object.class, cls2, Object.class);
                        return true;
                    } catch (Throwable th) {
                        eqi.j(th);
                    }
                }
                return false;
            default:
                if (unsafe != null) {
                    try {
                        Class<?> cls4 = unsafe.getClass();
                        cls4.getMethod("objectFieldOffset", Field.class);
                        cls4.getMethod("arrayBaseOffset", Class.class);
                        cls4.getMethod("arrayIndexScale", Class.class);
                        cls4.getMethod("getInt", Object.class, cls2);
                        cls4.getMethod("putInt", Object.class, cls2, cls);
                        cls4.getMethod("getLong", Object.class, cls2);
                        cls4.getMethod("putLong", Object.class, cls2, cls2);
                        cls4.getMethod("getObject", Object.class, cls2);
                        cls4.getMethod("putObject", Object.class, cls2, Object.class);
                        return true;
                    } catch (Throwable th2) {
                        fqi.j(th2);
                    }
                }
                return false;
        }
    }

    public boolean h() {
        return false;
    }

    public double i(long j, Object obj) {
        return Double.longBitsToDouble(this.b.getLong(obj, j));
    }

    public boolean j(long j, Object obj) {
        return vpk.e ? vpk.i(j, obj) : vpk.j(j, obj);
    }

    public float k(long j, Object obj) {
        return Float.intBitsToFloat(this.b.getInt(obj, j));
    }

    public void l(Object obj, long j, boolean z) {
        if (vpk.e) {
            vpk.k(obj, j, z);
        } else {
            vpk.l(obj, j, z);
        }
    }

    public float m(long j, Object obj) {
        return Float.intBitsToFloat(this.b.getInt(obj, j));
    }

    public void n(Object obj, long j, boolean z) {
        if (a5l.e) {
            a5l.e(obj, j, z);
        } else {
            a5l.f(obj, j, z);
        }
    }

    public void o(Object obj, long j, double d) {
        this.b.putLong(obj, j, Double.doubleToLongBits(d));
    }

    public void p(Object obj, long j, float f) {
        this.b.putInt(obj, j, Float.floatToIntBits(f));
    }

    public double q(long j, Object obj) {
        return Double.longBitsToDouble(this.b.getLong(obj, j));
    }

    public void r(Object obj, long j, float f) {
        this.b.putInt(obj, j, Float.floatToIntBits(f));
    }

    public void s(Object obj, long j, double d) {
        this.b.putLong(obj, j, Double.doubleToLongBits(d));
    }

    public boolean t(long j, Object obj) {
        return a5l.e ? a5l.i(j, obj) : a5l.j(j, obj);
    }
}
