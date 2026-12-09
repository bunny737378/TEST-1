package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class r6e extends wr9 {
    public final boolean q;
    public final c3a t;
    public final fgd u;
    public final boolean v;
    public final boolean w;
    public final hgd x;
    public final et5 y;

    public r6e(boolean z, c3a c3aVar, fgd fgdVar, boolean z2, boolean z3, hgd hgdVar, et5 et5Var) {
        this.q = z;
        this.t = c3aVar;
        this.u = fgdVar;
        this.v = z2;
        this.w = z3;
        this.x = hgdVar;
        this.y = et5Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        v6e v6eVar = new v6e(this.t, this.u, this.v, this.w, null, this.x, this.y);
        v6eVar.e0 = this.q;
        return v6eVar;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        v6e v6eVar = (v6e) rr9Var;
        boolean z = v6eVar.e0;
        boolean z2 = this.q;
        if (z != z2) {
            v6eVar.e0 = z2;
            leg.v0(v6eVar);
        }
        v6eVar.I1(this.t, this.u, this.v, this.w, null, this.x, this.y);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || r6e.class != obj.getClass()) {
            return false;
        }
        r6e r6eVar = (r6e) obj;
        return this.q == r6eVar.q && e77.i(this.t, r6eVar.t) && e77.i(this.u, r6eVar.u) && this.v == r6eVar.v && this.w == r6eVar.w && e77.i(this.x, r6eVar.x) && this.y == r6eVar.y;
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
