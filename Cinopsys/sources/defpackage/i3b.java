package defpackage;

/* JADX INFO: loaded from: classes.dex */
final class i3b extends wr9 {
    public final h3b q;
    public final rg1 t;
    public final u73 u;
    public final float v;
    public final dm2 w;

    public i3b(h3b h3bVar, rg1 rg1Var, u73 u73Var, float f, dm2 dm2Var) {
        this.q = h3bVar;
        this.t = rg1Var;
        this.u = u73Var;
        this.v = f;
        this.w = dm2Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        j3b j3bVar = new j3b();
        j3bVar.G = this.q;
        j3bVar.H = true;
        j3bVar.I = this.t;
        j3bVar.J = this.u;
        j3bVar.K = this.v;
        j3bVar.L = this.w;
        return j3bVar;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        j3b j3bVar = (j3b) rr9Var;
        boolean z = j3bVar.H;
        h3b h3bVar = this.q;
        boolean z2 = (z && ysf.a(j3bVar.G.h(), h3bVar.h())) ? false : true;
        j3bVar.G = h3bVar;
        j3bVar.H = true;
        j3bVar.I = this.t;
        j3bVar.J = this.u;
        j3bVar.K = this.v;
        j3bVar.L = this.w;
        if (z2) {
            bf3.L(j3bVar);
        }
        leg.u0(j3bVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i3b)) {
            return false;
        }
        i3b i3bVar = (i3b) obj;
        return e77.i(this.q, i3bVar.q) && e77.i(this.t, i3bVar.t) && e77.i(this.u, i3bVar.u) && Float.compare(this.v, i3bVar.v) == 0 && e77.i(this.w, i3bVar.w);
    }

    public final int hashCode() {
        int iB = fk2.b(this.v, (this.u.hashCode() + ((this.t.hashCode() + (((this.q.hashCode() * 31) + 1231) * 31)) * 31)) * 31, 31);
        dm2 dm2Var = this.w;
        return iB + (dm2Var == null ? 0 : dm2Var.hashCode());
    }

    public final String toString() {
        return "PainterElement(painter=" + this.q + ", sizeToIntrinsics=true, alignment=" + this.t + ", contentScale=" + this.u + ", alpha=" + this.v + ", colorFilter=" + this.w + ")";
    }
}
