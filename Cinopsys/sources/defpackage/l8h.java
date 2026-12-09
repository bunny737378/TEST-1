package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class l8h extends wr9 {
    public final c3a q;
    public final boolean t;
    public final id5 u;

    public l8h(c3a c3aVar, boolean z, id5 id5Var) {
        this.q = c3aVar;
        this.t = z;
        this.u = id5Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        n8h n8hVar = new n8h();
        n8hVar.G = this.q;
        n8hVar.H = this.t;
        n8hVar.I = this.u;
        n8hVar.M = Float.NaN;
        n8hVar.N = Float.NaN;
        return n8hVar;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        n8h n8hVar = (n8h) rr9Var;
        n8hVar.G = this.q;
        boolean z = n8hVar.H;
        boolean z2 = this.t;
        if (z != z2) {
            bf3.L(n8hVar);
        }
        n8hVar.H = z2;
        n8hVar.I = this.u;
        if (n8hVar.L == null && !Float.isNaN(n8hVar.N)) {
            n8hVar.L = bf3.a(n8hVar.N);
        }
        if (n8hVar.K != null || Float.isNaN(n8hVar.M)) {
            return;
        }
        n8hVar.K = bf3.a(n8hVar.M);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l8h)) {
            return false;
        }
        l8h l8hVar = (l8h) obj;
        return e77.i(this.q, l8hVar.q) && this.t == l8hVar.t && e77.i(this.u, l8hVar.u);
    }

    public final int hashCode() {
        return this.u.hashCode() + tb2.d(this.q.hashCode() * 31, 31, this.t);
    }

    public final String toString() {
        return "ThumbElement(interactionSource=" + this.q + ", checked=" + this.t + ", animationSpec=" + this.u + ")";
    }
}
