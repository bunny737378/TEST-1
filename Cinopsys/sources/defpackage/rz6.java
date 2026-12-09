package defpackage;

/* JADX INFO: loaded from: classes.dex */
final class rz6 extends wr9 {
    public final u57 q;
    public final tz6 t;

    public rz6(u57 u57Var, tz6 tz6Var) {
        this.q = u57Var;
        this.t = tz6Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        pz3 pz3VarA = this.t.a(this.q);
        sz6 sz6Var = new sz6();
        sz6Var.I = pz3VarA;
        sz6Var.t1(pz3VarA);
        return sz6Var;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        sz6 sz6Var = (sz6) rr9Var;
        pz3 pz3VarA = this.t.a(this.q);
        sz6Var.u1(sz6Var.I);
        sz6Var.I = pz3VarA;
        sz6Var.t1(pz3VarA);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rz6)) {
            return false;
        }
        rz6 rz6Var = (rz6) obj;
        return e77.i(this.q, rz6Var.q) && e77.i(this.t, rz6Var.t);
    }

    public final int hashCode() {
        return this.t.hashCode() + (this.q.hashCode() * 31);
    }
}
