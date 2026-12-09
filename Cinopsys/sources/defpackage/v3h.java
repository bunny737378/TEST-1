package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class v3h extends wr9 {
    public final t5h q;
    public final byte t;
    public final int u;
    public final boolean v;
    public final boolean w;
    public final mb6 x;

    /* JADX WARN: Multi-variable type inference failed */
    public v3h(t5h t5hVar, int i, int i2, boolean z, boolean z2, mb6 mb6Var) {
        this.q = t5hVar;
        this.t = i;
        this.u = i2;
        this.v = z;
        this.w = z2;
        this.x = mb6Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        w3h w3hVar = new w3h();
        w3hVar.G = this.q;
        w3hVar.H = this.t;
        w3hVar.I = this.u;
        w3hVar.J = this.v;
        w3hVar.K = this.w;
        w3hVar.L = this.x;
        w3hVar.N = -1;
        w3hVar.O = -1;
        w3hVar.P = -1;
        return w3hVar;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        w3h w3hVar = (w3h) rr9Var;
        t5h t5hVar = w3hVar.G;
        t5h t5hVar2 = this.q;
        if (!e77.i(t5hVar, t5hVar2)) {
            t5h t5hVarH0 = qgl.h0(t5hVar2, rn3.S(w3hVar).S);
            w3hVar.u1(t5hVarH0, (fn5) bki.p(w3hVar, x13.g));
            w3hVar.Q = t5hVarH0;
            w3hVar.G = t5hVar2;
            w3hVar.M = true;
        }
        byte b = w3hVar.H;
        byte b2 = this.t;
        int i = this.u;
        boolean z = this.v;
        boolean z2 = this.w;
        mb6 mb6Var = this.x;
        if (b != b2 || w3hVar.I != i || w3hVar.J != z || w3hVar.K != z2 || !cf4.c(w3hVar.L.a(), mb6Var.a())) {
            w3hVar.H = b2;
            w3hVar.I = i;
            w3hVar.J = z;
            w3hVar.K = z2;
            w3hVar.L = mb6Var;
            w3hVar.M = true;
        }
        if (w3hVar.M) {
            bf3.L(w3hVar);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v3h)) {
            return false;
        }
        v3h v3hVar = (v3h) obj;
        return e77.i(this.q, v3hVar.q) && this.t == v3hVar.t && this.u == v3hVar.u && this.v == v3hVar.v && this.w == v3hVar.w && e77.i(this.x, v3hVar.x);
    }

    public final int hashCode() {
        return this.x.hashCode() + tb2.d(tb2.d(((((this.q.hashCode() * 31) + this.t) * 31) + this.u) * 31, 31, this.v), 31, this.w);
    }
}
