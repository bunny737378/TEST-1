package defpackage;

/* JADX INFO: loaded from: classes.dex */
final class nqd extends wr9 {
    public final yqd q;
    public final dsa t;
    public final boolean u;
    public final bg5 v;
    public final c3a w;
    public final po1 x;
    public final boolean y;
    public final vu z;

    public nqd(vu vuVar, po1 po1Var, bg5 bg5Var, c3a c3aVar, dsa dsaVar, yqd yqdVar, boolean z, boolean z2) {
        this.q = yqdVar;
        this.t = dsaVar;
        this.u = z;
        this.v = bg5Var;
        this.w = c3aVar;
        this.x = po1Var;
        this.y = z2;
        this.z = vuVar;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        oqd oqdVar = new oqd();
        oqdVar.I = this.q;
        oqdVar.J = this.t;
        oqdVar.K = this.u;
        oqdVar.L = this.v;
        oqdVar.M = this.w;
        oqdVar.N = this.x;
        oqdVar.O = this.y;
        oqdVar.P = this.z;
        return oqdVar;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        c3a c3aVar = this.w;
        ((oqd) rr9Var).y1(this.z, this.x, this.v, c3aVar, this.t, this.q, this.y, this.u);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || nqd.class != obj.getClass()) {
            return false;
        }
        nqd nqdVar = (nqd) obj;
        return this.q.equals(nqdVar.q) && this.t == nqdVar.t && this.u == nqdVar.u && e77.i(this.v, nqdVar.v) && e77.i(this.w, nqdVar.w) && e77.i(this.x, nqdVar.x) && this.y == nqdVar.y && e77.i(this.z, nqdVar.z);
    }

    public final int hashCode() {
        int iHashCode = (((Boolean.hashCode(this.u) + ((this.t.hashCode() + (this.q.hashCode() * 31)) * 31)) * 31) + 1237) * 31;
        bg5 bg5Var = this.v;
        int iHashCode2 = (iHashCode + (bg5Var != null ? bg5Var.hashCode() : 0)) * 31;
        c3a c3aVar = this.w;
        int iHashCode3 = (iHashCode2 + (c3aVar != null ? c3aVar.hashCode() : 0)) * 31;
        po1 po1Var = this.x;
        int iD = tb2.d((iHashCode3 + (po1Var != null ? po1Var.hashCode() : 0)) * 31, 31, this.y);
        vu vuVar = this.z;
        return iD + (vuVar != null ? vuVar.hashCode() : 0);
    }
}
