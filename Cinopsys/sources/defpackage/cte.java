package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class cte {
    public final String A;
    public final List B;
    public final String C;
    public final ore D;
    public final Map E;
    public final Double F;
    public final Double G;
    public final s25 H;
    public final List I;
    public final List J;
    public final Integer K;
    public final String a;
    public final String b;
    public final Integer c;
    public final String d;
    public final String e;
    public final String f;
    public final List g;
    public final Double h;
    public final Integer i;
    public final Integer j;
    public final ea8 k;
    public final String l;
    public final String m;
    public final String n;
    public final List o;
    public final List p;
    public final boolean q;
    public final String r;
    public final Integer s;
    public final Integer t;
    public final Integer u;
    public final List v;
    public final String w;
    public final String x;
    public final List y;
    public final String z;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ cte(String str, String str2, Integer num, String str3, String str4, String str5, List list, Double d, Integer num2, Integer num3, ea8 ea8Var, String str6, String str7, String str8, List list2, List list3, boolean z, String str9, Integer num4, Integer num5, Integer num6, List list4, String str10, String str11, List list5, String str12, String str13, List list6, String str14, ore oreVar, Map map, Double d2, Double d3, s25 s25Var, ArrayList arrayList, List list7, Integer num7, int i, int i2) {
        String str15 = (i & 8192) != 0 ? null : str8;
        String str16 = (131072 & i) != 0 ? null : str9;
        Double d4 = (i & Integer.MIN_VALUE) != 0 ? null : d2;
        Double d5 = (i2 & 1) != 0 ? null : d3;
        s25 s25Var2 = (i2 & 2) != 0 ? null : s25Var;
        int i3 = i2 & 4;
        mp4 mp4Var = mp4.q;
        this(str, str2, num, str3, str4, str5, list, d, num2, num3, ea8Var, str6, str7, str15, list2, list3, z, str16, num4, num5, num6, list4, str10, str11, list5, str12, str13, list6, str14, oreVar, map, d4, d5, s25Var2, i3 != 0 ? mp4Var : arrayList, (i2 & 8) != 0 ? mp4Var : list7, (i2 & 16) != 0 ? null : num7);
    }

    public static cte a(cte cteVar, String str, String str2, String str3, String str4, String str5, List list, Double d, Integer num, Integer num2, String str6, Integer num3, Integer num4, List list2, String str7, String str8, List list3, String str9, String str10, LinkedHashMap linkedHashMap, Double d2, s25 s25Var, Integer num5, int i, int i2) {
        String str11 = (i & 1) != 0 ? cteVar.a : str;
        String str12 = (i & 2) != 0 ? cteVar.b : str2;
        Integer num6 = cteVar.c;
        String str13 = (i & 8) != 0 ? cteVar.d : str3;
        String str14 = (i & 16) != 0 ? cteVar.e : str4;
        String str15 = (i & 32) != 0 ? cteVar.f : str5;
        List list4 = (i & 64) != 0 ? cteVar.g : list;
        Double d3 = (i & 128) != 0 ? cteVar.h : d;
        Integer num7 = (i & 256) != 0 ? cteVar.i : num;
        Integer num8 = (i & 512) != 0 ? cteVar.j : num2;
        ea8 ea8Var = cteVar.k;
        String str16 = (i & 2048) != 0 ? cteVar.l : str6;
        String str17 = cteVar.m;
        String str18 = cteVar.n;
        List list5 = cteVar.o;
        List list6 = cteVar.p;
        boolean z = cteVar.q;
        String str19 = cteVar.r;
        Integer num9 = (i & 262144) != 0 ? cteVar.s : num3;
        Integer num10 = cteVar.t;
        Integer num11 = (i & 1048576) != 0 ? cteVar.u : num4;
        List list7 = (i & 2097152) != 0 ? cteVar.v : list2;
        String str20 = (i & 4194304) != 0 ? cteVar.w : str7;
        String str21 = (i & 8388608) != 0 ? cteVar.x : str8;
        List list8 = (i & 16777216) != 0 ? cteVar.y : list3;
        String str22 = (i & 33554432) != 0 ? cteVar.z : str9;
        String str23 = cteVar.A;
        List list9 = cteVar.B;
        String str24 = (i & 268435456) != 0 ? cteVar.C : str10;
        ore oreVar = cteVar.D;
        Map map = (i & 1073741824) != 0 ? cteVar.E : linkedHashMap;
        Double d4 = (i & Integer.MIN_VALUE) != 0 ? cteVar.F : d2;
        Double d5 = cteVar.G;
        s25 s25Var2 = (i2 & 2) != 0 ? cteVar.H : s25Var;
        List list10 = cteVar.I;
        List list11 = cteVar.J;
        Integer num12 = (i2 & 16) != 0 ? cteVar.K : num5;
        cteVar.getClass();
        str11.getClass();
        str12.getClass();
        list4.getClass();
        list5.getClass();
        list6.getClass();
        list7.getClass();
        map.getClass();
        list10.getClass();
        list11.getClass();
        return new cte(str11, str12, num6, str13, str14, str15, list4, d3, num7, num8, ea8Var, str16, str17, str18, list5, list6, z, str19, num9, num10, num11, list7, str20, str21, list8, str22, str23, list9, str24, oreVar, map, d4, d5, s25Var2, list10, list11, num12);
    }

    public final ore b() {
        return this.D;
    }

    public final String c() {
        return this.r;
    }

    public final String d() {
        return this.a;
    }

    public final String e() {
        return this.C;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cte)) {
            return false;
        }
        cte cteVar = (cte) obj;
        return e77.i(this.a, cteVar.a) && e77.i(this.b, cteVar.b) && e77.i(this.c, cteVar.c) && e77.i(this.d, cteVar.d) && e77.i(this.e, cteVar.e) && e77.i(this.f, cteVar.f) && e77.i(this.g, cteVar.g) && e77.i(this.h, cteVar.h) && e77.i(this.i, cteVar.i) && e77.i(this.j, cteVar.j) && e77.i(this.k, cteVar.k) && e77.i(this.l, cteVar.l) && e77.i(this.m, cteVar.m) && e77.i(this.n, cteVar.n) && e77.i(this.o, cteVar.o) && e77.i(this.p, cteVar.p) && this.q == cteVar.q && e77.i(this.r, cteVar.r) && e77.i(this.s, cteVar.s) && e77.i(this.t, cteVar.t) && e77.i(this.u, cteVar.u) && e77.i(this.v, cteVar.v) && e77.i(this.w, cteVar.w) && e77.i(this.x, cteVar.x) && e77.i(this.y, cteVar.y) && e77.i(this.z, cteVar.z) && e77.i(this.A, cteVar.A) && e77.i(this.B, cteVar.B) && e77.i(this.C, cteVar.C) && e77.i(this.D, cteVar.D) && e77.i(this.E, cteVar.E) && e77.i(this.F, cteVar.F) && e77.i(this.G, cteVar.G) && e77.i(this.H, cteVar.H) && e77.i(this.I, cteVar.I) && e77.i(this.J, cteVar.J) && e77.i(this.K, cteVar.K);
    }

    public final Map f() {
        return this.E;
    }

    public final String g() {
        return this.f;
    }

    public final List h() {
        return this.o;
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        Integer num = this.c;
        int iHashCode = (iE + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int iF = bjb.f((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.g);
        Double d = this.h;
        int iHashCode4 = (iF + (d == null ? 0 : d.hashCode())) * 31;
        Integer num2 = this.i;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.j;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        ea8 ea8Var = this.k;
        int iHashCode7 = (iHashCode6 + (ea8Var == null ? 0 : ea8Var.q.hashCode())) * 31;
        String str4 = this.l;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.m;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.n;
        int iD = tb2.d(bjb.f(bjb.f((iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31, 31, this.o), 31, this.p), 31, this.q);
        String str7 = this.r;
        int iHashCode10 = (iD + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num4 = this.s;
        int iHashCode11 = (iHashCode10 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.t;
        int iHashCode12 = (iHashCode11 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.u;
        int iF2 = bjb.f((iHashCode12 + (num6 == null ? 0 : num6.hashCode())) * 31, 31, this.v);
        String str8 = this.w;
        int iHashCode13 = (iF2 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.x;
        int iHashCode14 = (iHashCode13 + (str9 == null ? 0 : str9.hashCode())) * 31;
        List list = this.y;
        int iHashCode15 = (iHashCode14 + (list == null ? 0 : list.hashCode())) * 31;
        String str10 = this.z;
        int iHashCode16 = (iHashCode15 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.A;
        int iHashCode17 = (iHashCode16 + (str11 == null ? 0 : str11.hashCode())) * 31;
        List list2 = this.B;
        int iHashCode18 = (iHashCode17 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str12 = this.C;
        int iHashCode19 = (iHashCode18 + (str12 == null ? 0 : str12.hashCode())) * 31;
        ore oreVar = this.D;
        int iF3 = bvc.f((iHashCode19 + (oreVar == null ? 0 : oreVar.hashCode())) * 31, 31, this.E);
        Double d2 = this.F;
        int iHashCode20 = (iF3 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.G;
        int iHashCode21 = (iHashCode20 + (d3 == null ? 0 : d3.hashCode())) * 31;
        s25 s25Var = this.H;
        int iF4 = bjb.f(bjb.f((iHashCode21 + (s25Var == null ? 0 : s25Var.hashCode())) * 31, 31, this.I), 31, this.J);
        Integer num7 = this.K;
        return iF4 + (num7 != null ? num7.hashCode() : 0);
    }

    public final String i() {
        return this.m;
    }

    public final String j() {
        return this.d;
    }

    public final Double k() {
        return this.h;
    }

    public final List l() {
        return this.I;
    }

    public final Integer m() {
        return this.j;
    }

    public final List n() {
        return this.v;
    }

    public final String o() {
        return this.l;
    }

    public final String p() {
        return this.z;
    }

    public final String q() {
        return this.b;
    }

    public final Integer r() {
        return this.t;
    }

    public final List s() {
        return this.p;
    }

    public final boolean t() {
        return this.q;
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("ShowDetail(backendId=", this.a, ", title=", this.b, ", year=");
        fk2.v(this.c, ", overview=", this.d, ", posterUrl=", sbT);
        tb2.A(sbT, this.e, ", fanartUrl=", this.f, ", fanartUrls=");
        sbT.append(this.g);
        sbT.append(", rating=");
        sbT.append(this.h);
        sbT.append(", votes=");
        fk2.y(sbT, this.i, ", runtime=", this.j, ", firstAired=");
        sbT.append(this.k);
        sbT.append(", status=");
        sbT.append(this.l);
        sbT.append(", network=");
        tb2.A(sbT, this.m, ", studio=", this.n, ", genres=");
        b3.y(sbT, this.o, ", trailers=", this.p, ", isAnime=");
        bjb.A(", animeType=", this.r, ", totalSeasons=", sbT, this.q);
        fk2.y(sbT, this.s, ", totalEpisodes=", this.t, ", airedEpisodes=");
        sbT.append(this.u);
        sbT.append(", seasons=");
        sbT.append(this.v);
        sbT.append(", certification=");
        tb2.A(sbT, this.w, ", language=", this.x, ", languages=");
        sbT.append(this.y);
        sbT.append(", tagline=");
        sbT.append(this.z);
        sbT.append(", homepage=");
        b3.x(sbT, this.A, ", colors=", this.B, ", englishTitle=");
        sbT.append(this.C);
        sbT.append(", airs=");
        sbT.append(this.D);
        sbT.append(", externalIds=");
        sbT.append(this.E);
        sbT.append(", imdbRating=");
        sbT.append(this.F);
        sbT.append(", malRating=");
        sbT.append(this.G);
        sbT.append(", externalRatings=");
        sbT.append(this.H);
        sbT.append(", relatedRecommendations=");
        b3.y(sbT, this.I, ", relations=", this.J, ", commentCount=");
        return fk2.n(sbT, this.K, ")");
    }

    public cte(String str, String str2, Integer num, String str3, String str4, String str5, List list, Double d, Integer num2, Integer num3, ea8 ea8Var, String str6, String str7, String str8, List list2, List list3, boolean z, String str9, Integer num4, Integer num5, Integer num6, List list4, String str10, String str11, List list5, String str12, String str13, List list6, String str14, ore oreVar, Map map, Double d2, Double d3, s25 s25Var, List list7, List list8, Integer num7) {
        str.getClass();
        str2.getClass();
        list2.getClass();
        map.getClass();
        this.a = str;
        this.b = str2;
        this.c = num;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = list;
        this.h = d;
        this.i = num2;
        this.j = num3;
        this.k = ea8Var;
        this.l = str6;
        this.m = str7;
        this.n = str8;
        this.o = list2;
        this.p = list3;
        this.q = z;
        this.r = str9;
        this.s = num4;
        this.t = num5;
        this.u = num6;
        this.v = list4;
        this.w = str10;
        this.x = str11;
        this.y = list5;
        this.z = str12;
        this.A = str13;
        this.B = list6;
        this.C = str14;
        this.D = oreVar;
        this.E = map;
        this.F = d2;
        this.G = d3;
        this.H = s25Var;
        this.I = list7;
        this.J = list8;
        this.K = num7;
    }
}
