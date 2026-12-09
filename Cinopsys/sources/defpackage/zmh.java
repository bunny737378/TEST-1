package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class zmh {
    public final bm2 a;

    public zmh(bm2 bm2Var) {
        this.a = bm2Var;
    }

    public static /* synthetic */ Object e(zmh zmhVar, int i, String str, la3 la3Var, int i2) {
        if ((i2 & 4) != 0) {
            str = "release_dates,watch/providers,credits,keywords";
        }
        return zmhVar.d(i, la3Var, null, str);
    }

    public static Object m(zmh zmhVar, int i, String str, rc6 rc6Var) {
        bm2 bm2Var = zmhVar.a;
        return bm2Var.e(qo6.b, "tv/{tv_id}", new xn8(i, str, (byte) 3), new ymh(bm2Var, (byte) 19), rc6Var);
    }

    public static Object n(zmh zmhVar, String str, String str2, la3 la3Var, int i) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        bm2 bm2Var = zmhVar.a;
        byte b = 21;
        return bm2Var.e(qo6.b, "search/movie", new sq3(str, str2, b), new ymh(bm2Var, b), la3Var);
    }

    public static Object o(zmh zmhVar, String str, String str2, vo8 vo8Var) {
        bm2 bm2Var = zmhVar.a;
        return bm2Var.e(qo6.b, "search/person", new sq3(str, str2, (byte) 23), new ymh(bm2Var, (byte) 22), vo8Var);
    }

    public static Object p(zmh zmhVar, String str, String str2, la3 la3Var, int i) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        bm2 bm2Var = zmhVar.a;
        return bm2Var.e(qo6.b, "search/tv", new sq3(str, str2, (byte) 20), new ymh(bm2Var, (byte) 23), la3Var);
    }

    public final Object a(String str, String str2, la3 la3Var) {
        qo6 qo6Var = qo6.b;
        sq3 sq3Var = new sq3(str, str2, (byte) 22);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "find/{external_id}", sq3Var, new dff(bm2Var, (byte) 25), la3Var);
    }

    public final Object b(int i, int i2, int i3, la3 la3Var, String str) {
        qo6 qo6Var = qo6.b;
        wmh wmhVar = new wmh((byte) 1, i, i2, i3, str);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "tv/{tv_id}/season/{season_number}/episode/{episode_number}", wmhVar, new dff(bm2Var, (byte) 27), la3Var);
    }

    public final Object c(int i, la3 la3Var, String str) {
        qo6 qo6Var = qo6.b;
        xn8 xn8Var = new xn8(i, str, (byte) 1);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "movie/{movie_id}/credits", xn8Var, new dff(bm2Var, (byte) 28), la3Var);
    }

    public final Object d(int i, la3 la3Var, String str, String str2) {
        qo6 qo6Var = qo6.b;
        vn8 vn8Var = new vn8(i, str, str2, (byte) 4);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "movie/{movie_id}", vn8Var, new dff(bm2Var, (byte) 29), la3Var);
    }

    public final Object f(int i, ojg ojgVar, String str) {
        qo6 qo6Var = qo6.b;
        xn8 xn8Var = new xn8(i, str, (byte) 5);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "movie/{movie_id}/images", xn8Var, new ymh(bm2Var, (byte) 1), ojgVar);
    }

    public final Object g(int i, ojg ojgVar, String str) {
        qo6 qo6Var = qo6.b;
        xn8 xn8Var = new xn8(i, str, (byte) 7);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "movie/{movie_id}/videos", xn8Var, new ymh(bm2Var, (byte) 5), ojgVar);
    }

    public final Object h(int i, la3 la3Var, String str, String str2) {
        qo6 qo6Var = qo6.b;
        vn8 vn8Var = new vn8(i, str, str2, (byte) 3);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "person/{person_id}", vn8Var, new ymh(bm2Var, (byte) 7), la3Var);
    }

    public final Object i(int i, int i2, la3 la3Var, String str) {
        qo6 qo6Var = qo6.b;
        vmh vmhVar = new vmh(i, i2, str, (byte) 1);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "tv/{tv_id}/season/{season_number}", vmhVar, new ymh(bm2Var, (byte) 10), la3Var);
    }

    public final Object j(int i, la3 la3Var, String str, String str2) {
        qo6 qo6Var = qo6.b;
        vn8 vn8Var = new vn8(i, str, str2, (byte) 2);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "tv/{tv_id}", vn8Var, new ymh(bm2Var, (byte) 13), la3Var);
    }

    public final Object k(int i, ojg ojgVar, String str) {
        qo6 qo6Var = qo6.b;
        xn8 xn8Var = new xn8(i, str, (byte) 4);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "tv/{tv_id}/images", xn8Var, new ymh(bm2Var, (byte) 14), ojgVar);
    }

    public final Object l(int i, ojg ojgVar, String str) {
        qo6 qo6Var = qo6.b;
        xn8 xn8Var = new xn8(i, str, (byte) 6);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "tv/{tv_id}/videos", xn8Var, new ymh(bm2Var, (byte) 18), ojgVar);
    }
}
