package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ydi {
    public final bm2 a;

    public ydi(bm2 bm2Var) {
        this.a = bm2Var;
    }

    public static Object b(ydi ydiVar, String str, zci zciVar) {
        bm2 bm2Var = ydiVar.a;
        return bm2Var.e(qo6.b, "users/{id}/watching", new e60(str, (byte) 10), new u9i(bm2Var, (byte) 3), zciVar);
    }

    public static Object c(ydi ydiVar, String str, String str2, int i, int i2, ojg ojgVar) {
        bm2 bm2Var = ydiVar.a;
        return bm2Var.e(qo6.b, "users/hidden/{section}", new xw4(str, str2, i, i2, (byte) 2), new w9i(bm2Var, (byte) 29), ojgVar);
    }

    public static Object d(ydi ydiVar, String str, String str2, int i, int i2, ojg ojgVar) {
        bm2 bm2Var = ydiVar.a;
        return bm2Var.e(qo6.b, "users/{id}/lists/{list_id}/items/{type}", new xw4(str, str2, i, i2, (byte) 3), new wdi(bm2Var, (byte) 1), ojgVar);
    }

    public static Object h(ydi ydiVar, int i, int i2, String str, String str2, String str3, String str4, la3 la3Var, int i3) {
        if ((i3 & 1) != 0) {
            i = 1;
        }
        int i4 = i;
        String str5 = (i3 & 4) != 0 ? null : str;
        String str6 = (i3 & 8) != 0 ? null : str2;
        String str7 = (i3 & 16) != 0 ? null : str3;
        bm2 bm2Var = ydiVar.a;
        return bm2Var.e(qo6.b, "sync/history", new un1(i4, i2, str5, str6, str7, str4), new u9i(bm2Var, (byte) 8), la3Var);
    }

    public static Object i(ydi ydiVar, ndi ndiVar) {
        bm2 bm2Var = ydiVar.a;
        return bm2Var.e(qo6.b, "sync/watchlist", new n4i((byte) 6), new u9i(bm2Var, (byte) 9), ndiVar);
    }

    public final Object a(String str, yd6 yd6Var, amg amgVar) {
        qo6 qo6Var = qo6.c;
        qdi qdiVar = new qdi(str, yd6Var, (byte) 1);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "users/hidden/{section}", qdiVar, new w9i(bm2Var, (byte) 8), amgVar);
    }

    public final Object e(String str, String str2, la3 la3Var) {
        qo6 qo6Var = qo6.b;
        rdi rdiVar = new rdi(str, str2, (byte) 1);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "movies/{id}", rdiVar, new wdi(bm2Var, (byte) 2), la3Var);
    }

    public final Object f(String str, idi idiVar) {
        qo6 qo6Var = qo6.b;
        e60 e60Var = new e60(str, (byte) 9);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "calendars/my/shows/{start_date}/{days}", e60Var, new u9i(bm2Var, (byte) 5), idiVar);
    }

    public final Object g(String str, String str2, la3 la3Var) {
        qo6 qo6Var = qo6.b;
        rdi rdiVar = new rdi(str, str2, (byte) 2);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "shows/{id}", rdiVar, new wdi(bm2Var, (byte) 8), la3Var);
    }

    public final Object j(qo6 qo6Var, String str, String str2, la3 la3Var) {
        boolean zX0 = xcg.X0(str);
        bm2 bm2Var = this.a;
        if (!zX0) {
            return bm2Var.e(qo6Var, "users/{user_id}/lists/{list_id}/like", new rdi(str, str2, (byte) 0), new wdi(bm2Var, (byte) 22), la3Var);
        }
        byte b = 21;
        return bm2Var.e(qo6Var, "lists/{list_id}/like", new i9i(str2, b), new wdi(bm2Var, b), la3Var);
    }

    public final Object k(String str, yd6 yd6Var, amg amgVar) {
        qo6 qo6Var = qo6.c;
        qdi qdiVar = new qdi(str, yd6Var, (byte) 0);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "users/hidden/{section}/remove", qdiVar, new wdi(bm2Var, (byte) 27), amgVar);
    }
}
