package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class h0h extends wr9 {
    public final wph q;
    public final ha5 t;
    public final t2h u;
    public final db3 v;

    public h0h(wph wphVar, ha5 ha5Var, t2h t2hVar, db3 db3Var) {
        this.q = wphVar;
        this.t = ha5Var;
        this.u = t2hVar;
        this.v = db3Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        return new i0h(this.q, this.t, this.u, this.v);
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        i0h i0hVar = (i0h) rr9Var;
        i0hVar.I.a = null;
        wph wphVar = this.q;
        i0hVar.I = wphVar;
        wphVar.a = i0hVar;
        wphVar.b = i0hVar.F ? vph.u : vph.t;
        i0hVar.J = this.t;
        i0hVar.K = this.u;
        i0hVar.L = this.v;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0h)) {
            return false;
        }
        h0h h0hVar = (h0h) obj;
        return this.q == h0hVar.q && this.t == h0hVar.t && this.u == h0hVar.u && this.v == h0hVar.v;
    }

    public final int hashCode() {
        return this.v.hashCode() + ((this.u.hashCode() + ((this.t.hashCode() + (this.q.hashCode() * 31)) * 31)) * 31);
    }
}
