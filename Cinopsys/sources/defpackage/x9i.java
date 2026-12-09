package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class x9i {
    public final bm2 a;

    public x9i(bm2 bm2Var) {
        this.a = bm2Var;
    }

    public static Object A(int i, int i2, la3 la3Var, x9i x9iVar, String str, String str2) {
        bm2 bm2Var = x9iVar.a;
        return bm2Var.e(qo6.b, "users/{id}/ratings/movies/{rating}", new j9i((byte) 3, i, i2, str, str2), new v9i(bm2Var, (byte) 22), la3Var);
    }

    public static Object B(int i, int i2, la3 la3Var, x9i x9iVar, String str, String str2) {
        bm2 bm2Var = x9iVar.a;
        return bm2Var.e(qo6.b, "users/{id}/ratings/seasons/{rating}", new j9i((byte) 0, i, i2, str, str2), new v9i(bm2Var, (byte) 24), la3Var);
    }

    public static Object C(int i, int i2, la3 la3Var, x9i x9iVar, String str, String str2) {
        bm2 bm2Var = x9iVar.a;
        return bm2Var.e(qo6.b, "users/{id}/ratings/shows/{rating}", new j9i((byte) 1, i, i2, str, str2), new v9i(bm2Var, (byte) 26), la3Var);
    }

    public static Object D(x9i x9iVar, String str, int i, int i2, la3 la3Var, int i3) {
        if ((i3 & 2) != 0) {
            i = 1;
        }
        bm2 bm2Var = x9iVar.a;
        return bm2Var.e(qo6.b, "users/{id}/watched/movies", new k9i(str, i, i2, (byte) 9), new v9i(bm2Var, (byte) 28), la3Var);
    }

    public static Object E(x9i x9iVar, String str, int i, int i2, la3 la3Var, int i3) {
        if ((i3 & 2) != 0) {
            i = 1;
        }
        bm2 bm2Var = x9iVar.a;
        return bm2Var.e(qo6.b, "users/{id}/watched/shows", new k9i(str, i, i2, (byte) 7), new v9i(bm2Var, (byte) 29), la3Var);
    }

    public static Object F(x9i x9iVar, String str, int i, int i2, la3 la3Var, int i3) {
        if ((i3 & 8) != 0) {
            i = 1;
        }
        bm2 bm2Var = x9iVar.a;
        return bm2Var.e(qo6.b, "users/{id}/watchlist/movies/{sort_by}/{sort_how}", new n9i(str, "added", "desc", i, i2, (byte) 1), new w9i(bm2Var, (byte) 0), la3Var);
    }

    public static Object G(x9i x9iVar, String str, int i, int i2, la3 la3Var, int i3) {
        byte b = 1;
        int i4 = (i3 & 8) != 0 ? 1 : i;
        bm2 bm2Var = x9iVar.a;
        return bm2Var.e(qo6.b, "users/{id}/watchlist/shows/{sort_by}/{sort_how}", new n9i(str, "added", "desc", i4, i2, (byte) 2), new w9i(bm2Var, b), la3Var);
    }

    public static Object H(int i, la3 la3Var, x9i x9iVar, String str, String str2) {
        bm2 bm2Var = x9iVar.a;
        return bm2Var.e(qo6.b, "search/{type}", new vn8(str, str2, i, (byte) 9), new w9i(bm2Var, (byte) 4), la3Var);
    }

    public static Object J(x9i x9iVar, String str, String str2, s6c s6cVar) {
        bm2 bm2Var = x9iVar.a;
        return bm2Var.e(qo6.b, "search/{type}/exact", new sq3(str, str2, (byte) 27), new w9i(bm2Var, (byte) 6), s6cVar);
    }

    public static Object b(x9i x9iVar, String str, String str2, int i, zi8 zi8Var, la3 la3Var) {
        bm2 bm2Var = x9iVar.a;
        return bm2Var.e(qo6.b, "calendars/all/{type}/{start_date}/{days}", new o9i(str, str2, i, zi8Var, (byte) 0), new s9i(bm2Var, (byte) 4), la3Var);
    }

    public static Object c(x9i x9iVar, String str, String str2, int i, zi8 zi8Var, la3 la3Var) {
        bm2 bm2Var = x9iVar.a;
        return bm2Var.e(qo6.b, "calendars/all/{type}/{start_date}/{days}", new o9i(str, str2, i, zi8Var, (byte) 1), new s9i(bm2Var, (byte) 5), la3Var);
    }

    public static Object f(int i, la3 la3Var, x9i x9iVar, String str, String str2) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        bm2 bm2Var = x9iVar.a;
        return bm2Var.e(qo6.b, "movies/{id}", new sq3(str, str2, (byte) 24), new s9i(bm2Var, (byte) 21), la3Var);
    }

    public static Object g(int i, la3 la3Var, x9i x9iVar, String str, String str2) {
        bm2 bm2Var = x9iVar.a;
        return bm2Var.e(qo6.b, "movies/{id}/lists/{type}/{sort}", new wn8(str, str2, i, (byte) 3), new s9i(bm2Var, (byte) 22), la3Var);
    }

    public static Object h(x9i x9iVar, String str, la3 la3Var) {
        bm2 bm2Var = x9iVar.a;
        return bm2Var.e(qo6.b, "movies/{id}/ratings", new i9i(str, (byte) 19), new s9i(bm2Var, (byte) 23), la3Var);
    }

    public static Object j(x9i x9iVar, String str, uvh uvhVar) {
        bm2 bm2Var = x9iVar.a;
        return bm2Var.e(qo6.b, "people/{id}/movies", new i9i(str, (byte) 8), new t9i(bm2Var, (byte) 0), uvhVar);
    }

    public static Object k(x9i x9iVar, String str, uvh uvhVar) {
        bm2 bm2Var = x9iVar.a;
        return bm2Var.e(qo6.b, "people/{id}/shows", new i9i(str, (byte) 5), new t9i(bm2Var, (byte) 1), uvhVar);
    }

    public static Object m(x9i x9iVar, String str, int i, String str2, int i2, String str3, la3 la3Var, int i3) {
        int i4 = (i3 & 16) != 0 ? 30 : 1;
        if ((i3 & 64) != 0) {
            str3 = null;
        }
        bm2 bm2Var = x9iVar.a;
        return bm2Var.e(qo6.b, "shows/{id}/seasons/{season}/comments/{sort}", new l9i(str, i, str2, i2, i4, str3), new t9i(bm2Var, (byte) 13), la3Var);
    }

    public static Object n(int i, la3 la3Var, x9i x9iVar, String str, String str2) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        bm2 bm2Var = x9iVar.a;
        return bm2Var.e(qo6.b, "shows/{id}", new sq3(str, str2, (byte) 26), new t9i(bm2Var, (byte) 19), la3Var);
    }

    public static Object o(int i, la3 la3Var, x9i x9iVar, String str, String str2) {
        bm2 bm2Var = x9iVar.a;
        return bm2Var.e(qo6.b, "shows/{id}/lists/{type}/{sort}", new wn8(str, str2, i, (byte) 2), new t9i(bm2Var, (byte) 20), la3Var);
    }

    public static Object p(x9i x9iVar, String str, la3 la3Var) {
        bm2 bm2Var = x9iVar.a;
        return bm2Var.e(qo6.b, "shows/{id}/ratings", new i9i(str, (byte) 1), new t9i(bm2Var, (byte) 22), la3Var);
    }

    public static Object r(x9i x9iVar, String str, String str2, int i, int i2, zi8 zi8Var, String str3, la3 la3Var, int i3) {
        if ((i3 & 8) != 0) {
            i2 = 30;
        }
        int i4 = i2;
        bm2 bm2Var = x9iVar.a;
        return bm2Var.e(qo6.b, "movies/{type}/{period}", new q9i(str, str2, i, i4, zi8Var, str3, (byte) 0), new u9i(bm2Var, (byte) 0), la3Var);
    }

    public static Object s(x9i x9iVar, String str, String str2, int i, int i2, zi8 zi8Var, String str3, la3 la3Var, int i3) {
        if ((i3 & 8) != 0) {
            i2 = 30;
        }
        int i4 = i2;
        bm2 bm2Var = x9iVar.a;
        return bm2Var.e(qo6.b, "shows/{type}/{period}", new q9i(str, str2, i, i4, zi8Var, str3, (byte) 1), new u9i(bm2Var, (byte) 1), la3Var);
    }

    public static Object t(int i, int i2, la3 la3Var, x9i x9iVar, String str, String str2) {
        if ((i2 & 16) != 0) {
            str2 = null;
        }
        bm2 bm2Var = x9iVar.a;
        return bm2Var.e(qo6.b, "search/recent_by_id/global/{type}", new wn8(str, str2, i, (byte) 4), new v9i(bm2Var, (byte) 0), la3Var);
    }

    public static Object u(x9i x9iVar, String str, int i, int i2, la3 la3Var) {
        bm2 bm2Var = x9iVar.a;
        return bm2Var.e(qo6.b, "users/{id}/collection/movies", new k9i(str, i, i2, (byte) 6), new v9i(bm2Var, (byte) 1), la3Var);
    }

    public static Object v(x9i x9iVar, String str, int i, int i2, la3 la3Var) {
        bm2 bm2Var = x9iVar.a;
        return bm2Var.e(qo6.b, "users/{id}/collection/shows", new k9i(str, i, i2, (byte) 8), new v9i(bm2Var, (byte) 2), la3Var);
    }

    public static Object w(x9i x9iVar, String str, int i, int i2, la3 la3Var) {
        bm2 bm2Var = x9iVar.a;
        return bm2Var.e(qo6.b, "users/{id}/followers", new vmh(str, i, i2, (byte) 7), new v9i(bm2Var, (byte) 5), la3Var);
    }

    public static Object x(x9i x9iVar, String str, int i, int i2, la3 la3Var) {
        bm2 bm2Var = x9iVar.a;
        return bm2Var.e(qo6.b, "users/{id}/following", new vmh(str, i, i2, (byte) 5), new v9i(bm2Var, (byte) 6), la3Var);
    }

    public static Object y(x9i x9iVar, String str, la3 la3Var) {
        bm2 bm2Var = x9iVar.a;
        return bm2Var.e(qo6.b, "users/{id}", new i9i(str, (byte) 18), new v9i(bm2Var, (byte) 16), la3Var);
    }

    public static Object z(int i, int i2, la3 la3Var, x9i x9iVar, String str, String str2) {
        bm2 bm2Var = x9iVar.a;
        return bm2Var.e(qo6.b, "users/{id}/ratings/episodes/{rating}", new j9i((byte) 2, i, i2, str, str2), new v9i(bm2Var, (byte) 20), la3Var);
    }

    public final Object I(String str, String str2, String str3, String str4, la3 la3Var) {
        qo6 qo6Var = qo6.b;
        gyb gybVar = new gyb((Object) str, (Object) str2, (Object) str3, (Object) str4, (byte) 18);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "search/{id_type}/{id}", gybVar, new w9i(bm2Var, (byte) 5), la3Var);
    }

    public final Object a(b0d b0dVar, ps3 ps3Var) {
        qo6 qo6Var = qo6.c;
        tof tofVar = new tof((Object) b0dVar, (byte) 28);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "search/recent/", tofVar, new s9i(bm2Var, (byte) 0), ps3Var);
    }

    public final Object d(String str, la3 la3Var) {
        qo6 qo6Var = qo6.b;
        i9i i9iVar = new i9i(str, (byte) 16);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "genres/{type}", i9iVar, new s9i(bm2Var, (byte) 11), la3Var);
    }

    public final Object e(String str, t7i t7iVar) {
        qo6 qo6Var = qo6.b;
        i9i i9iVar = new i9i(str, (byte) 14);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "lists/{id}", i9iVar, new s9i(bm2Var, (byte) 16), t7iVar);
    }

    public final Object i(String str, v1i v1iVar) {
        qo6 qo6Var = qo6.b;
        i9i i9iVar = new i9i(str, (byte) 6);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "movies/{id}/sentiments", i9iVar, new s9i(bm2Var, (byte) 24), v1iVar);
    }

    public final Object l(long j, luh luhVar) {
        qo6 qo6Var = qo6.b;
        xa xaVar = new xa(j, (byte) 26);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "comments/{id}/reactions/summary", xaVar, new t9i(bm2Var, (byte) 8), luhVar);
    }

    public final Object q(String str, hbi hbiVar) {
        qo6 qo6Var = qo6.b;
        i9i i9iVar = new i9i(str, (byte) 7);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "shows/{id}/sentiments", i9iVar, new t9i(bm2Var, (byte) 25), hbiVar);
    }
}
