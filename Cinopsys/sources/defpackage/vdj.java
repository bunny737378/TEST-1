package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class vdj {
    public final bm2 a;

    public vdj(bm2 bm2Var) {
        this.a = bm2Var;
    }

    public final Object a(long j, ydj ydjVar) {
        qo6 qo6Var = qo6.f;
        String strM = tb2.m("sync/comments/", j);
        d60 d60Var = d60.t;
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, strM, d60Var, new qcj(bm2Var, (byte) 10), ydjVar);
    }

    public final Object b(long j, uej uejVar, zdj zdjVar) {
        qo6 qo6Var = qo6.e;
        String strM = tb2.m("comments/", j);
        udj udjVar = new udj(uejVar, (byte) 1);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, strM, udjVar, new qcj(bm2Var, (byte) 11), zdjVar);
    }

    public final Object c(long j, cej cejVar) {
        qo6 qo6Var = qo6.b;
        String strK = bjb.k(j, "comments/", "/replies");
        tw twVar = tw.v;
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, strK, twVar, new qcj(bm2Var, (byte) 13), cejVar);
    }

    public final Object d(long j, String str, kej kejVar) {
        qo6 qo6Var = qo6.b;
        String strK = bjb.k(j, "comments/", "/translate");
        i9i i9iVar = new i9i(str, (byte) 28);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, strK, i9iVar, new qcj(bm2Var, (byte) 19), kejVar);
    }
}
