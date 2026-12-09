package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class p73 extends wr9 {
    public final mj0 A;
    public final String B;
    public final kv6 q;
    public final bzc t;
    public final bj0 u;
    public final gt5 v;
    public final wrf w;
    public final rg1 x;
    public final u73 y;
    public final boolean z;

    public p73(kv6 kv6Var, bzc bzcVar, bj0 bj0Var, gt5 gt5Var, wrf wrfVar, rg1 rg1Var, u73 u73Var, boolean z, mj0 mj0Var, String str) {
        this.q = kv6Var;
        this.t = bzcVar;
        this.u = bj0Var;
        this.v = gt5Var;
        this.w = wrfVar;
        this.x = rg1Var;
        this.y = u73Var;
        this.z = z;
        this.A = mj0Var;
        this.B = str;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        bj0 bj0Var = this.u;
        bzc bzcVar = this.t;
        kv6 kv6Var = this.q;
        cj0 cj0Var = new cj0(bzcVar, kv6Var, bj0Var);
        jj0 jj0Var = new jj0(cj0Var);
        jj0Var.E = this.v;
        jj0Var.F = this.w;
        jj0Var.G = this.y;
        jj0Var.H = this.A;
        jj0Var.l(cj0Var);
        ytf ytfVar = kv6Var.m;
        return new q73(jj0Var, this.x, this.y, this.z, this.B, ytfVar instanceof j63 ? (j63) ytfVar : null);
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        q73 q73Var = (q73) rr9Var;
        long jH = q73Var.M.h();
        j63 j63Var = q73Var.L;
        bj0 bj0Var = this.u;
        bzc bzcVar = this.t;
        kv6 kv6Var = this.q;
        cj0 cj0Var = new cj0(bzcVar, kv6Var, bj0Var);
        jj0 jj0Var = q73Var.M;
        jj0Var.E = this.v;
        jj0Var.F = this.w;
        u73 u73Var = this.y;
        jj0Var.G = u73Var;
        jj0Var.H = this.A;
        jj0Var.l(cj0Var);
        boolean zA = ysf.a(jH, jj0Var.h());
        q73Var.G = this.x;
        ytf ytfVar = kv6Var.m;
        q73Var.L = ytfVar instanceof j63 ? (j63) ytfVar : null;
        q73Var.H = u73Var;
        q73Var.I = 1.0f;
        q73Var.J = this.z;
        String str = q73Var.K;
        String str2 = this.B;
        if (!e77.i(str, str2)) {
            q73Var.K = str2;
            leg.v0(q73Var);
        }
        boolean zI = e77.i(j63Var, q73Var.L);
        if (!zA || !zI) {
            bf3.L(q73Var);
        }
        leg.u0(q73Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p73)) {
            return false;
        }
        p73 p73Var = (p73) obj;
        return this.q.equals(p73Var.q) && this.t.equals(p73Var.t) && e77.i(this.u, p73Var.u) && this.v.equals(p73Var.v) && e77.i(this.w, p73Var.w) && this.x.equals(p73Var.x) && e77.i(this.y, p73Var.y) && this.z == p73Var.z && e77.i(this.A, p73Var.A) && e77.i(this.B, p73Var.B);
    }

    public final int hashCode() {
        int iHashCode = (this.v.hashCode() + ((this.u.hashCode() + ((this.t.hashCode() + (this.q.hashCode() * 31)) * 31)) * 31)) * 31;
        wrf wrfVar = this.w;
        int iD = tb2.d((((this.y.hashCode() + ((this.x.hashCode() + ((((iHashCode + (wrfVar == null ? 0 : wrfVar.hashCode())) * 31) + 1) * 31)) * 31)) * 31) + 1065353216) * 961, 31, this.z);
        mj0 mj0Var = this.A;
        int iHashCode2 = (iD + (mj0Var == null ? 0 : mj0Var.hashCode())) * 31;
        String str = this.B;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "ContentPainterElement(request=" + this.q + ", imageLoader=" + this.t + ", modelEqualityDelegate=" + this.u + ", transform=" + this.v + ", onState=" + this.w + ", filterQuality=Low, alignment=" + this.x + ", contentScale=" + this.y + ", alpha=1.0, colorFilter=null, clipToBounds=" + this.z + ", previewHandler=" + this.A + ", contentDescription=" + this.B + ")";
    }
}
