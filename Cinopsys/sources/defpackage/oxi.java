package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class oxi extends wr9 {
    public final qgi q;
    public final jgi t;
    public final wr4 u;
    public final h15 v;
    public final ipe w;

    public oxi(qgi qgiVar, jgi jgiVar, wr4 wr4Var, h15 h15Var, ipe ipeVar) {
        this.q = qgiVar;
        this.t = jgiVar;
        this.u = wr4Var;
        this.v = h15Var;
        this.w = ipeVar;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        pxi pxiVar = new pxi();
        pxiVar.G = this.t;
        pxiVar.H = this.u;
        pxiVar.I = this.v;
        pxiVar.J = this.w;
        return pxiVar;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        pxi pxiVar = (pxi) rr9Var;
        pxiVar.getClass();
        pxiVar.G = this.t;
        pxiVar.H = this.u;
        pxiVar.I = this.v;
        pxiVar.J = this.w;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oxi)) {
            return false;
        }
        oxi oxiVar = (oxi) obj;
        return e77.i(this.q, oxiVar.q) && e77.i(this.t, oxiVar.t) && this.u.equals(oxiVar.u) && e77.i(this.v, oxiVar.v) && e77.i(this.w, oxiVar.w);
    }

    public final int hashCode() {
        return this.w.hashCode() + ((this.v.hashCode() + ((this.u.hashCode() + ((this.t.hashCode() + (this.q.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "VeilModifierElement(transition=" + this.q + ", veilAnimation=" + this.t + ", enter=" + this.u + ", exit=" + this.v + ", mutableTransformState=" + this.w + ")";
    }
}
