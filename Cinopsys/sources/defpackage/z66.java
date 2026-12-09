package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z66 implements qnb {
    public final um q;
    public final cna t;
    public long u = 0;

    public z66(um umVar, cna cnaVar) {
        this.q = umVar;
        this.t = cnaVar;
    }

    @Override // defpackage.qnb
    public final long d(long j, long j2, w47 w47Var, eh7 eh7Var) {
        long jA = this.t.a();
        if ((9223372034707292159L & jA) == 9205357640488583168L) {
            jA = this.u;
        }
        this.u = jA;
        return r47.d(r47.d(w47Var.d(), bv3.J(jA)), this.q.a(j2, 0L, eh7Var));
    }
}
