package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class u4g implements dxi {
    public final dxi q;
    public final long t;

    public u4g(dxi dxiVar, long j) {
        this.q = dxiVar;
        this.t = j;
    }

    @Override // defpackage.dxi
    public final boolean b() {
        return this.q.b();
    }

    @Override // defpackage.dxi
    public final long d(j30 j30Var, j30 j30Var2, j30 j30Var3) {
        return this.q.d(j30Var, j30Var2, j30Var3) + this.t;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u4g)) {
            return false;
        }
        u4g u4gVar = (u4g) obj;
        return u4gVar.t == this.t && e77.i(u4gVar.q, this.q);
    }

    @Override // defpackage.dxi
    public final j30 h(long j, j30 j30Var, j30 j30Var2, j30 j30Var3) {
        long j2 = this.t;
        return j < j2 ? j30Var3 : this.q.h(j - j2, j30Var, j30Var2, j30Var3);
    }

    public final int hashCode() {
        return Long.hashCode(this.t) + (this.q.hashCode() * 31);
    }

    @Override // defpackage.dxi
    public final j30 k(long j, j30 j30Var, j30 j30Var2, j30 j30Var3) {
        long j2 = this.t;
        return j < j2 ? j30Var : this.q.k(j - j2, j30Var, j30Var2, j30Var3);
    }
}
