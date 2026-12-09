package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class pqd extends wr9 {
    public final yqd q;
    public final dsa t;
    public final boolean u;
    public final boolean v;
    public final c3a w;

    public pqd(yqd yqdVar, dsa dsaVar, boolean z, boolean z2, c3a c3aVar) {
        this.q = yqdVar;
        this.t = dsaVar;
        this.u = z;
        this.v = z2;
        this.w = c3aVar;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        return new xqd(null, null, null, this.w, this.t, this.q, this.u, this.v);
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        ((xqd) rr9Var).O1(null, null, null, this.w, this.t, this.q, this.u, this.v);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pqd)) {
            return false;
        }
        pqd pqdVar = (pqd) obj;
        return e77.i(this.q, pqdVar.q) && this.t == pqdVar.t && this.u == pqdVar.u && this.v == pqdVar.v && e77.i(this.w, pqdVar.w);
    }

    public final int hashCode() {
        int iD = tb2.d(tb2.d((this.t.hashCode() + (this.q.hashCode() * 31)) * 961, 31, this.u), 961, this.v);
        c3a c3aVar = this.w;
        return (iD + (c3aVar != null ? c3aVar.hashCode() : 0)) * 31;
    }
}
