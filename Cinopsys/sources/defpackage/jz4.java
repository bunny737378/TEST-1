package defpackage;

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public abstract class jz4 extends ez4 implements kz3 {
    public static final /* synthetic */ long A;
    public static final /* synthetic */ int B = 0;
    public static final /* synthetic */ long y;
    public static final /* synthetic */ long z;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        Unsafe unsafe = gf0.a;
        A = unsafe.objectFieldOffset(jz4.class.getDeclaredField("_queue$volatile"));
        y = unsafe.objectFieldOffset(jz4.class.getDeclaredField("_delayed$volatile"));
        z = unsafe.objectFieldOffset(jz4.class.getDeclaredField("_isCompleted$volatile"));
    }

    @Override // defpackage.kz3
    public final void i(long j, fy1 fy1Var) {
        long j2 = 0;
        if (j > 0) {
            j2 = j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j;
        }
        if (j2 < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            fz4 fz4Var = new fz4(this, j2 + jNanoTime, fy1Var);
            u0(jNanoTime, fz4Var);
            fy1Var.z(new zx1(fz4Var, (byte) 1));
        }
    }

    @Override // defpackage.ez4
    public final long m0() {
        Unsafe unsafe;
        jz4 jz4Var;
        Unsafe unsafe2;
        Runnable runnable;
        hz4 hz4Var;
        mu5 mu5Var = kz4.b;
        long j = A;
        if (!n0()) {
            p0();
            loop0: while (true) {
                unsafe = gf0.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j);
                if (objectVolatile == null) {
                    jz4Var = this;
                } else if (objectVolatile instanceof ke8) {
                    ke8 ke8Var = (ke8) objectVolatile;
                    Object objD = ke8Var.d();
                    if (objD != ke8.e) {
                        Runnable runnable2 = (Runnable) objD;
                        jz4Var = this;
                        runnable = runnable2;
                        unsafe2 = unsafe;
                        break;
                    }
                    ke8 ke8VarC = ke8Var.c();
                    while (true) {
                        Unsafe unsafe3 = gf0.a;
                        jz4Var = this;
                        if (unsafe3.compareAndSwapObject(jz4Var, A, objectVolatile, ke8VarC) || unsafe3.getObjectVolatile(jz4Var, j) != objectVolatile) {
                            break;
                        }
                        this = jz4Var;
                    }
                    this = jz4Var;
                } else {
                    jz4Var = this;
                    if (objectVolatile != mu5Var) {
                        do {
                            unsafe2 = gf0.a;
                            if (unsafe2.compareAndSwapObject(jz4Var, A, objectVolatile, (Object) null)) {
                                runnable = (Runnable) objectVolatile;
                                unsafe = unsafe2;
                                break loop0;
                            }
                        } while (unsafe2.getObjectVolatile(jz4Var, j) == objectVolatile);
                        this = jz4Var;
                    }
                }
                unsafe2 = unsafe;
                runnable = null;
                break;
            }
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            je0 je0Var = jz4Var.w;
            if (((je0Var == null || je0Var.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(jz4Var, j);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof ke8) {
                        long longVolatile = unsafe2.getLongVolatile((ke8) objectVolatile2, ke8.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == mu5Var) {
                        return Long.MAX_VALUE;
                    }
                }
                iz4 iz4Var = (iz4) unsafe.getObjectVolatile(jz4Var, y);
                if (iz4Var != null) {
                    synchronized (iz4Var) {
                        hz4[] hz4VarArr = iz4Var.a;
                        hz4Var = hz4VarArr != null ? hz4VarArr[0] : null;
                    }
                    if (hz4Var != null) {
                        long jNanoTime = hz4Var.q - System.nanoTime();
                        if (jNanoTime >= 0) {
                            return jNanoTime;
                        }
                    }
                }
                return Long.MAX_VALUE;
            }
        }
        return 0L;
    }

    public void o0(Runnable runnable) {
        p0();
        if (!q0(runnable)) {
            sw3.C.o0(runnable);
            return;
        }
        Thread threadR0 = r0();
        if (Thread.currentThread() != threadR0) {
            LockSupport.unpark(threadR0);
        }
    }

    public final void p0() {
        hz4 hz4VarC;
        iz4 iz4Var = (iz4) gf0.a.getObjectVolatile(this, y);
        if (iz4Var == null || iz4Var.b() == 0) {
            return;
        }
        long jNanoTime = System.nanoTime();
        do {
            synchronized (iz4Var) {
                hz4[] hz4VarArr = iz4Var.a;
                hz4VarC = null;
                hz4 hz4Var = hz4VarArr != null ? hz4VarArr[0] : null;
                if (hz4Var != null) {
                    if (jNanoTime - hz4Var.q >= 0 ? q0(hz4Var) : false) {
                        hz4VarC = iz4Var.c(0);
                    }
                }
            }
        } while (hz4VarC != null);
    }

    public final boolean q0(Runnable runnable) {
        Unsafe unsafe;
        Unsafe unsafe2;
        Unsafe unsafe3;
        while (true) {
            Unsafe unsafe4 = gf0.a;
            long j = A;
            Object objectVolatile = unsafe4.getObjectVolatile(this, j);
            if (unsafe4.getIntVolatile(this, z) == 1) {
                return false;
            }
            if (objectVolatile == null) {
                do {
                    unsafe = gf0.a;
                    if (unsafe.compareAndSwapObject(this, A, (Object) null, runnable)) {
                        return true;
                    }
                } while (unsafe.getObjectVolatile(this, j) == null);
            } else if (objectVolatile instanceof ke8) {
                ke8 ke8Var = (ke8) objectVolatile;
                int iA = ke8Var.a(runnable);
                if (iA == 0) {
                    return true;
                }
                if (iA == 1) {
                    ke8 ke8VarC = ke8Var.c();
                    do {
                        unsafe2 = gf0.a;
                        if (unsafe2.compareAndSwapObject(this, A, objectVolatile, ke8VarC)) {
                            break;
                        }
                    } while (unsafe2.getObjectVolatile(this, j) == objectVolatile);
                } else if (iA == 2) {
                    return false;
                }
            } else {
                if (objectVolatile == kz4.b) {
                    return false;
                }
                ke8 ke8Var2 = new ke8(8, true);
                ke8Var2.a((Runnable) objectVolatile);
                ke8Var2.a(runnable);
                do {
                    unsafe3 = gf0.a;
                    if (unsafe3.compareAndSwapObject(this, A, objectVolatile, ke8Var2)) {
                        return true;
                    }
                } while (unsafe3.getObjectVolatile(this, j) == objectVolatile);
            }
        }
    }

    public abstract Thread r0();

    public final boolean s0() {
        je0 je0Var = this.w;
        if (je0Var != null ? je0Var.isEmpty() : true) {
            Unsafe unsafe = gf0.a;
            iz4 iz4Var = (iz4) unsafe.getObjectVolatile(this, y);
            if (iz4Var != null && iz4Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, A);
            if (objectVolatile != null) {
                if (objectVolatile instanceof ke8) {
                    long longVolatile = unsafe.getLongVolatile((ke8) objectVolatile, ke8.g);
                    return ((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30));
                }
                if (objectVolatile == kz4.b) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.ez4
    public void shutdown() {
        mu5 mu5Var;
        Unsafe unsafe;
        hz4 hz4VarC;
        a8h.a.set(null);
        gf0.a.putIntVolatile(this, z, 1);
        mu5 mu5Var2 = kz4.b;
        long j = A;
        loop0: while (true) {
            Object objectVolatile = gf0.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                mu5Var = mu5Var2;
                if (!(objectVolatile instanceof ke8)) {
                    if (objectVolatile == mu5Var) {
                        break;
                    }
                    ke8 ke8Var = new ke8(8, true);
                    ke8Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = gf0.a;
                        if (unsafe.compareAndSwapObject(this, A, objectVolatile, ke8Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    mu5Var2 = mu5Var;
                } else {
                    ((ke8) objectVolatile).b();
                    break;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = gf0.a;
                    mu5Var = mu5Var2;
                    if (!unsafe2.compareAndSwapObject(this, A, (Object) null, mu5Var2)) {
                        if (unsafe2.getObjectVolatile(this, j) != null) {
                            break;
                        } else {
                            mu5Var2 = mu5Var;
                        }
                    } else {
                        break loop0;
                    }
                }
                mu5Var2 = mu5Var;
            }
        }
        while (m0() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            iz4 iz4Var = (iz4) gf0.a.getObjectVolatile(this, y);
            if (iz4Var == null) {
                return;
            }
            synchronized (iz4Var) {
                hz4VarC = iz4Var.b() > 0 ? iz4Var.c(0) : null;
            }
            if (hz4VarC == null) {
                return;
            } else {
                t0(jNanoTime, hz4VarC);
            }
        }
    }

    public void t0(long j, hz4 hz4Var) {
        sw3.C.u0(j, hz4Var);
    }

    public final void u0(long j, hz4 hz4Var) {
        jz4 jz4Var;
        int iC;
        Unsafe unsafe;
        Thread threadR0;
        long j2 = y;
        Unsafe unsafe2 = gf0.a;
        if (unsafe2.getIntVolatile(this, z) == 1) {
            jz4Var = this;
            iC = 1;
        } else {
            iz4 iz4Var = (iz4) unsafe2.getObjectVolatile(this, j2);
            if (iz4Var == null) {
                iz4 iz4Var2 = new iz4();
                iz4Var2.c = j;
                while (true) {
                    unsafe = gf0.a;
                    jz4Var = this;
                    if (unsafe.compareAndSwapObject(jz4Var, y, (Object) null, iz4Var2) || unsafe.getObjectVolatile(jz4Var, j2) != null) {
                        break;
                    } else {
                        this = jz4Var;
                    }
                }
                Object objectVolatile = unsafe.getObjectVolatile(jz4Var, j2);
                objectVolatile.getClass();
                iz4Var = (iz4) objectVolatile;
                unsafe2 = unsafe;
            } else {
                jz4Var = this;
            }
            iC = hz4Var.c(j, iz4Var, jz4Var);
        }
        if (iC != 0) {
            if (iC == 1) {
                jz4Var.t0(j, hz4Var);
                return;
            } else {
                if (iC != 2) {
                    ds.r("unexpected result");
                    return;
                }
                return;
            }
        }
        iz4 iz4Var3 = (iz4) unsafe2.getObjectVolatile(jz4Var, j2);
        hz4 hz4Var2 = null;
        if (iz4Var3 != null) {
            synchronized (iz4Var3) {
                hz4[] hz4VarArr = iz4Var3.a;
                hz4Var2 = hz4VarArr != null ? hz4VarArr[0] : null;
            }
        }
        if (hz4Var2 != hz4Var || Thread.currentThread() == (threadR0 = jz4Var.r0())) {
            return;
        }
        LockSupport.unpark(threadR0);
    }

    @Override // defpackage.ac3
    public final void y(yb3 yb3Var, Runnable runnable) {
        o0(runnable);
    }
}
