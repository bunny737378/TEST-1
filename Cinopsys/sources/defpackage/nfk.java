package defpackage;

/* JADX INFO: loaded from: classes.dex */
final class nfk extends wr9 {
    public final b84 q;
    public final boolean t;
    public final ut5 u;
    public final Object v;

    public nfk(b84 b84Var, boolean z, ut5 ut5Var, Object obj) {
        this.q = b84Var;
        this.t = z;
        this.u = ut5Var;
        this.v = obj;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        return new ofk(this.q, this.t, this.u);
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        ofk ofkVar = (ofk) rr9Var;
        ofkVar.u1(this.q);
        ofkVar.v1(this.t);
        ofkVar.t1(this.u);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || nfk.class != obj.getClass()) {
            return false;
        }
        nfk nfkVar = (nfk) obj;
        return this.q == nfkVar.q && this.t == nfkVar.t && this.v.equals(nfkVar.v);
    }

    public final int hashCode() {
        return this.v.hashCode() + tb2.d(this.q.hashCode() * 31, 31, this.t);
    }
}
