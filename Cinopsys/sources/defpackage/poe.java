package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class poe implements md4 {
    public final roe q;
    public final long t;
    public final Object u;
    public final fy1 v;

    public poe(roe roeVar, long j, Object obj, fy1 fy1Var) {
        this.q = roeVar;
        this.t = j;
        this.u = obj;
        this.v = fy1Var;
    }

    @Override // defpackage.md4
    public final void a() {
        roe roeVar = this.q;
        synchronized (roeVar) {
            if (this.t >= roeVar.r()) {
                Object[] objArr = roeVar.z;
                objArr.getClass();
                long j = this.t;
                if (objArr[((int) j) & (objArr.length - 1)] == this) {
                    soe.c(objArr, j, soe.a);
                    roeVar.j();
                }
            }
        }
    }
}
