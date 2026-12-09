package defpackage;

/* JADX INFO: loaded from: classes.dex */
final class p00<S> extends wr9 {
    public final jgi q;
    public final e4a t;
    public final t00 u;

    public p00(jgi jgiVar, e4a e4aVar, t00 t00Var) {
        this.q = jgiVar;
        this.t = e4aVar;
        this.u = t00Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        return new s00(this.q, this.t, this.u);
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        s00 s00Var = (s00) rr9Var;
        s00Var.G = this.q;
        s00Var.H = this.t;
        s00Var.I = this.u;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p00)) {
            return false;
        }
        p00 p00Var = (p00) obj;
        return e77.i(p00Var.q, this.q) && p00Var.t.equals(this.t);
    }

    public final int hashCode() {
        int iHashCode = this.u.hashCode() * 31;
        jgi jgiVar = this.q;
        return this.t.hashCode() + ((iHashCode + (jgiVar != null ? jgiVar.hashCode() : 0)) * 31);
    }
}
