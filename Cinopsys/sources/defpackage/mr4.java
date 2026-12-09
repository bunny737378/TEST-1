package defpackage;

/* JADX INFO: loaded from: classes.dex */
final class mr4 extends wr9 {
    public final pr4 A;
    public final qgi q;
    public final jgi t;
    public final jgi u;
    public final jgi v;
    public final wr4 w;
    public final h15 x;
    public final ipe y;
    public final et5 z;

    public mr4(qgi qgiVar, jgi jgiVar, jgi jgiVar2, jgi jgiVar3, wr4 wr4Var, h15 h15Var, ipe ipeVar, et5 et5Var, pr4 pr4Var) {
        this.q = qgiVar;
        this.t = jgiVar;
        this.u = jgiVar2;
        this.v = jgiVar3;
        this.w = wr4Var;
        this.x = h15Var;
        this.y = ipeVar;
        this.z = et5Var;
        this.A = pr4Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        return new ur4(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A);
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        ur4 ur4Var = (ur4) rr9Var;
        ur4Var.G = this.q;
        ur4Var.H = this.t;
        ur4Var.I = this.u;
        ur4Var.J = this.v;
        ur4Var.K = this.w;
        ur4Var.L = this.x;
        ipe ipeVar = ur4Var.O;
        ipe ipeVar2 = this.y;
        if (!e77.i(ipeVar, ipeVar2)) {
            ur4Var.O = ipeVar2;
            ur4Var.F0(i53.e, ipeVar2);
        }
        ur4Var.M = this.z;
        ur4Var.N = this.A;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof mr4)) {
            return false;
        }
        mr4 mr4Var = (mr4) obj;
        return e77.i(mr4Var.q, this.q) && e77.i(mr4Var.t, this.t) && e77.i(mr4Var.u, this.u) && e77.i(mr4Var.v, this.v) && mr4Var.w.equals(this.w) && e77.i(mr4Var.x, this.x) && e77.i(mr4Var.y, this.y) && mr4Var.z == this.z && e77.i(mr4Var.A, this.A);
    }

    public final int hashCode() {
        int iHashCode = this.q.hashCode() * 31;
        jgi jgiVar = this.t;
        int iHashCode2 = (iHashCode + (jgiVar != null ? jgiVar.hashCode() : 0)) * 31;
        jgi jgiVar2 = this.u;
        int iHashCode3 = (iHashCode2 + (jgiVar2 != null ? jgiVar2.hashCode() : 0)) * 31;
        jgi jgiVar3 = this.v;
        return this.y.hashCode() + (this.A.hashCode() * 31) + fk2.c((this.x.hashCode() + ((this.w.hashCode() + ((iHashCode3 + (jgiVar3 != null ? jgiVar3.hashCode() : 0)) * 31)) * 31)) * 31, 31, this.z);
    }
}
