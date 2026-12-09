package defpackage;

/* JADX INFO: loaded from: classes.dex */
final class oh2 extends wr9 {
    public final c3a q;
    public final tz6 t;
    public final boolean u;
    public final boolean v;
    public final String w;
    public final hgd x;
    public final et5 y;

    public oh2(c3a c3aVar, tz6 tz6Var, boolean z, boolean z2, String str, hgd hgdVar, et5 et5Var) {
        this.q = c3aVar;
        this.t = tz6Var;
        this.u = z;
        this.v = z2;
        this.w = str;
        this.x = hgdVar;
        this.y = et5Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        return new rh2(this.q, this.t, this.u, this.v, this.w, this.x, this.y);
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        ((rh2) rr9Var).I1(this.q, this.t, this.u, this.v, this.w, this.x, this.y);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || oh2.class != obj.getClass()) {
            return false;
        }
        oh2 oh2Var = (oh2) obj;
        return e77.i(this.q, oh2Var.q) && e77.i(this.t, oh2Var.t) && this.u == oh2Var.u && this.v == oh2Var.v && e77.i(this.w, oh2Var.w) && e77.i(this.x, oh2Var.x) && this.y == oh2Var.y;
    }

    public final int hashCode() {
        c3a c3aVar = this.q;
        int iHashCode = (c3aVar != null ? c3aVar.hashCode() : 0) * 31;
        tz6 tz6Var = this.t;
        int iD = tb2.d(tb2.d((iHashCode + (tz6Var != null ? tz6Var.hashCode() : 0)) * 31, 31, this.u), 31, this.v);
        String str = this.w;
        int iHashCode2 = (iD + (str != null ? str.hashCode() : 0)) * 31;
        hgd hgdVar = this.x;
        return this.y.hashCode() + ((iHashCode2 + (hgdVar != null ? Integer.hashCode(hgdVar.a) : 0)) * 31);
    }
}
