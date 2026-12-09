package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ev1 {
    public final String a;
    public final Integer b;
    public final String c;
    public final Integer d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final int i;
    public final int j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final Double o;
    public final Integer p;
    public final vw1 q;
    public final Integer r;
    public final String s;
    public final List t;
    public final Integer u;
    public final String v;
    public final List w;
    public final String x;

    public /* synthetic */ ev1(String str, Integer num, String str2, Integer num2, String str3, String str4, String str5, String str6, int i, int i2, String str7, String str8, String str9, String str10, Double d, vw1 vw1Var, Integer num3, String str11, List list, Integer num4, String str12, List list2, String str13, int i3) {
        this(str, num, str2, (i3 & 8) != 0 ? null : num2, (i3 & 16) != 0 ? null : str3, str4, str5, str6, i, i2, str7, str8, str9, str10, (i3 & 16384) != 0 ? null : d, (Integer) null, vw1Var, (131072 & i3) != 0 ? null : num3, (262144 & i3) != 0 ? null : str11, (524288 & i3) != 0 ? mp4.q : list, (1048576 & i3) != 0 ? null : num4, str12, (i3 & 4194304) != 0 ? null : list2, str13);
    }

    public static ev1 a(ev1 ev1Var, String str, String str2, int i) {
        String str3 = ev1Var.a;
        Integer num = ev1Var.b;
        String str4 = ev1Var.c;
        Integer num2 = ev1Var.d;
        String str5 = ev1Var.e;
        String str6 = ev1Var.f;
        String str7 = ev1Var.g;
        String str8 = (i & 128) != 0 ? ev1Var.h : str;
        int i2 = ev1Var.i;
        String str9 = str8;
        int i3 = ev1Var.j;
        String str10 = (i & 1024) != 0 ? ev1Var.k : str2;
        String str11 = ev1Var.l;
        String str12 = ev1Var.m;
        String str13 = ev1Var.n;
        Double d = ev1Var.o;
        String str14 = str10;
        Integer num3 = ev1Var.p;
        vw1 vw1Var = ev1Var.q;
        Integer num4 = ev1Var.r;
        String str15 = ev1Var.s;
        List list = ev1Var.t;
        Integer num5 = ev1Var.u;
        String str16 = ev1Var.v;
        List list2 = ev1Var.w;
        String str17 = ev1Var.x;
        str3.getClass();
        str4.getClass();
        str12.getClass();
        str13.getClass();
        list.getClass();
        return new ev1(str3, num, str4, num2, str5, str6, str7, str9, i2, i3, str14, str11, str12, str13, d, num3, vw1Var, num4, str15, list, num5, str16, list2, str17);
    }

    public final String b() {
        return this.m;
    }

    public final int c() {
        return this.j;
    }

    public final String d() {
        return this.h;
    }

    public final int e() {
        return this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ev1)) {
            return false;
        }
        ev1 ev1Var = (ev1) obj;
        return e77.i(this.a, ev1Var.a) && e77.i(this.b, ev1Var.b) && e77.i(this.c, ev1Var.c) && e77.i(this.d, ev1Var.d) && e77.i(this.e, ev1Var.e) && e77.i(this.f, ev1Var.f) && e77.i(this.g, ev1Var.g) && e77.i(this.h, ev1Var.h) && this.i == ev1Var.i && this.j == ev1Var.j && e77.i(this.k, ev1Var.k) && e77.i(this.l, ev1Var.l) && e77.i(this.m, ev1Var.m) && e77.i(this.n, ev1Var.n) && e77.i(this.o, ev1Var.o) && e77.i(this.p, ev1Var.p) && e77.i(this.q, ev1Var.q) && e77.i(this.r, ev1Var.r) && e77.i(this.s, ev1Var.s) && e77.i(this.t, ev1Var.t) && e77.i(this.u, ev1Var.u) && e77.i(this.v, ev1Var.v) && e77.i(this.w, ev1Var.w) && e77.i(this.x, ev1Var.x);
    }

    public final String f() {
        return this.a;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iE = bjb.e((iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31, this.c);
        Integer num2 = this.d;
        int iHashCode2 = (iE + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.e;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.g;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.h;
        int iB = bjb.b(this.j, bjb.b(this.i, (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31, 31), 31);
        String str5 = this.k;
        int iHashCode6 = (iB + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.l;
        int iE2 = bjb.e(bjb.e((iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31, 31, this.m), 31, this.n);
        Double d = this.o;
        int iHashCode7 = (iE2 + (d == null ? 0 : d.hashCode())) * 31;
        Integer num3 = this.p;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        vw1 vw1Var = this.q;
        int iHashCode9 = (iHashCode8 + (vw1Var == null ? 0 : vw1Var.hashCode())) * 31;
        Integer num4 = this.r;
        int iHashCode10 = (iHashCode9 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str7 = this.s;
        int iF = bjb.f((iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31, 31, this.t);
        Integer num5 = this.u;
        int iHashCode11 = (iF + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str8 = this.v;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        List list = this.w;
        int iHashCode13 = (iHashCode12 + (list == null ? 0 : list.hashCode())) * 31;
        String str9 = this.x;
        return iHashCode13 + (str9 != null ? str9.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("CalendarEpisodeItem(showBackendId=", this.a, ", showTmdbId=", this.b, ", showTitle=");
        b3.v(this.d, this.c, ", year=", ", imdbId=", sbO);
        tb2.A(sbO, this.e, ", posterUrl=", this.f, ", fanartUrl=");
        tb2.A(sbO, this.g, ", overview=", this.h, ", seasonNumber=");
        lra.B(sbO, this.i, ", episodeNumber=", this.j, ", episodeTitle=");
        tb2.A(sbO, this.k, ", episodeBackendId=", this.l, ", airDate=");
        tb2.A(sbO, this.m, ", formattedAirDate=", this.n, ", rating=");
        sbO.append(this.o);
        sbO.append(", userRating=");
        sbO.append(this.p);
        sbO.append(", relativeAirDate=");
        sbO.append(this.q);
        sbO.append(", runtime=");
        sbO.append(this.r);
        sbO.append(", certification=");
        b3.x(sbO, this.s, ", genres=", this.t, ", airedEpisodes=");
        fk2.v(this.u, ", network=", this.v, ", posterColors=", sbO);
        sbO.append(this.w);
        sbO.append(", episodeType=");
        sbO.append(this.x);
        sbO.append(")");
        return sbO.toString();
    }

    public ev1(String str, Integer num, String str2, Integer num2, String str3, String str4, String str5, String str6, int i, int i2, String str7, String str8, String str9, String str10, Double d, Integer num3, vw1 vw1Var, Integer num4, String str11, List list, Integer num5, String str12, List list2, String str13) {
        str.getClass();
        str2.getClass();
        str9.getClass();
        str10.getClass();
        list.getClass();
        this.a = str;
        this.b = num;
        this.c = str2;
        this.d = num2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = i;
        this.j = i2;
        this.k = str7;
        this.l = str8;
        this.m = str9;
        this.n = str10;
        this.o = d;
        this.p = num3;
        this.q = vw1Var;
        this.r = num4;
        this.s = str11;
        this.t = list;
        this.u = num5;
        this.v = str12;
        this.w = list2;
        this.x = str13;
    }
}
