package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class es7 implements ls7, hc3 {
    public final ss7 q;
    public final yb3 t;

    public es7(ss7 ss7Var, yb3 yb3Var) {
        yb3Var.getClass();
        this.q = ss7Var;
        this.t = yb3Var;
        if (ss7Var.i == ds7.q) {
            ick.x(yb3Var, null);
        }
    }

    @Override // defpackage.ls7
    public final void c(ns7 ns7Var, cs7 cs7Var) {
        ss7 ss7Var = this.q;
        if (ss7Var.i.compareTo(ds7.q) <= 0) {
            ss7Var.f(this);
            ick.x(this.t, null);
        }
    }

    @Override // defpackage.hc3
    public final yb3 i() {
        return this.t;
    }
}
