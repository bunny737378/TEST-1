package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ne6 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final Integer f;
    public final String g;
    public final Integer h;
    public final String i;
    public final Integer j;
    public final String k;
    public final String l;
    public final Integer m;
    public final Integer n;
    public final Integer o;
    public final String p;
    public final String q;
    public final String r;
    public final Double s;
    public final boolean t;
    public final String u;
    public final Integer v;

    public ne6(String str, String str2, String str3, String str4, String str5, Integer num, String str6, Integer num2, String str7, Integer num3, String str8, String str9, Integer num4, Integer num5, Integer num6, String str10, String str11, String str12, Double d, boolean z, String str13, Integer num7) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = num;
        this.g = str6;
        this.h = num2;
        this.i = str7;
        this.j = num3;
        this.k = str8;
        this.l = str9;
        this.m = num4;
        this.n = num5;
        this.o = num6;
        this.p = str10;
        this.q = str11;
        this.r = str12;
        this.s = d;
        this.t = z;
        this.u = str13;
        this.v = num7;
    }

    public final boolean a() {
        return o7g.j0(this.v, this.u);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ne6)) {
            return false;
        }
        ne6 ne6Var = (ne6) obj;
        return e77.i(this.a, ne6Var.a) && e77.i(this.b, ne6Var.b) && e77.i(this.c, ne6Var.c) && e77.i(this.d, ne6Var.d) && e77.i(this.e, ne6Var.e) && e77.i(this.f, ne6Var.f) && e77.i(this.g, ne6Var.g) && e77.i(this.h, ne6Var.h) && e77.i(this.i, ne6Var.i) && e77.i(this.j, ne6Var.j) && e77.i(this.k, ne6Var.k) && e77.i(this.l, ne6Var.l) && e77.i(this.m, ne6Var.m) && e77.i(this.n, ne6Var.n) && e77.i(this.o, ne6Var.o) && e77.i(this.p, ne6Var.p) && e77.i(this.q, ne6Var.q) && e77.i(this.r, ne6Var.r) && e77.i(this.s, ne6Var.s) && this.t == ne6Var.t && e77.i(this.u, ne6Var.u) && e77.i(this.v, ne6Var.v);
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.e(bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
        Integer num = this.f;
        int iHashCode = (iE + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.g;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.h;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.i;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num3 = this.j;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str3 = this.k;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.l;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num4 = this.m;
        int iHashCode8 = (iHashCode7 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.n;
        int iHashCode9 = (iHashCode8 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.o;
        int iHashCode10 = (iHashCode9 + (num6 == null ? 0 : num6.hashCode())) * 31;
        String str5 = this.p;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.q;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.r;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Double d = this.s;
        int iD = tb2.d((iHashCode13 + (d == null ? 0 : d.hashCode())) * 31, 31, this.t);
        String str8 = this.u;
        int iHashCode14 = (iD + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num7 = this.v;
        return iHashCode14 + (num7 != null ? num7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("HistoryDisplayItem(backendHistoryId=", this.a, ", watchedAt=", this.b, ", mediaAction=");
        tb2.A(sbT, this.c, ", mediaType=", this.d, ", mediaBackendId=");
        b3.v(this.f, this.e, ", mediaTmdbId=", ", mediaTitle=", sbT);
        b3.v(this.h, this.g, ", mediaYear=", ", showBackendId=", sbT);
        b3.v(this.j, this.i, ", showTmdbId=", ", showTitle=", sbT);
        tb2.A(sbT, this.k, ", englishTitle=", this.l, ", seasonNumber=");
        fk2.y(sbT, this.m, ", episodeNumber=", this.n, ", runtime=");
        fk2.v(this.o, ", stillUrl=", this.p, ", posterUrl=", sbT);
        tb2.A(sbT, this.q, ", fanartUrl=", this.r, ", rating=");
        sbT.append(this.s);
        sbT.append(", isAnime=");
        sbT.append(this.t);
        sbT.append(", animeType=");
        sbT.append(this.u);
        sbT.append(", airedEpisodes=");
        sbT.append(this.v);
        sbT.append(")");
        return sbT.toString();
    }
}
