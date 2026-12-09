package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z3h extends wr9 {
    public final w4h q;
    public final egi t;
    public final t5h u;
    public final boolean v;
    public final xd7 w;

    public z3h(w4h w4hVar, egi egiVar, t5h t5hVar, boolean z, xd7 xd7Var) {
        this.q = w4hVar;
        this.t = egiVar;
        this.u = t5hVar;
        this.v = z;
        this.w = xd7Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        return new a4h(this.q, this.t, this.u, this.v, this.w);
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        a4h a4hVar = (a4h) rr9Var;
        w4h w4hVar = a4hVar.I;
        w4h w4hVar2 = this.q;
        a4hVar.I = w4hVar2;
        w4hVar2.getClass();
        boolean z = this.v;
        a4hVar.J = z;
        w4hVar2.a.q.setValue(new c2h(this.t, this.u, z, !z, this.w.c == 4));
        if (e77.i(w4hVar, w4hVar2)) {
            return;
        }
        jo1 jo1Var = a4hVar.K;
        io1 io1Var = w4hVar2.g;
        io1 io1Var2 = jo1Var.G;
        if (io1Var2 != null) {
            io1Var2.a.l(jo1Var);
        }
        io1Var.a.b(jo1Var);
        jo1Var.G = io1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z3h)) {
            return false;
        }
        z3h z3hVar = (z3h) obj;
        return this.v == z3hVar.v && e77.i(this.q, z3hVar.q) && e77.i(this.t, z3hVar.t) && e77.i(this.u, z3hVar.u) && this.w.equals(z3hVar.w);
    }

    public final int hashCode() {
        return this.w.hashCode() + bvc.g(this.u, (this.t.hashCode() + ((this.q.hashCode() + (Boolean.hashCode(this.v) * 31)) * 31)) * 31, 961);
    }
}
