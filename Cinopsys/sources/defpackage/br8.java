package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class br8 {
    public final bm2 a;

    public br8(bm2 bm2Var) {
        this.a = bm2Var;
    }

    public final Object a(long j, fn8 fn8Var) {
        qo6 qo6Var = qo6.f;
        xa xaVar = new xa(j, (byte) 12);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "discussion/comments/{id}", xaVar, new df7(bm2Var, (byte) 25), fn8Var);
    }

    public final Object b(long j, fn8 fn8Var) {
        qo6 qo6Var = qo6.f;
        xa xaVar = new xa(j, (byte) 13);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "discussion/replies/{id}", xaVar, new df7(bm2Var, (byte) 26), fn8Var);
    }
}
