package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class bne {
    public static final String a = xw0.a(wv0.u).g;
    public static final String b = xw0.a(wv0.v).g;
    public static final String c = xw0.a(wv0.w).g;
    public static final String d = xw0.a(wv0.x).g;

    public static String a(wv0 wv0Var, String str, String str2) {
        wv0Var.getClass();
        str.getClass();
        str2.getClass();
        String strG = g(wv0Var, str2);
        StringBuilder sbT = tb2.t("Check out ", str, "'s profile on ", xw0.a(wv0Var).b, "\n");
        sbT.append(strG);
        return sbT.toString();
    }

    public static String b(wv0 wv0Var, String str, Integer num, String str2, String str3, boolean z) {
        wv0Var.getClass();
        str.getClass();
        str3.getClass();
        if (num != null) {
            str = str + " (" + num + ")";
        }
        return lra.p(str, "\n", i(wv0Var, str2, str3, z));
    }

    public static String c(wv0 wv0Var, boolean z, String str, Integer num, String str2, String str3, boolean z2, Integer num2) {
        String str4;
        wv0Var.getClass();
        str.getClass();
        str3.getClass();
        if (num2 == null || num2.intValue() <= 0) {
            if (!z) {
                return b(wv0Var, str, num, str2, str3, z2);
            }
            if (num != null) {
                str = str + " (" + num + ")";
            }
            return lra.p(str, "\n", f(wv0Var, str2, str3, z2));
        }
        if (num != null) {
            str4 = str + " (" + num + ")";
        } else {
            str4 = str;
        }
        int iIntValue = num2.intValue();
        z1d z1dVar = zpa.a;
        StringBuilder sb = new StringBuilder("https://cinopsysapp.com/open?" + (z ? "movie" : "show") + "=" + iIntValue);
        if (!xcg.X0(str)) {
            sb.append("&t=".concat(as4.K(str)));
        }
        if (num != null) {
            sb.append("&y=" + num);
        }
        return lra.p(str4, "\n", sb.toString());
    }

    public static String d(Integer num, String str) {
        if (num != null) {
            str = str + " " + num;
        }
        return lra.p("https://letterboxd.com/search/", edg.B0(as4.K(str), "+", "%20", false), "/");
    }

    public static String e(Integer num, String str) {
        str.getClass();
        if (num != null) {
            str = str + " " + num;
        }
        return lra.p("https://www.metacritic.com/search/", edg.B0(as4.K(str), "+", "%20", false), "/");
    }

    public static String f(wv0 wv0Var, String str, String str2, boolean z) {
        wv0Var.getClass();
        str2.getClass();
        int iOrdinal = wv0Var.ordinal();
        if (iOrdinal == 0) {
            if (str == null) {
                str = str2;
            }
            return cg5.m(a, "/movies/", str);
        }
        if (iOrdinal == 1) {
            return l(z ? ane.v : ane.t, str2, str);
        }
        if (iOrdinal == 2) {
            return k("movie", str2);
        }
        if (iOrdinal == 3) {
            return cg5.m(d, "/movies/", str2);
        }
        qp3.c();
        return null;
    }

    public static String g(wv0 wv0Var, String str) {
        wv0Var.getClass();
        str.getClass();
        int iOrdinal = wv0Var.ordinal();
        if (iOrdinal == 0) {
            return cg5.m(a, "/users/", str);
        }
        if (iOrdinal == 1) {
            return cg5.m(b, "/", str);
        }
        if (iOrdinal == 2) {
            return cg5.m(c, "/lists/", str);
        }
        if (iOrdinal == 3) {
            return cg5.m(d, "/user/", str);
        }
        qp3.c();
        return null;
    }

    public static String h(Integer num, String str) {
        if (num != null) {
            str = str + " " + num;
        }
        return "https://www.rottentomatoes.com/search?search=".concat(as4.K(str));
    }

    public static String i(wv0 wv0Var, String str, String str2, boolean z) {
        wv0Var.getClass();
        str2.getClass();
        int iOrdinal = wv0Var.ordinal();
        if (iOrdinal == 0) {
            if (str == null) {
                str = str2;
            }
            return cg5.m(a, "/shows/", str);
        }
        if (iOrdinal == 1) {
            return l(z ? ane.v : ane.u, str2, str);
        }
        if (iOrdinal == 2) {
            return k("show", str2);
        }
        if (iOrdinal == 3) {
            return cg5.m(d, "/shows/", str2);
        }
        qp3.c();
        return null;
    }

    public static String j(int i, boolean z) {
        return "https://www.themoviedb.org/" + (z ? "movie" : "tv") + "/" + i;
    }

    public static String k(String str, String str2) {
        Integer numH0 = edg.H0(str2);
        String str3 = c;
        if (numH0 == null) {
            return str3;
        }
        return str3 + "/" + str + "/tmdb/" + numH0.intValue();
    }

    public static String l(ane aneVar, String str, String str2) {
        str.getClass();
        return bjb.q("https://simkl.com/", aneVar.q, "/", str, (str2 == null || xcg.X0(str2)) ? "" : "/".concat(str2));
    }
}
