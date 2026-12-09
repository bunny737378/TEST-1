package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class c5f {
    public final bm2 a;

    public c5f(bm2 bm2Var) {
        this.a = bm2Var;
    }

    public final Object a(upf upfVar, v4f v4fVar) {
        qo6 qo6Var = qo6.c;
        njc njcVar = new njc(upfVar, (byte) 25);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "oauth2/token", njcVar, new s69(bm2Var, (byte) 15), v4fVar);
    }
}
