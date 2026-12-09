package defpackage;

/* JADX INFO: loaded from: classes.dex */
final class iqe extends wr9 {
    public final eqe q;

    public iqe(eqe eqeVar) {
        this.q = eqeVar;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        jqe jqeVar = new jqe();
        jqeVar.G = this.q;
        return jqeVar;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        ((jqe) rr9Var).G = this.q;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof iqe) && e77.i(this.q, ((iqe) obj).q);
    }

    public final int hashCode() {
        return this.q.hashCode();
    }

    public final String toString() {
        return "SharedTransitionScopeRootModifierElement(sharedTransitionScope=" + this.q + ")";
    }
}
