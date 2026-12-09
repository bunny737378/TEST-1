package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class vsb extends q0 implements s32, hc3, u8e {
    public final rp1 w;

    public vsb(yb3 yb3Var, rp1 rp1Var) {
        super(yb3Var, true);
        this.w = rp1Var;
    }

    @Override // defpackage.da7
    public final void H(CancellationException cancellationException) {
        this.w.c(cancellationException, true);
        F(cancellationException);
    }

    @Override // defpackage.u8e
    public final Object b(ja3 ja3Var, Object obj) {
        return this.w.b(ja3Var, obj);
    }

    @Override // defpackage.u8e
    public final boolean d(Throwable th) {
        return this.w.c(th, false);
    }

    @Override // defpackage.s32
    public final ip1 iterator() {
        rp1 rp1Var = this.w;
        rp1Var.getClass();
        return new ip1(rp1Var);
    }

    @Override // defpackage.u8e
    public final Object j(Object obj) {
        return this.w.j(obj);
    }

    @Override // defpackage.da7, defpackage.u97
    public final void l(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new v97(J(), null, this);
        }
        H(cancellationException);
    }

    @Override // defpackage.s32
    public final gy0 n() {
        return this.w.n();
    }

    @Override // defpackage.s32
    public final gy0 o() {
        return this.w.o();
    }

    @Override // defpackage.s32
    public final Object q() {
        return this.w.q();
    }

    @Override // defpackage.q0
    public final void s0(Throwable th, boolean z) {
        if (this.w.c(th, false) || z) {
            return;
        }
        rn3.D(this.v, th);
    }

    @Override // defpackage.s32
    public final Object t(ja3 ja3Var) {
        return this.w.t(ja3Var);
    }

    @Override // defpackage.q0
    public final void t0(Object obj) {
        this.w.d(null);
    }

    public final void v0(uo1 uo1Var) {
        Unsafe unsafe;
        Unsafe unsafe2;
        rp1 rp1Var = this.w;
        rp1Var.getClass();
        long j = rp1.E;
        do {
            unsafe = gf0.a;
            if (unsafe.compareAndSwapObject(rp1Var, rp1.E, (Object) null, uo1Var)) {
                return;
            }
        } while (unsafe.getObjectVolatile(rp1Var, j) == null);
        while (true) {
            Object objectVolatile = gf0.a.getObjectVolatile(rp1Var, j);
            mu5 mu5Var = tp1.q;
            if (objectVolatile != mu5Var) {
                if (objectVolatile == tp1.r) {
                    ds.r("Another handler was already registered and successfully invoked");
                    return;
                } else {
                    qp3.i("Another handler is already registered: ", objectVolatile);
                    return;
                }
            }
            mu5 mu5Var2 = tp1.r;
            do {
                unsafe2 = gf0.a;
                if (unsafe2.compareAndSwapObject(rp1Var, rp1.E, mu5Var, mu5Var2)) {
                    uo1Var.j(rp1Var.m());
                    return;
                }
            } while (unsafe2.getObjectVolatile(rp1Var, j) == mu5Var);
        }
    }

    @Override // defpackage.s32
    public final Object x(io2 io2Var) {
        rp1 rp1Var = this.w;
        rp1Var.getClass();
        return rp1.G(rp1Var, io2Var);
    }
}
