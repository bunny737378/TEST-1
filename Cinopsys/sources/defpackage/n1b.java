package defpackage;

/* JADX INFO: loaded from: classes.dex */
final class n1b extends wr9 {
    public final float q;
    public final float t;
    public final float u;
    public final float v;

    public n1b(float f, float f2, float f3, float f4) {
        this.q = f;
        this.t = f2;
        this.u = f3;
        this.v = f4;
        boolean z = true;
        boolean z2 = (f >= 0.0f || Float.isNaN(f)) & (f2 >= 0.0f || Float.isNaN(f2)) & (f3 >= 0.0f || Float.isNaN(f3));
        if (f4 < 0.0f && !Float.isNaN(f4)) {
            z = false;
        }
        if (!z2 || !z) {
            h17.a("Padding must be non-negative");
        }
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        p1b p1bVar = new p1b();
        p1bVar.G = this.q;
        p1bVar.H = this.t;
        p1bVar.I = this.u;
        p1bVar.J = this.v;
        p1bVar.K = true;
        return p1bVar;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        p1b p1bVar = (p1b) rr9Var;
        p1bVar.G = this.q;
        p1bVar.H = this.t;
        p1bVar.I = this.u;
        p1bVar.J = this.v;
        p1bVar.K = true;
    }

    public final boolean equals(Object obj) {
        n1b n1bVar = obj instanceof n1b ? (n1b) obj : null;
        return n1bVar != null && cf4.c(this.q, n1bVar.q) && cf4.c(this.t, n1bVar.t) && cf4.c(this.u, n1bVar.u) && cf4.c(this.v, n1bVar.v);
    }

    public final int hashCode() {
        return ((Float.hashCode(this.v) + fk2.b(this.u, fk2.b(this.t, Float.hashCode(this.q) * 31, 31), 31)) * 31) + 1231;
    }
}
