package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class aii extends wr9 {
    public final poh q;
    public final c3a t;
    public final fgd u;
    public final boolean v;
    public final boolean w;
    public final hgd x;
    public final et5 y;

    public aii(poh pohVar, c3a c3aVar, fgd fgdVar, boolean z, boolean z2, hgd hgdVar, et5 et5Var) {
        this.q = pohVar;
        this.t = c3aVar;
        this.u = fgdVar;
        this.v = z;
        this.w = z2;
        this.x = hgdVar;
        this.y = et5Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        bii biiVar = new bii(this.t, this.u, this.v, this.w, null, this.x, this.y);
        biiVar.e0 = this.q;
        return biiVar;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        bii biiVar = (bii) rr9Var;
        poh pohVar = biiVar.e0;
        poh pohVar2 = this.q;
        if (pohVar != pohVar2) {
            biiVar.e0 = pohVar2;
            leg.v0(biiVar);
        }
        biiVar.I1(this.t, this.u, this.v, this.w, null, this.x, this.y);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || aii.class != obj.getClass()) {
            return false;
        }
        aii aiiVar = (aii) obj;
        return this.q == aiiVar.q && e77.i(this.t, aiiVar.t) && e77.i(this.u, aiiVar.u) && this.v == aiiVar.v && this.w == aiiVar.w && this.x.equals(aiiVar.x) && this.y == aiiVar.y;
    }

    public final int hashCode() {
        int iHashCode = this.q.hashCode() * 31;
        c3a c3aVar = this.t;
        int iHashCode2 = (iHashCode + (c3aVar != null ? c3aVar.hashCode() : 0)) * 31;
        fgd fgdVar = this.u;
        return this.y.hashCode() + bjb.b(this.x.a, tb2.d(tb2.d((iHashCode2 + (fgdVar != null ? fgdVar.hashCode() : 0)) * 31, 31, this.v), 31, this.w), 31);
    }
}
