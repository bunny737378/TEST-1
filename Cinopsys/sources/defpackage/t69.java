package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class t69 {
    public final bm2 a;

    public t69(bm2 bm2Var) {
        this.a = bm2Var;
    }

    public static Object b(t69 t69Var, String str, String str2, la3 la3Var) {
        bm2 bm2Var = t69Var.a;
        return bm2Var.e(qo6.b, "sync/history/{mediatype}/{provider}/{id}", new sq3(str, str2, (byte) 3), new ar8(bm2Var, (byte) 18), la3Var);
    }

    public static Object c(t69 t69Var, String str, String str2, zt8 zt8Var, int i) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        bm2 bm2Var = t69Var.a;
        return bm2Var.e(qo6.b, "sync/journal", new sq3(str, str2, (byte) 4), new ar8(bm2Var, (byte) 19), zt8Var);
    }

    public static Object d(t69 t69Var, String str, la3 la3Var, int i) {
        if ((i & 1) != 0) {
            str = null;
        }
        bm2 bm2Var = t69Var.a;
        return bm2Var.e(qo6.b, "sync/watched", new bf6(str, (byte) 23), new ar8(bm2Var, (byte) 24), la3Var);
    }

    public final Object a(ym8 ym8Var, k69 k69Var) {
        qo6 qo6Var = qo6.c;
        o69 o69Var = new o69((Object) ym8Var, (byte) 2);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "checkin", o69Var, new ar8(bm2Var, (byte) 12), k69Var);
    }

    public final Object e(w69 w69Var, s59 s59Var) {
        qo6 qo6Var = qo6.c;
        r69 r69Var = new r69(w69Var, (byte) 1);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "tmdb/show/", r69Var, new ar8(bm2Var, (byte) 26), s59Var);
    }
}
