package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mth {
    public final bm2 a;

    public mth(bm2 bm2Var) {
        this.a = bm2Var;
    }

    public final Object a(bei beiVar, ul0 ul0Var) {
        qo6 qo6Var = qo6.c;
        tof tofVar = new tof((Object) beiVar, (byte) 25);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "https://auth.trakt.tv/oauth/token", tofVar, new ymh(bm2Var, (byte) 26), ul0Var);
    }

    public final Object b(s7i s7iVar, ja3 ja3Var) {
        qo6 qo6Var = qo6.c;
        tof tofVar = new tof((Object) s7iVar, (byte) 27);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "https://auth.trakt.tv/oauth/token", tofVar, new ymh(bm2Var, (byte) 28), ja3Var);
    }
}
