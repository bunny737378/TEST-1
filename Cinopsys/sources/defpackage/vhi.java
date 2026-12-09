package defpackage;

/* JADX INFO: loaded from: classes.dex */
final class vhi extends wr9 {
    public final ym7 q;

    public vhi(ym7 ym7Var) {
        this.q = ym7Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        whi whiVar = new whi();
        whiVar.G = this.q;
        return whiVar;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        ((whi) rr9Var).G = this.q;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vhi) && e77.i(this.q, ((vhi) obj).q);
    }

    public final int hashCode() {
        return this.q.hashCode();
    }

    public final String toString() {
        return "TraversablePrefetchStateModifierElement(prefetchState=" + this.q + ")";
    }
}
