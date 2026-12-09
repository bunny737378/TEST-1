package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class hu7 extends ac3 implements kz3 {
    private volatile /* synthetic */ int runningWorkers$volatile;
    public final /* synthetic */ kz3 u;
    public final ac3 v;
    public final int w;
    public final ie8 x;
    public final Object y;
    public static final /* synthetic */ AtomicIntegerFieldUpdater z = AtomicIntegerFieldUpdater.newUpdater(hu7.class, "runningWorkers$volatile");
    public static final /* synthetic */ long A = gf0.a.objectFieldOffset(hu7.class.getDeclaredField("runningWorkers$volatile"));

    /* JADX WARN: Multi-variable type inference failed */
    public hu7(ac3 ac3Var, int i) {
        kz3 kz3Var = ac3Var instanceof kz3 ? (kz3) ac3Var : null;
        this.u = kz3Var == null ? tw3.a : kz3Var;
        this.v = ac3Var;
        this.w = i;
        this.x = new ie8();
        this.y = new Object();
    }

    @Override // defpackage.ac3
    public final void N(yb3 yb3Var, Runnable runnable) {
        Runnable runnableJ0;
        this.x.a(runnable);
        if (gf0.a.getIntVolatile(this, A) >= this.w || !k0() || (runnableJ0 = j0()) == null) {
            return;
        }
        try {
            this.v.N(this, new nz3(this, runnableJ0, (byte) 1));
        } catch (Throwable th) {
            z.decrementAndGet(this);
            throw th;
        }
    }

    @Override // defpackage.kz3
    public final md4 g(long j, Runnable runnable, yb3 yb3Var) {
        return this.u.g(j, runnable, yb3Var);
    }

    @Override // defpackage.kz3
    public final void i(long j, fy1 fy1Var) {
        this.u.i(j, fy1Var);
    }

    @Override // defpackage.ac3
    public final ac3 i0(int i) {
        s06.s(i);
        return i >= this.w ? this : super.i0(i);
    }

    public final Runnable j0() {
        while (true) {
            Runnable runnable = (Runnable) this.x.c();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.y) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = z;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.x.b() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    public final boolean k0() {
        synchronized (this.y) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = z;
            if (gf0.a.getIntVolatile(this, A) >= this.w) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // defpackage.ac3
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.v);
        sb.append(".limitedParallelism(");
        return cg5.o(sb, this.w, ')');
    }

    @Override // defpackage.ac3
    public final void y(yb3 yb3Var, Runnable runnable) {
        Runnable runnableJ0;
        this.x.a(runnable);
        if (gf0.a.getIntVolatile(this, A) >= this.w || !k0() || (runnableJ0 = j0()) == null) {
            return;
        }
        try {
            oc4.b(this.v, this, new nz3(this, runnableJ0, (byte) 1));
        } catch (Throwable th) {
            z.decrementAndGet(this);
            throw th;
        }
    }
}
