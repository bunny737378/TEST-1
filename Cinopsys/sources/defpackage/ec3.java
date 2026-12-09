package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class ec3 extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater A = AtomicIntegerFieldUpdater.newUpdater(ec3.class, "workerCtl$volatile");
    public static final /* synthetic */ long B = gf0.a.objectFieldOffset(ec3.class.getDeclaredField("workerCtl$volatile"));
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;
    public final wck q;
    public final o1d t;
    public fc3 u;
    public long v;
    public long w;
    private volatile /* synthetic */ int workerCtl$volatile;
    public int x;
    public boolean y;
    public final /* synthetic */ gc3 z;

    public ec3(gc3 gc3Var, int i) {
        this.z = gc3Var;
        setDaemon(true);
        setContextClassLoader(gc3.class.getClassLoader());
        this.q = new wck();
        this.t = new o1d();
        this.u = fc3.v;
        this.nextParkedWorker = gc3.C;
        int iNanoTime = (int) System.nanoTime();
        this.x = iNanoTime == 0 ? 42 : iNanoTime;
        f(i);
    }

    public final gyg a(boolean z) {
        gyg gygVarE;
        gyg gygVarE2;
        long j;
        Unsafe unsafe;
        fc3 fc3Var = this.u;
        gc3 gc3Var = this.z;
        gyg gygVar = null;
        wck wckVar = this.q;
        fc3 fc3Var2 = fc3.q;
        if (fc3Var != fc3Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = gc3.A;
            do {
                j = atomicLongFieldUpdater.get(gc3Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    wckVar.getClass();
                    long j2 = wck.g;
                    loop1: while (true) {
                        Unsafe unsafe2 = gf0.a;
                        gyg gygVar2 = (gyg) unsafe2.getObjectVolatile(wckVar, j2);
                        if (gygVar2 == null || !gygVar2.t) {
                            int intVolatile = unsafe2.getIntVolatile(wckVar, wck.f);
                            int intVolatile2 = unsafe2.getIntVolatile(wckVar, wck.h);
                            while (intVolatile != intVolatile2 && gf0.a.getIntVolatile(wckVar, wck.e) != 0) {
                                intVolatile2--;
                                gyg gygVarD = wckVar.d(intVolatile2, true);
                                if (gygVarD != null) {
                                    gygVar = gygVarD;
                                    break;
                                }
                            }
                            break;
                        }
                        do {
                            unsafe = gf0.a;
                            if (unsafe.compareAndSwapObject(wckVar, wck.g, gygVar2, (Object) null)) {
                                gygVar = gygVar2;
                                break loop1;
                            }
                        } while (unsafe.getObjectVolatile(wckVar, j2) == gygVar2);
                    }
                    if (gygVar != null) {
                        return gygVar;
                    }
                    gyg gygVar3 = (gyg) gc3Var.x.c();
                    return gygVar3 == null ? i(1) : gygVar3;
                }
            } while (!gc3.A.compareAndSet(gc3Var, j, j - 4398046511104L));
            this.u = fc3Var2;
        }
        if (z) {
            boolean z2 = d(gc3Var.q << 1) == 0;
            if (z2 && (gygVarE2 = e()) != null) {
                return gygVarE2;
            }
            wckVar.getClass();
            gyg gygVarC = (gyg) gf0.a.getAndSetObject(wckVar, wck.g, (Object) null);
            if (gygVarC == null) {
                gygVarC = wckVar.c();
            }
            if (gygVarC != null) {
                return gygVarC;
            }
            if (!z2 && (gygVarE = e()) != null) {
                return gygVarE;
            }
        } else {
            gyg gygVarE3 = e();
            if (gygVarE3 != null) {
                return gygVarE3;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i) {
        int i2 = this.x;
        int i3 = i2 ^ (i2 << 13);
        int i4 = i3 ^ (i3 >> 17);
        int i5 = i4 ^ (i4 << 5);
        this.x = i5;
        int i6 = i - 1;
        return (i6 & i) == 0 ? i5 & i6 : (i5 & Integer.MAX_VALUE) % i;
    }

    public final gyg e() {
        int iD = d(2);
        gc3 gc3Var = this.z;
        s26 s26Var = gc3Var.x;
        s26 s26Var2 = gc3Var.w;
        if (iD == 0) {
            gyg gygVar = (gyg) s26Var2.c();
            return gygVar != null ? gygVar : (gyg) s26Var.c();
        }
        gyg gygVar2 = (gyg) s26Var.c();
        return gygVar2 != null ? gygVar2 : (gyg) s26Var2.c();
    }

    public final void f(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.z.v);
        sb.append("-worker-");
        sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
        setName(sb.toString());
        this.indexInArray = i;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(fc3 fc3Var) {
        fc3 fc3Var2 = this.u;
        boolean z = fc3Var2 == fc3.q;
        if (z) {
            gc3.A.addAndGet(this.z, 4398046511104L);
        }
        if (fc3Var2 != fc3Var) {
            this.u = fc3Var;
        }
        return z;
    }

    public final gyg i(int i) {
        int i2;
        long j;
        gyg gygVarC;
        long j2;
        long j3;
        AtomicLongFieldUpdater atomicLongFieldUpdater = gc3.A;
        gc3 gc3Var = this.z;
        int i3 = (int) (atomicLongFieldUpdater.get(gc3Var) & 2097151);
        gyg gygVar = null;
        if (i3 < 2) {
            return null;
        }
        int iD = d(i3);
        int i4 = 0;
        long jMin = Long.MAX_VALUE;
        while (i4 < i3) {
            iD++;
            if (iD > i3) {
                iD = 1;
            }
            ec3 ec3Var = (ec3) gc3Var.y.b(iD);
            if (ec3Var == null || ec3Var == this) {
                i2 = i3;
            } else {
                wck wckVar = ec3Var.q;
                wckVar.getClass();
                if (i != 3) {
                    boolean z = i == 1;
                    Unsafe unsafe = gf0.a;
                    j = 0;
                    int intVolatile = unsafe.getIntVolatile(wckVar, wck.f);
                    int intVolatile2 = unsafe.getIntVolatile(wckVar, wck.h);
                    while (true) {
                        if (intVolatile != intVolatile2) {
                            if (z) {
                                i2 = i3;
                                if (gf0.a.getIntVolatile(wckVar, wck.e) == 0) {
                                }
                            } else {
                                i2 = i3;
                            }
                            int i5 = intVolatile + 1;
                            gyg gygVarD = wckVar.d(intVolatile, z);
                            if (gygVarD != null) {
                                gygVarC = gygVarD;
                                break;
                            }
                            intVolatile = i5;
                            i3 = i2;
                        } else {
                            i2 = i3;
                        }
                        gygVarC = gygVar;
                        break;
                    }
                } else {
                    gygVarC = wckVar.c();
                    i2 = i3;
                    j = 0;
                }
                o1d o1dVar = this.t;
                if (gygVarC == null) {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = wck.b;
                        j2 = -1;
                        gyg gygVar2 = (gyg) gf0.a.getObjectVolatile(wckVar, wck.g);
                        if (gygVar2 != null) {
                            if (((gygVar2.t ? 1 : 2) & i) != 0) {
                                qyg.f.getClass();
                                wck wckVar2 = wckVar;
                                long jNanoTime = System.nanoTime() - gygVar2.q;
                                long j4 = qyg.b;
                                if (jNanoTime < j4) {
                                    j3 = j4 - jNanoTime;
                                    break;
                                }
                                if (vck.e(wckVar2, gygVar2)) {
                                    o1dVar.q = gygVar2;
                                    j3 = -1;
                                    break;
                                }
                                wckVar = wckVar2;
                            }
                        }
                        j3 = -2;
                        break;
                    }
                } else {
                    o1dVar.q = gygVarC;
                    j3 = -1;
                    j2 = -1;
                }
                if (j3 == j2) {
                    gyg gygVar3 = (gyg) o1dVar.q;
                    o1dVar.q = null;
                    return gygVar3;
                }
                if (j3 > j) {
                    jMin = Math.min(jMin, j3);
                }
            }
            i4++;
            i3 = i2;
            gygVar = null;
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.w = jMin;
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0127 A[DONT_GENERATE] */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        loop0: while (true) {
            boolean z = false;
            while (true) {
                if (gc3.B.get(this.z) == 1) {
                    break loop0;
                }
                fc3 fc3Var = this.u;
                fc3 fc3Var2 = fc3.w;
                if (fc3Var == fc3Var2) {
                    break loop0;
                }
                gyg gygVarA = a(this.y);
                if (gygVarA != null) {
                    this.w = 0L;
                    gc3 gc3Var = this.z;
                    this.v = 0L;
                    if (this.u == fc3.u) {
                        this.u = fc3.t;
                    }
                    if (!gygVarA.t) {
                        try {
                            gygVarA.run();
                            break;
                        } catch (Throwable th) {
                            Thread threadCurrentThread = Thread.currentThread();
                            threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                            break;
                        }
                    }
                    if (h(fc3.t) && !gc3Var.p() && !gc3Var.m(gc3.A.get(gc3Var))) {
                        gc3Var.p();
                    }
                    try {
                        gygVarA.run();
                    } catch (Throwable th2) {
                        Thread threadCurrentThread2 = Thread.currentThread();
                        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th2);
                    }
                    gc3.A.addAndGet(gc3Var, -2097152L);
                    if (this.u == fc3Var2) {
                        break;
                    }
                    this.u = fc3.v;
                    break;
                }
                this.y = false;
                if (this.w == 0) {
                    Object obj = this.nextParkedWorker;
                    mu5 mu5Var = gc3.C;
                    if (obj != mu5Var) {
                        int i = -1;
                        gf0.a.putIntVolatile(this, B, -1);
                        while (this.nextParkedWorker != gc3.C) {
                            Unsafe unsafe = gf0.a;
                            long j = B;
                            if (unsafe.getIntVolatile(this, j) != i) {
                                break;
                            }
                            gc3 gc3Var2 = this.z;
                            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = gc3.B;
                            if (atomicIntegerFieldUpdater.get(gc3Var2) == 1) {
                                break;
                            }
                            fc3 fc3Var3 = this.u;
                            fc3 fc3Var4 = fc3.w;
                            if (fc3Var3 == fc3Var4) {
                                break;
                            }
                            h(fc3.u);
                            Thread.interrupted();
                            if (this.v == 0) {
                                this.v = System.nanoTime() + this.z.u;
                            }
                            LockSupport.parkNanos(this.z.u);
                            if (System.nanoTime() - this.v >= 0) {
                                this.v = 0L;
                                gc3 gc3Var3 = this.z;
                                synchronized (gc3Var3.y) {
                                    if (!(atomicIntegerFieldUpdater.get(gc3Var3) == 1)) {
                                        AtomicLongFieldUpdater atomicLongFieldUpdater = gc3.A;
                                        if (((int) (atomicLongFieldUpdater.get(gc3Var3) & 2097151)) > gc3Var3.q && unsafe.compareAndSwapInt(this, j, -1, 1)) {
                                            int i2 = this.indexInArray;
                                            f(0);
                                            gc3Var3.l(this, i2, 0);
                                            int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(gc3Var3) & 2097151);
                                            if (andDecrement != i2) {
                                                Object objB = gc3Var3.y.b(andDecrement);
                                                objB.getClass();
                                                ec3 ec3Var = (ec3) objB;
                                                gc3Var3.y.c(i2, ec3Var);
                                                ec3Var.f(i2);
                                                gc3Var3.l(ec3Var, andDecrement, i2);
                                            }
                                            gc3Var3.y.c(andDecrement, null);
                                            this.u = fc3Var4;
                                        }
                                    }
                                }
                            }
                            i = -1;
                        }
                    } else {
                        gc3 gc3Var4 = this.z;
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = gc3.z;
                        if (this.nextParkedWorker == mu5Var) {
                            while (true) {
                                long j2 = atomicLongFieldUpdater2.get(gc3Var4);
                                int i3 = this.indexInArray;
                                this.nextParkedWorker = gc3Var4.y.b((int) (j2 & 2097151));
                                gc3 gc3Var5 = gc3Var4;
                                AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
                                if (!atomicLongFieldUpdater3.compareAndSet(gc3Var5, j2, ((j2 + 2097152) & (-2097152)) | ((long) i3))) {
                                    atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
                                    gc3Var4 = gc3Var5;
                                }
                            }
                        }
                    }
                } else {
                    if (z) {
                        h(fc3.u);
                        Thread.interrupted();
                        LockSupport.parkNanos(this.w);
                        this.w = 0L;
                        break;
                    }
                    z = true;
                }
            }
        }
        h(fc3.w);
    }
}
