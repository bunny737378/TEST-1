package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class sh4 extends wr9 {
    public final gt5 q;

    public sh4(gt5 gt5Var) {
        this.q = gt5Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        ku1 ku1Var = new ku1();
        ku1Var.q = pp6.y;
        return new ju1(ku1Var, this.q);
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        ju1 ju1Var = (ju1) rr9Var;
        ju1Var.J = this.q;
        ju1Var.t1();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof sh4) {
            return this.q == ((sh4) obj).q;
        }
        return false;
    }

    public final int hashCode() {
        return this.q.hashCode();
    }
}
