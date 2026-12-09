package defpackage;

/* JADX INFO: loaded from: classes.dex */
final class jo2 extends wr9 {
    public final et5 A;
    public final c3a q;
    public final tz6 t;
    public final boolean u;
    public final boolean v;
    public final String w;
    public final hgd x;
    public final et5 y;
    public final String z;

    public jo2(et5 et5Var, et5 et5Var2, tz6 tz6Var, c3a c3aVar, hgd hgdVar, String str, String str2, boolean z, boolean z2) {
        this.q = c3aVar;
        this.t = tz6Var;
        this.u = z;
        this.v = z2;
        this.w = str;
        this.x = hgdVar;
        this.y = et5Var;
        this.z = str2;
        this.A = et5Var2;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        String str = this.w;
        return new mo2(this.y, this.A, this.t, this.q, this.x, this.z, str, this.u, this.v);
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        boolean z;
        mo2 mo2Var = (mo2) rr9Var;
        mo2Var.e0 = true;
        String str = mo2Var.c0;
        String str2 = this.z;
        if (!e77.i(str, str2)) {
            mo2Var.c0 = str2;
            leg.v0(mo2Var);
        }
        boolean z2 = mo2Var.d0 == null;
        et5 et5Var = this.A;
        if (z2 != (et5Var == null)) {
            mo2Var.x1();
            leg.v0(mo2Var);
            z = true;
        } else {
            z = false;
        }
        mo2Var.d0 = et5Var;
        boolean z3 = mo2Var.N;
        boolean z4 = this.v;
        boolean z5 = z3 != z4 ? true : z;
        mo2Var.I1(this.q, this.t, this.u, z4, this.w, this.x, this.y);
        if (z5) {
            mo2Var.J1(false);
            mo2Var.J1(true);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || jo2.class != obj.getClass()) {
            return false;
        }
        jo2 jo2Var = (jo2) obj;
        return e77.i(this.q, jo2Var.q) && e77.i(this.t, jo2Var.t) && this.u == jo2Var.u && this.v == jo2Var.v && e77.i(this.w, jo2Var.w) && e77.i(this.x, jo2Var.x) && this.y == jo2Var.y && e77.i(this.z, jo2Var.z) && this.A == jo2Var.A;
    }

    public final int hashCode() {
        c3a c3aVar = this.q;
        int iHashCode = (c3aVar != null ? c3aVar.hashCode() : 0) * 31;
        tz6 tz6Var = this.t;
        int iD = tb2.d(tb2.d((iHashCode + (tz6Var != null ? tz6Var.hashCode() : 0)) * 31, 31, this.u), 31, this.v);
        String str = this.w;
        int iHashCode2 = (iD + (str != null ? str.hashCode() : 0)) * 31;
        hgd hgdVar = this.x;
        int iC = fk2.c((iHashCode2 + (hgdVar != null ? Integer.hashCode(hgdVar.a) : 0)) * 31, 31, this.y);
        String str2 = this.z;
        int iHashCode3 = (iC + (str2 != null ? str2.hashCode() : 0)) * 31;
        et5 et5Var = this.A;
        return ((iHashCode3 + (et5Var != null ? et5Var.hashCode() : 0)) * 961) + 1231;
    }
}
