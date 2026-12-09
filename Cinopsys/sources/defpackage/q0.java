package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class q0 extends da7 implements ja3, hc3 {
    public final yb3 v;

    public q0(yb3 yb3Var, boolean z) {
        super(z);
        d0((u97) yb3Var.R(akd.H));
        this.v = yb3Var.O(this);
    }

    @Override // defpackage.da7
    public final String J() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // defpackage.da7
    public final void c0(wv2 wv2Var) {
        rn3.D(this.v, wv2Var);
    }

    @Override // defpackage.ja3
    public final void f(Object obj) {
        Throwable thA = dcd.a(obj);
        if (thA != null) {
            obj = new vv2(thA, false);
        }
        Object objH0 = h0(obj);
        if (objH0 == ea7.b) {
            return;
        }
        A(objH0);
    }

    @Override // defpackage.hc3
    public final yb3 i() {
        return this.v;
    }

    @Override // defpackage.da7
    public String i0() {
        return super.i0();
    }

    @Override // defpackage.da7
    public final void l0(Object obj) {
        if (!(obj instanceof vv2)) {
            t0(obj);
        } else {
            vv2 vv2Var = (vv2) obj;
            s0(vv2Var.a, gf0.a.getIntVolatile(vv2Var, vv2.b) == 1);
        }
    }

    @Override // defpackage.ja3
    public final yb3 s() {
        return this.v;
    }

    public final void u0(lc3 lc3Var, q0 q0Var, ut5 ut5Var) {
        Object objP;
        int iOrdinal = lc3Var.ordinal();
        woi woiVar = woi.a;
        if (iOrdinal == 0) {
            try {
                oc4.a(ayc.J(ayc.t(q0Var, this, ut5Var)), woiVar);
                return;
            } catch (Throwable th) {
                qt.r(this, th);
                throw null;
            }
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                ut5Var.getClass();
                ayc.J(ayc.t(q0Var, this, ut5Var)).f(woiVar);
                return;
            }
            if (iOrdinal != 3) {
                qp3.c();
                return;
            }
            try {
                yb3 yb3Var = this.v;
                Object objC = w7h.c(yb3Var, null);
                try {
                    if (ut5Var instanceof bd1) {
                        bki.h(2, ut5Var);
                        objP = ut5Var.p(q0Var, this);
                    } else {
                        objP = ayc.q0(ut5Var, q0Var, this);
                    }
                    w7h.a(yb3Var, objC);
                    if (objP != jc3.q) {
                        f(objP);
                    }
                } catch (Throwable th2) {
                    w7h.a(yb3Var, objC);
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                if (th instanceof mc4) {
                    th = ((mc4) th).q;
                }
                f(d26.q(th));
            }
        }
    }

    public void t0(Object obj) {
    }

    public void s0(Throwable th, boolean z) {
    }
}
