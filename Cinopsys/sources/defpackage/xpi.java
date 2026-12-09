package defpackage;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
public final class xpi extends s03 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xpi(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // defpackage.s03
    public final boolean c(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (dqi.g) {
                    if (dqi.f(j, obj) == 0) {
                        return false;
                    }
                } else if (dqi.g(j, obj) == 0) {
                    return false;
                }
                return true;
            case 1:
                if (dqi.g) {
                    if (dqi.f(j, obj) == 0) {
                        return false;
                    }
                } else if (dqi.g(j, obj) == 0) {
                    return false;
                }
                return true;
            default:
                return ((Unsafe) this.a).getBoolean(obj, j);
        }
    }

    @Override // defpackage.s03
    public final byte d(long j, Object obj) {
        switch (this.b) {
            case 0:
                return dqi.g ? dqi.f(j, obj) : dqi.g(j, obj);
            case 1:
                return dqi.g ? dqi.f(j, obj) : dqi.g(j, obj);
            default:
                return ((Unsafe) this.a).getByte(obj, j);
        }
    }

    @Override // defpackage.s03
    public final double e(long j, Object obj) {
        switch (this.b) {
            case 0:
                return Double.longBitsToDouble(((Unsafe) this.a).getLong(obj, j));
            case 1:
                return Double.longBitsToDouble(((Unsafe) this.a).getLong(obj, j));
            default:
                return ((Unsafe) this.a).getDouble(obj, j);
        }
    }

    @Override // defpackage.s03
    public final float f(long j, Object obj) {
        switch (this.b) {
            case 0:
                return Float.intBitsToFloat(((Unsafe) this.a).getInt(obj, j));
            case 1:
                return Float.intBitsToFloat(((Unsafe) this.a).getInt(obj, j));
            default:
                return ((Unsafe) this.a).getFloat(obj, j);
        }
    }

    @Override // defpackage.s03
    public final void i(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!dqi.g) {
                    dqi.n(j, obj, z ? (byte) 1 : (byte) 0);
                } else {
                    dqi.m(j, obj, z ? (byte) 1 : (byte) 0);
                }
                break;
            case 1:
                if (!dqi.g) {
                    dqi.n(j, obj, z ? (byte) 1 : (byte) 0);
                } else {
                    dqi.m(j, obj, z ? (byte) 1 : (byte) 0);
                }
                break;
            default:
                ((Unsafe) this.a).putBoolean(obj, j, z);
                break;
        }
    }

    @Override // defpackage.s03
    public final void j(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!dqi.g) {
                    dqi.n(j, obj, b);
                } else {
                    dqi.m(j, obj, b);
                }
                break;
            case 1:
                if (!dqi.g) {
                    dqi.n(j, obj, b);
                } else {
                    dqi.m(j, obj, b);
                }
                break;
            default:
                ((Unsafe) this.a).putByte(obj, j, b);
                break;
        }
    }

    @Override // defpackage.s03
    public final void k(Object obj, long j, double d) {
        switch (this.b) {
            case 0:
                ((Unsafe) this.a).putLong(obj, j, Double.doubleToLongBits(d));
                break;
            case 1:
                ((Unsafe) this.a).putLong(obj, j, Double.doubleToLongBits(d));
                break;
            default:
                ((Unsafe) this.a).putDouble(obj, j, d);
                break;
        }
    }

    @Override // defpackage.s03
    public final void l(Object obj, long j, float f) {
        switch (this.b) {
            case 0:
                ((Unsafe) this.a).putInt(obj, j, Float.floatToIntBits(f));
                break;
            case 1:
                ((Unsafe) this.a).putInt(obj, j, Float.floatToIntBits(f));
                break;
            default:
                ((Unsafe) this.a).putFloat(obj, j, f);
                break;
        }
    }

    @Override // defpackage.s03
    public final boolean o() {
        switch (this.b) {
            case 2:
                if (!super.o()) {
                    return false;
                }
                try {
                    Class<?> cls = ((Unsafe) this.a).getClass();
                    Class cls2 = Long.TYPE;
                    cls.getMethod("getByte", Object.class, cls2);
                    cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
                    cls.getMethod("getBoolean", Object.class, cls2);
                    cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
                    cls.getMethod("getFloat", Object.class, cls2);
                    cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
                    cls.getMethod("getDouble", Object.class, cls2);
                    cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
                    return true;
                } catch (Throwable th) {
                    dqi.k(th);
                    return false;
                }
            default:
                return super.o();
        }
    }

    @Override // defpackage.s03
    public final boolean p() {
        switch (this.b) {
            case 0:
            case 1:
                return false;
            default:
                Unsafe unsafe = (Unsafe) this.a;
                if (unsafe == null) {
                    return false;
                }
                try {
                    Class<?> cls = unsafe.getClass();
                    cls.getMethod("objectFieldOffset", Field.class);
                    Class cls2 = Long.TYPE;
                    cls.getMethod("getLong", Object.class, cls2);
                    if (dqi.c() == null) {
                        return false;
                    }
                    try {
                        Class<?> cls3 = unsafe.getClass();
                        cls3.getMethod("getByte", cls2);
                        cls3.getMethod("putByte", cls2, Byte.TYPE);
                        cls3.getMethod("getInt", cls2);
                        cls3.getMethod("putInt", cls2, Integer.TYPE);
                        cls3.getMethod("getLong", cls2);
                        cls3.getMethod("putLong", cls2, cls2);
                        cls3.getMethod("copyMemory", cls2, cls2, cls2);
                        cls3.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                        return true;
                    } catch (Throwable th) {
                        dqi.k(th);
                        return false;
                    }
                } catch (Throwable th2) {
                    dqi.k(th2);
                    return false;
                }
        }
    }
}
