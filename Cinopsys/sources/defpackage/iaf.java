package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class iaf {
    public static final z1d a = new z1d("^simkl_rw_(\\d+)$");
    public static final z1d b = new z1d("^simkl_rwep_(\\d+)_(\\d+)_(\\d+)$");

    public static String a(String str) {
        str.getClass();
        return xcg.v1(str, '_');
    }

    public static z1d b() {
        return b;
    }

    public static z1d c() {
        return a;
    }

    public static boolean d(String str) {
        str.getClass();
        return (edg.E0(str, "simkl_rw_", false) || edg.E0(str, "simkl_rwep_", false)) && !g(str);
    }

    public static boolean e(String str) {
        str.getClass();
        return edg.E0(str, "simkl_rwep_", false);
    }

    public static boolean f(String str) {
        str.getClass();
        return edg.E0(str, "simkl_rw_", false);
    }

    public static boolean g(String str) {
        str.getClass();
        return a.e(str) || b.e(str);
    }

    public static boolean h(String str) {
        str.getClass();
        return edg.E0(str, "simkl_movie_", false) || edg.E0(str, "simkl_ep_", false);
    }

    public static boolean i(String str) {
        str.getClass();
        return edg.E0(str, "local_", false);
    }

    public static String j(int i, int i2, long j) {
        return bjb.s(fk2.p(i, j, "simkl_rwep_", "_"), "_", i2);
    }

    public static String k(long j) {
        return tb2.m("simkl_rw_", j);
    }

    public static String l(String str) {
        String str2;
        str.getClass();
        ol8 ol8VarD = a.d(str);
        if (ol8VarD != null && (str2 = (String) ((ml8) ol8VarD.a()).get(1)) != null) {
            return str2;
        }
        ol8 ol8VarD2 = b.d(str);
        if (ol8VarD2 != null) {
            return (String) ((ml8) ol8VarD2.a()).get(1);
        }
        return null;
    }
}
