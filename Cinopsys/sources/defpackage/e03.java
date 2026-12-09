package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class e03 implements ns7 {
    public final ss7 q = new ss7(this, true);
    public ds7 t;
    public ds7 u;

    public e03() {
        ds7 ds7Var = ds7.t;
        this.t = ds7Var;
        this.u = ds7Var;
    }

    public final void a() {
        ds7 ds7Var = this.t.ordinal() < this.u.ordinal() ? this.t : this.u;
        ss7 ss7Var = this.q;
        if (ss7Var.i == ds7.t && ds7Var == ds7.q) {
            return;
        }
        ss7Var.g(ds7Var);
    }

    @Override // defpackage.ns7
    public final ss7 h() {
        return this.q;
    }
}
