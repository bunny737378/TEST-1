package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class txi {
    public final x85 a = new x85((byte) 1);

    public final void a(long j, long j2) {
        this.a.b(j, j2);
    }

    public final long b() {
        return c(qsh.a(Float.MAX_VALUE, Float.MAX_VALUE));
    }

    public final long c(long j) {
        if (qxi.d(j) <= 0.0f || qxi.e(j) <= 0.0f) {
            j17.c("maximumVelocity should be a positive value. You specified=".concat(qxi.i(j)));
        }
        x85 x85Var = this.a;
        return qsh.a(((sxi) x85Var.b).b(qxi.d(j)), ((sxi) x85Var.c).b(qxi.e(j)));
    }

    public final void d() {
        x85 x85Var = this.a;
        sxi sxiVar = (sxi) x85Var.b;
        ao3[] ao3VarArr = sxiVar.d;
        ze0.H0(0, ao3VarArr.length, null, ao3VarArr);
        sxiVar.e = 0;
        sxi sxiVar2 = (sxi) x85Var.c;
        ao3[] ao3VarArr2 = sxiVar2.d;
        ze0.H0(0, ao3VarArr2.length, null, ao3VarArr2);
        sxiVar2.e = 0;
        x85Var.a = 0L;
    }
}
