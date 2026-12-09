package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class moh extends wr9 {
    public final boolean q;
    public final c3a t;
    public final fgd u;
    public final boolean v;
    public final boolean w;
    public final hgd x;
    public final gt5 y;

    public moh(boolean z, c3a c3aVar, fgd fgdVar, boolean z2, boolean z3, hgd hgdVar, gt5 gt5Var) {
        this.q = z;
        this.t = c3aVar;
        this.u = fgdVar;
        this.v = z2;
        this.w = z3;
        this.x = hgdVar;
        this.y = gt5Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        return new ooh(this.q, this.t, this.u, this.v, this.w, this.x, this.y);
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        ooh oohVar = (ooh) rr9Var;
        boolean z = oohVar.e0;
        boolean z2 = this.q;
        if (z != z2) {
            oohVar.e0 = z2;
            leg.v0(oohVar);
        }
        oohVar.f0 = this.y;
        oohVar.I1(this.t, this.u, this.v, this.w, null, this.x, oohVar.g0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || moh.class != obj.getClass()) {
            return false;
        }
        moh mohVar = (moh) obj;
        return this.q == mohVar.q && e77.i(this.t, mohVar.t) && e77.i(this.u, mohVar.u) && this.v == mohVar.v && this.w == mohVar.w && e77.i(this.x, mohVar.x) && this.y == mohVar.y;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.q) * 31;
        c3a c3aVar = this.t;
        int iHashCode2 = (iHashCode + (c3aVar != null ? c3aVar.hashCode() : 0)) * 31;
        fgd fgdVar = this.u;
        int iD = tb2.d(tb2.d((iHashCode2 + (fgdVar != null ? fgdVar.hashCode() : 0)) * 31, 31, this.v), 31, this.w);
        hgd hgdVar = this.x;
        return this.y.hashCode() + ((iD + (hgdVar != null ? Integer.hashCode(hgdVar.a) : 0)) * 31);
    }
}
