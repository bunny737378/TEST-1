package defpackage;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes.dex */
public final class gc3 implements Executor, Closeable {
    private volatile /* synthetic */ int _isTerminated$volatile;
    private volatile /* synthetic */ long controlState$volatile;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;
    public final int q;
    public final int t;
    public final long u;
    public final String v;
    public final s26 w;
    public final s26 x;
    public final oad y;
    public static final /* synthetic */ AtomicLongFieldUpdater z = AtomicLongFieldUpdater.newUpdater(gc3.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater A = AtomicLongFieldUpdater.newUpdater(gc3.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater B = AtomicIntegerFieldUpdater.newUpdater(gc3.class, "_isTerminated$volatile");
    public static final mu5 C = new mu5("NOT_IN_STACK", (byte) 2);

    public gc3(int i, int i2, long j, String str) {
        this.q = i;
        this.t = i2;
        this.u = j;
        this.v = str;
        if (i < 1) {
            ds.g(tb2.k(i, "Core pool size ", " should be at least 1"));
            throw null;
        }
        if (i2 < i) {
            ds.g(bjb.i(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        if (i2 > 2097150) {
            ds.g(tb2.k(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
            throw null;
        }
        if (j <= 0) {
            ds.g(bjb.k(j, "Idle worker keep alive time ", " must be positive"));
            throw null;
        }
        this.w = new s26();
        this.x = new s26();
        this.y = new oad((i + 1) << 1);
        this.controlState$volatile = ((long) i) << 42;
    }

    public static /* synthetic */ void i(gc3 gc3Var, Runnable runnable, int i) {
        gc3Var.g(runnable, false, (i & 4) == 0);
    }

    public final int c() {
        synchronized (this.y) {
            if (B.get(this) == 1) {
                return -1;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater = A;
            long j = atomicLongFieldUpdater.get(this);
            int i = (int) (j & 2097151);
            int i2 = i - ((int) ((j & 4398044413952L) >> 21));
            if (i2 < 0) {
                i2 = 0;
            }
            if (i2 >= this.q || i >= this.t) {
                return 0;
            }
            int i3 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
            if (i3 <= 0 || this.y.b(i3) != null) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            ec3 ec3Var = new ec3(this, i3);
            this.y.c(i3, ec3Var);
            if (i3 != ((int) (atomicLongFieldUpdater.incrementAndGet(this) & 2097151))) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            int i4 = i2 + 1;
            ec3Var.start();
            return i4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a0  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws InterruptedException {
        int i;
        gyg gygVarA;
        if (B.compareAndSet(this, 0, 1)) {
            Thread threadCurrentThread = Thread.currentThread();
            ec3 ec3Var = threadCurrentThread instanceof ec3 ? (ec3) threadCurrentThread : null;
            if (ec3Var == null || ec3Var.z != this) {
                ec3Var = null;
            }
            synchronized (this.y) {
                i = (int) (A.get(this) & 2097151);
            }
            if (1 <= i) {
                int i2 = 1;
                while (true) {
                    Object objB = this.y.b(i2);
                    objB.getClass();
                    ec3 ec3Var2 = (ec3) objB;
                    if (ec3Var2 != ec3Var) {
                        while (ec3Var2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(ec3Var2);
                            ec3Var2.join(10000L);
                        }
                        wck wckVar = ec3Var2.q;
                        s26 s26Var = this.x;
                        wckVar.getClass();
                        gyg gygVar = (gyg) gf0.a.getAndSetObject(wckVar, wck.g, (Object) null);
                        if (gygVar != null) {
                            s26Var.a(gygVar);
                        }
                        while (true) {
                            gyg gygVarC = wckVar.c();
                            if (gygVarC == null) {
                                break;
                            } else {
                                s26Var.a(gygVarC);
                            }
                        }
                    }
                    if (i2 == i) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            s26 s26Var2 = this.x;
            while (true) {
                ke8 ke8Var = (ke8) gf0.a.getObjectVolatile(s26Var2, ie8.b);
                if (ke8Var.b()) {
                    break;
                } else {
                    ee6.n(s26Var2, ke8Var, ke8Var.c());
                }
            }
            s26 s26Var3 = this.w;
            while (true) {
                ke8 ke8Var2 = (ke8) gf0.a.getObjectVolatile(s26Var3, ie8.b);
                if (ke8Var2.b()) {
                    break;
                } else {
                    ee6.n(s26Var3, ke8Var2, ke8Var2.c());
                }
            }
            while (true) {
                if (ec3Var != null) {
                    gygVarA = ec3Var.a(true);
                    if (gygVarA == null) {
                        gygVarA = (gyg) this.w.c();
                        if (gygVarA == null) {
                            break;
                            break;
                        }
                    }
                } else {
                    gygVarA = (gyg) this.w.c();
                    if (gygVarA == null && (gygVarA = (gyg) this.x.c()) == null) {
                        break;
                    }
                }
                try {
                    gygVarA.run();
                } catch (Throwable th) {
                    Thread threadCurrentThread2 = Thread.currentThread();
                    threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
                }
            }
            if (ec3Var != null) {
                ec3Var.h(fc3.w);
            }
            z.set(this, 0L);
            A.set(this, 0L);
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        i(this, runnable, 6);
    }

    public final void g(Runnable runnable, boolean z2, boolean z3) {
        gyg mygVar;
        fc3 fc3Var;
        qyg.f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof gyg) {
            mygVar = (gyg) runnable;
            mygVar.q = jNanoTime;
            mygVar.t = z2;
        } else {
            mygVar = new myg(runnable, jNanoTime, z2);
        }
        boolean z4 = mygVar.t;
        AtomicLongFieldUpdater atomicLongFieldUpdater = A;
        long jAddAndGet = z4 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        ec3 ec3Var = threadCurrentThread instanceof ec3 ? (ec3) threadCurrentThread : null;
        if (ec3Var == null || ec3Var.z != this) {
            ec3Var = null;
        }
        if (ec3Var != null && (fc3Var = ec3Var.u) != fc3.w && (mygVar.t || fc3Var != fc3.t)) {
            ec3Var.y = true;
            wck wckVar = ec3Var.q;
            if (z3) {
                mygVar = wckVar.a(mygVar);
            } else {
                wckVar.getClass();
                gyg gygVar = (gyg) gf0.a.getAndSetObject(wckVar, wck.g, mygVar);
                mygVar = gygVar == null ? null : wckVar.a(gygVar);
            }
        }
        if (mygVar != null) {
            if (!(mygVar.t ? this.x.a(mygVar) : this.w.a(mygVar))) {
                throw new RejectedExecutionException(tb2.q(new StringBuilder(), this.v, " was terminated"));
            }
        }
        if (z4) {
            if (p() || m(jAddAndGet)) {
                return;
            }
            p();
            return;
        }
        if (p() || m(atomicLongFieldUpdater.get(this))) {
            return;
        }
        p();
    }

    public final void l(ec3 ec3Var, int i, int i2) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = z;
            long j = atomicLongFieldUpdater.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object objC = ec3Var.c();
                    while (true) {
                        if (objC == C) {
                            i3 = -1;
                            break;
                        }
                        if (objC == null) {
                            i3 = 0;
                            break;
                        }
                        ec3 ec3Var2 = (ec3) objC;
                        int iB = ec3Var2.b();
                        if (iB != 0) {
                            i3 = iB;
                            break;
                        }
                        objC = ec3Var2.c();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                long j3 = j2 | ((long) i3);
                gc3 gc3Var = this;
                if (atomicLongFieldUpdater.compareAndSet(gc3Var, j, j3)) {
                    return;
                } else {
                    this = gc3Var;
                }
            }
        }
    }

    public final boolean m(long j) {
        int i = ((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21));
        if (i < 0) {
            i = 0;
        }
        int i2 = this.q;
        if (i < i2) {
            int iC = c();
            if (iC == 1 && i2 > 1) {
                c();
            }
            if (iC > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean p() {
        gc3 gc3Var;
        mu5 mu5Var;
        int iB;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = z;
            long j = atomicLongFieldUpdater.get(this);
            ec3 ec3Var = (ec3) this.y.b((int) (2097151 & j));
            if (ec3Var == null) {
                ec3Var = null;
                gc3Var = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object objC = ec3Var.c();
                while (true) {
                    mu5Var = C;
                    if (objC == mu5Var) {
                        iB = -1;
                        break;
                    }
                    if (objC == null) {
                        iB = 0;
                        break;
                    }
                    ec3 ec3Var2 = (ec3) objC;
                    iB = ec3Var2.b();
                    if (iB != 0) {
                        break;
                    }
                    objC = ec3Var2.c();
                    atomicLongFieldUpdater = atomicLongFieldUpdater;
                    this = this;
                }
                if (iB >= 0) {
                    gc3 gc3Var2 = this;
                    boolean zCompareAndSet = atomicLongFieldUpdater.compareAndSet(gc3Var2, j, j2 | ((long) iB));
                    gc3Var = gc3Var2;
                    if (zCompareAndSet) {
                        ec3Var.g(mu5Var);
                    }
                    this = gc3Var;
                } else {
                    continue;
                }
            }
            if (ec3Var == null) {
                return false;
            }
            if (ec3.A.compareAndSet(ec3Var, -1, 0)) {
                LockSupport.unpark(ec3Var);
                return true;
            }
            this = gc3Var;
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        oad oadVar = this.y;
        int iA = oadVar.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < iA; i6++) {
            ec3 ec3Var = (ec3) oadVar.b(i6);
            if (ec3Var != null) {
                wck wckVar = ec3Var.q;
                wckVar.getClass();
                Object objectVolatile = gf0.a.getObjectVolatile(wckVar, wck.g);
                int iB = wckVar.b();
                if (objectVolatile != null) {
                    iB++;
                }
                int iOrdinal = ec3Var.u.ordinal();
                if (iOrdinal == 0) {
                    i++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(iB);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (iOrdinal == 1) {
                    i2++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(iB);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (iOrdinal == 2) {
                    i3++;
                } else if (iOrdinal == 3) {
                    i4++;
                    if (iB > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(iB);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    if (iOrdinal != 4) {
                        qp3.c();
                        return null;
                    }
                    i5++;
                }
            }
        }
        long j = A.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.v);
        sb4.append('@');
        sb4.append(bv3.x(this));
        sb4.append("[Pool Size {core = ");
        int i7 = this.q;
        sb4.append(i7);
        sb4.append(", max = ");
        lra.B(sb4, this.t, "}, Worker States {CPU = ", i, ", blocking = ");
        lra.B(sb4, i2, ", parked = ", i3, ", dormant = ");
        lra.B(sb4, i4, ", terminated = ", i5, "}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.w.b());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.x.b());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i7 - ((int) ((j & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }
}
