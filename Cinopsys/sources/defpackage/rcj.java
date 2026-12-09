package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class rcj {
    public final bm2 a;

    public rcj(bm2 bm2Var) {
        this.a = bm2Var;
    }

    public final Object a(long j, eyj eyjVar) {
        qo6 qo6Var = qo6.b;
        String strM = tb2.m("collections/", j);
        d60 d60Var = d60.t;
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, strM, d60Var, new xdi(bm2Var, (byte) 17), eyjVar);
    }

    public final Object b(long j, String str, String str2, String str3, fyj fyjVar) {
        qo6 qo6Var = qo6.b;
        String strL = b3.l(j, "collections/", "/", str);
        rdi rdiVar = new rdi(str2, str3, (byte) 6);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, strL, rdiVar, new xdi(bm2Var, (byte) 18), fyjVar);
    }

    public final Object c(long j, int i, int i2, fej fejVar) {
        qo6 qo6Var = qo6.b;
        String strS = bjb.s(fk2.p(i, j, "shows/", "/seasons/"), "/episodes/", i2);
        d60 d60Var = d60.t;
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, strS, d60Var, new xdi(bm2Var, (byte) 21), fejVar);
    }

    public final Object d(long j, jyj jyjVar) {
        qo6 qo6Var = qo6.b;
        String strM = tb2.m("lists/", j);
        d60 d60Var = d60.t;
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, strM, d60Var, new xdi(bm2Var, (byte) 23), jyjVar);
    }

    public final Object e(long j, String str, int i, String str2, String str3, kyj kyjVar) {
        qo6 qo6Var = qo6.b;
        String strL = b3.l(j, "lists/", "/items/", str);
        vn8 vn8Var = new vn8(i, str2, str3, (byte) 12);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, strL, vn8Var, new xdi(bm2Var, (byte) 24), kyjVar);
    }

    public final Object f(long j, la3 la3Var, String str) {
        qo6 qo6Var = qo6.b;
        String str2 = str + "/" + j;
        ryi ryiVar = new ryi((byte) 6);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, str2, ryiVar, new qcj(bm2Var, (byte) 5), la3Var);
    }

    public final Object g(String str, String str2, String str3, la3 la3Var) {
        qo6 qo6Var = qo6.b;
        String strN = cg5.n("media/external/", str, "/", str2);
        i9i i9iVar = new i9i(str3, (byte) 26);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, strN, i9iVar, new qcj(bm2Var, (byte) 6), la3Var);
    }
}
