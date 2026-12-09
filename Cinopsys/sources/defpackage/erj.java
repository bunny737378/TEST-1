package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class erj {
    public final bm2 a;

    public erj(bm2 bm2Var) {
        this.a = bm2Var;
    }

    public static Object c(erj erjVar, long j, int i, int i2, tpj tpjVar) {
        bm2 bm2Var = erjVar.a;
        return bm2Var.e(qo6.b, bjb.k(j, "sync/lists/", "/items"), new r9i(i, i2, (byte) 1), new qcj(bm2Var, (byte) 27), tpjVar);
    }

    public final Object a(ppj ppjVar) {
        qo6 qo6Var = qo6.b;
        ryi ryiVar = new ryi((byte) 21);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "sync/lists/followed", ryiVar, new qcj(bm2Var, (byte) 24), ppjVar);
    }

    public final Object b(long j, la3 la3Var) {
        qo6 qo6Var = qo6.b;
        String strM = tb2.m("lists/", j);
        d60 d60Var = d60.t;
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, strM, d60Var, new qcj(bm2Var, (byte) 26), la3Var);
    }

    public final Object d(long j, String str, int i, String str2, String str3, kyj kyjVar) {
        qo6 qo6Var = qo6.b;
        String strL = b3.l(j, "lists/", "/items/", str);
        vn8 vn8Var = new vn8(i, str2, str3, (byte) 13);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, strL, vn8Var, new qcj(bm2Var, (byte) 28), kyjVar);
    }

    public final Object e(la3 la3Var) {
        qo6 qo6Var = qo6.b;
        tw twVar = tw.v;
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "sync/lists", twVar, new qcj(bm2Var, (byte) 29), la3Var);
    }

    public final Object f(long j, fqj fqjVar) {
        qo6 qo6Var = qo6.b;
        String strM = tb2.m("sync/lists/", j);
        d60 d60Var = d60.t;
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, strM, d60Var, new drj(bm2Var, (byte) 0), fqjVar);
    }
}
