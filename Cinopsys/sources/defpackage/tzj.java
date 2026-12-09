package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class tzj {
    public final bm2 a;

    public tzj(bm2 bm2Var) {
        this.a = bm2Var;
    }

    public final Object a(long j, xzj xzjVar) {
        qo6 qo6Var = qo6.c;
        String strK = bjb.k(j, "users/", "/follow");
        d60 d60Var = d60.t;
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, strK, d60Var, new drj(bm2Var, (byte) 10), xzjVar);
    }

    public final Object b(b0k b0kVar) {
        qo6 qo6Var = qo6.b;
        tw twVar = tw.v;
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "account/followers", twVar, new drj(bm2Var, (byte) 12), b0kVar);
    }

    public final Object c(b0k b0kVar) {
        qo6 qo6Var = qo6.b;
        tw twVar = tw.v;
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "account/following", twVar, new drj(bm2Var, (byte) 13), b0kVar);
    }

    public final Object d(long j, c0k c0kVar) {
        qo6 qo6Var = qo6.f;
        String strM = tb2.m("account/followers/", j);
        d60 d60Var = d60.t;
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, strM, d60Var, new drj(bm2Var, (byte) 26), c0kVar);
    }

    public final Object e(long j, String str, e0k e0kVar) {
        qo6 qo6Var = qo6.d;
        String strL = b3.l(j, "account/followers/requests/", "/", str);
        d60 d60Var = d60.t;
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, strL, d60Var, new drj(bm2Var, (byte) 27), e0kVar);
    }

    public final Object f(String str, tvj tvjVar) {
        qo6 qo6Var = qo6.b;
        arj arjVar = new arj(str, (byte) 4);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "search", arjVar, new drj(bm2Var, (byte) 28), tvjVar);
    }

    public final Object g(long j, i0k i0kVar) {
        qo6 qo6Var = qo6.f;
        String strK = bjb.k(j, "users/", "/follow");
        d60 d60Var = d60.t;
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, strK, d60Var, new drj(bm2Var, (byte) 29), i0kVar);
    }
}
