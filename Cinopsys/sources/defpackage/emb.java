package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class emb extends wr9 {
    public final mw q;

    public emb(mw mwVar) {
        this.q = mwVar;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        return new fmb(this.q, null);
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        fmb fmbVar = (fmb) rr9Var;
        mw mwVar = fmbVar.H;
        mw mwVar2 = this.q;
        if (e77.i(mwVar, mwVar2)) {
            return;
        }
        fmbVar.H = mwVar2;
        if (fmbVar.I) {
            fmbVar.v1();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof emb) && this.q.equals(((emb) obj).q);
    }

    public final int hashCode() {
        return (this.q.hashCode() * 31) + 1237;
    }

    public final String toString() {
        return "PointerHoverIconModifierElement(icon=" + this.q + ", overrideDescendants=false)";
    }
}
