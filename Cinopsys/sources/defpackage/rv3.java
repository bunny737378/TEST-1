package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class rv3 {
    static {
        bn1.O("mal", "anidb", "anilist", "kitsu", "crunchyroll");
    }

    public static String a(String str, wv0 wv0Var, String str2, String str3, String str4, boolean z, int i) {
        if ((i & 16) != 0) {
            str4 = null;
        }
        if ((i & 128) != 0) {
            z = false;
        }
        str.getClass();
        wv0Var.getClass();
        str2.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.add(b(wv0Var) + "=" + str2);
        if (z) {
            arrayList.add("isAnime=true");
        }
        if (str3 != null) {
            arrayList.add("tmdb=".concat(str3));
        }
        if (str4 != null) {
            arrayList.add("imdb=".concat(str4));
        }
        return cg5.n("cinopsys://", str, "?", ql2.R0(arrayList, "&", null, null, null, 62));
    }

    public static final String b(wv0 wv0Var) {
        wv0Var.getClass();
        int iOrdinal = wv0Var.ordinal();
        if (iOrdinal == 0) {
            return "trakt";
        }
        if (iOrdinal == 1) {
            return "simkl";
        }
        if (iOrdinal == 2) {
            return "mdblist";
        }
        if (iOrdinal == 3) {
            return "wetrakr";
        }
        qp3.c();
        return null;
    }
}
