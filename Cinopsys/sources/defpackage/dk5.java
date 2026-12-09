package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class dk5 extends wr9 {
    public final ck5 q;

    public dk5(ck5 ck5Var) {
        this.q = ck5Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        fk5 fk5Var = new fk5();
        fk5Var.G = this.q;
        return fk5Var;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        fk5 fk5Var = (fk5) rr9Var;
        fk5Var.G.a.l(fk5Var);
        ck5 ck5Var = this.q;
        fk5Var.G = ck5Var;
        ck5Var.a.b(fk5Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dk5) && e77.i(this.q, ((dk5) obj).q);
    }

    public final int hashCode() {
        return this.q.hashCode();
    }

    public final String toString() {
        return "FocusRequesterElement(focusRequester=" + this.q + ")";
    }
}
