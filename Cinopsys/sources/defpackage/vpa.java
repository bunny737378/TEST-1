package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class vpa {
    public static final z1d a = new z1d("^tt\\d+$");

    /* JADX WARN: Code duplicated, block: B:10:0x001d  */
    /* JADX WARN: Code duplicated, block: B:12:0x0021  */
    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    /* JADX WARN: Code duplicated, block: B:16:0x002a  */
    public static String a(ypa ypaVar) {
        Integer num;
        String strC;
        ypaVar.getClass();
        String str = ypaVar.b;
        if (str == null || (strC = xcg.y1(str).toString()) == null) {
            num = ypaVar.c;
            if (num != null) {
                if (num.intValue() <= 0) {
                    num = null;
                }
                if (num != null) {
                    strC = bjb.C(num.intValue(), "tmdb:");
                }
            }
            return null;
        }
        if (!a.e(strC)) {
            strC = null;
        }
        if (strC == null) {
            num = ypaVar.c;
            if (num != null) {
                if (num.intValue() <= 0) {
                    num = null;
                }
                if (num != null) {
                    strC = bjb.C(num.intValue(), "tmdb:");
                }
            }
            return null;
        }
        return cg5.n("nuvio://meta?type=", ypaVar.a ? "movie" : "series", "&id=", edg.B0(strC, ":", "%3A", false));
    }

    public static String b(ypa ypaVar, String str) {
        ypaVar.getClass();
        str.getClass();
        if (ypaVar.a) {
            return "https://watch.plex.tv/movie/".concat(str);
        }
        String strConcat = "https://watch.plex.tv/show/".concat(str);
        Integer num = ypaVar.f;
        if (num == null) {
            return strConcat;
        }
        int iIntValue = num.intValue();
        Integer num2 = ypaVar.g;
        if (num2 == null) {
            return strConcat + "/season/" + iIntValue;
        }
        return strConcat + "/season/" + iIntValue + "/episode/" + num2.intValue();
    }

    public static String c(ypa ypaVar) {
        String string;
        ypaVar.getClass();
        String str = ypaVar.b;
        if (str != null && (string = xcg.y1(str).toString()) != null) {
            if (!a.e(string)) {
                string = null;
            }
            if (string != null) {
                if (ypaVar.a) {
                    return cg5.n("stremio:///detail/movie/", string, "/", string);
                }
                Integer num = ypaVar.f;
                if (num == null) {
                    return "stremio:///detail/series/".concat(string);
                }
                int iIntValue = num.intValue();
                Integer num2 = ypaVar.g;
                if (num2 == null) {
                    return "stremio:///detail/series/" + string + "?season=" + iIntValue;
                }
                int iIntValue2 = num2.intValue();
                StringBuilder sbT = tb2.t("stremio:///detail/series/", string, "/", string, ":");
                sbT.append(iIntValue);
                sbT.append(":");
                sbT.append(iIntValue2);
                return sbT.toString();
            }
        }
        return null;
    }
}
