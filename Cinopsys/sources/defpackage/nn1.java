package defpackage;

/* JADX INFO: loaded from: classes.dex */
final class nn1 extends wr9 {
    public final rg1 q;
    public final boolean t;

    public nn1(rg1 rg1Var, boolean z) {
        this.q = rg1Var;
        this.t = z;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        on1 on1Var = new on1();
        on1Var.G = this.q;
        on1Var.H = this.t;
        return on1Var;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        on1 on1Var = (on1) rr9Var;
        on1Var.G = this.q;
        on1Var.H = this.t;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        nn1 nn1Var = obj instanceof nn1 ? (nn1) obj : null;
        return nn1Var != null && e77.i(this.q, nn1Var.q) && this.t == nn1Var.t;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.t) + (this.q.hashCode() * 31);
    }
}
