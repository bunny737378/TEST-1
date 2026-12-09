package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class nv9 {
    public final List A;
    public final Integer B;
    public final String a;
    public final String b;
    public final Integer c;
    public final String d;
    public final String e;
    public final List f;
    public final Double g;
    public final Integer h;
    public final Integer i;
    public final ea8 j;
    public final String k;
    public final List l;
    public final List m;
    public final String n;
    public final String o;
    public final List p;
    public final String q;
    public final String r;
    public final List s;
    public final String t;
    public final String u;
    public final Map v;
    public final Double w;
    public final Double x;
    public final s25 y;
    public final List z;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ nv9(String str, String str2, Integer num, String str3, String str4, List list, Double d, Integer num2, Integer num3, ea8 ea8Var, String str5, List list2, List list3, String str6, String str7, List list4, String str8, String str9, List list5, String str10, String str11, Map map, Double d2, Double d3, s25 s25Var, ArrayList arrayList, List list6, Integer num4, int i) {
        String str12 = (i & 1048576) != 0 ? null : str11;
        Double d4 = (i & 4194304) != 0 ? null : d2;
        Double d5 = (i & 8388608) != 0 ? null : d3;
        s25 s25Var2 = (i & 16777216) != 0 ? null : s25Var;
        int i2 = i & 33554432;
        mp4 mp4Var = mp4.q;
        this(str, str2, num, str3, str4, list, d, num2, num3, ea8Var, str5, list2, list3, str6, str7, list4, str8, str9, list5, str10, str12, map, d4, d5, s25Var2, i2 != 0 ? mp4Var : arrayList, (i & 67108864) != 0 ? mp4Var : list6, (i & 134217728) != 0 ? null : num4);
    }

    public static nv9 a(nv9 nv9Var, String str, String str2, String str3, String str4, List list, Double d, Integer num, Integer num2, ea8 ea8Var, String str5, String str6, String str7, List list2, String str8, String str9, LinkedHashMap linkedHashMap, Double d2, s25 s25Var, Integer num3, int i) {
        String str10 = (i & 1) != 0 ? nv9Var.a : str;
        String str11 = (i & 2) != 0 ? nv9Var.b : str2;
        Integer num4 = nv9Var.c;
        String str12 = (i & 8) != 0 ? nv9Var.d : str3;
        String str13 = (i & 16) != 0 ? nv9Var.e : str4;
        List list3 = (i & 32) != 0 ? nv9Var.f : list;
        Double d3 = (i & 64) != 0 ? nv9Var.g : d;
        Integer num5 = (i & 128) != 0 ? nv9Var.h : num;
        Integer num6 = (i & 256) != 0 ? nv9Var.i : num2;
        ea8 ea8Var2 = (i & 512) != 0 ? nv9Var.j : ea8Var;
        String str14 = (i & 1024) != 0 ? nv9Var.k : str5;
        List list4 = nv9Var.l;
        List list5 = nv9Var.m;
        String str15 = (i & 8192) != 0 ? nv9Var.n : str6;
        String str16 = (i & 16384) != 0 ? nv9Var.o : str7;
        List list6 = (32768 & i) != 0 ? nv9Var.p : list2;
        String str17 = (65536 & i) != 0 ? nv9Var.q : str8;
        String str18 = nv9Var.r;
        List list7 = nv9Var.s;
        String str19 = (i & 524288) != 0 ? nv9Var.t : str9;
        String str20 = nv9Var.u;
        Map map = (i & 2097152) != 0 ? nv9Var.v : linkedHashMap;
        Double d4 = (i & 4194304) != 0 ? nv9Var.w : d2;
        Double d5 = nv9Var.x;
        s25 s25Var2 = (i & 16777216) != 0 ? nv9Var.y : s25Var;
        List list8 = nv9Var.z;
        List list9 = nv9Var.A;
        Integer num7 = (i & 134217728) != 0 ? nv9Var.B : num3;
        nv9Var.getClass();
        str10.getClass();
        str11.getClass();
        list3.getClass();
        list4.getClass();
        list5.getClass();
        map.getClass();
        list8.getClass();
        list9.getClass();
        return new nv9(str10, str11, num4, str12, str13, list3, d3, num5, num6, ea8Var2, str14, list4, list5, str15, str16, list6, str17, str18, list7, str19, str20, map, d4, d5, s25Var2, list8, list9, num7);
    }

    public final String b() {
        return this.a;
    }

    public final String c() {
        return this.t;
    }

    public final Map d() {
        return this.v;
    }

    public final String e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nv9)) {
            return false;
        }
        nv9 nv9Var = (nv9) obj;
        return e77.i(this.a, nv9Var.a) && e77.i(this.b, nv9Var.b) && e77.i(this.c, nv9Var.c) && e77.i(this.d, nv9Var.d) && e77.i(this.e, nv9Var.e) && e77.i(this.f, nv9Var.f) && e77.i(this.g, nv9Var.g) && e77.i(this.h, nv9Var.h) && e77.i(this.i, nv9Var.i) && e77.i(this.j, nv9Var.j) && e77.i(this.k, nv9Var.k) && e77.i(this.l, nv9Var.l) && e77.i(this.m, nv9Var.m) && e77.i(this.n, nv9Var.n) && e77.i(this.o, nv9Var.o) && e77.i(this.p, nv9Var.p) && e77.i(this.q, nv9Var.q) && e77.i(this.r, nv9Var.r) && e77.i(this.s, nv9Var.s) && e77.i(this.t, nv9Var.t) && e77.i(this.u, nv9Var.u) && e77.i(this.v, nv9Var.v) && e77.i(this.w, nv9Var.w) && e77.i(this.x, nv9Var.x) && e77.i(this.y, nv9Var.y) && e77.i(this.z, nv9Var.z) && e77.i(this.A, nv9Var.A) && e77.i(this.B, nv9Var.B);
    }

    public final Double f() {
        return this.g;
    }

    public final List g() {
        return this.z;
    }

    public final ea8 h() {
        return this.j;
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        Integer num = this.c;
        int iHashCode = (iE + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iF = bjb.f((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f);
        Double d = this.g;
        int iHashCode3 = (iF + (d == null ? 0 : d.hashCode())) * 31;
        Integer num2 = this.h;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.i;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        ea8 ea8Var = this.j;
        int iHashCode6 = (iHashCode5 + (ea8Var == null ? 0 : ea8Var.q.hashCode())) * 31;
        String str3 = this.k;
        int iF2 = bjb.f(bjb.f((iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.l), 31, this.m);
        String str4 = this.n;
        int iHashCode7 = (iF2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.o;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List list = this.p;
        int iHashCode9 = (iHashCode8 + (list == null ? 0 : list.hashCode())) * 31;
        String str6 = this.q;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.r;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        List list2 = this.s;
        int iHashCode12 = (iHashCode11 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str8 = this.t;
        int iHashCode13 = (iHashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.u;
        int iF3 = bvc.f((iHashCode13 + (str9 == null ? 0 : str9.hashCode())) * 31, 31, this.v);
        Double d2 = this.w;
        int iHashCode14 = (iF3 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.x;
        int iHashCode15 = (iHashCode14 + (d3 == null ? 0 : d3.hashCode())) * 31;
        s25 s25Var = this.y;
        int iF4 = bjb.f(bjb.f((iHashCode15 + (s25Var == null ? 0 : s25Var.hashCode())) * 31, 31, this.z), 31, this.A);
        Integer num4 = this.B;
        return iF4 + (num4 != null ? num4.hashCode() : 0);
    }

    public final Integer i() {
        return this.i;
    }

    public final String j() {
        return this.q;
    }

    public final String k() {
        return this.b;
    }

    public final List l() {
        return this.m;
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("MovieDetail(backendId=", this.a, ", title=", this.b, ", year=");
        fk2.v(this.c, ", overview=", this.d, ", posterUrl=", sbT);
        b3.x(sbT, this.e, ", fanartUrls=", this.f, ", rating=");
        sbT.append(this.g);
        sbT.append(", votes=");
        sbT.append(this.h);
        sbT.append(", runtime=");
        sbT.append(this.i);
        sbT.append(", released=");
        sbT.append(this.j);
        sbT.append(", status=");
        b3.x(sbT, this.k, ", genres=", this.l, ", trailers=");
        sbT.append(this.m);
        sbT.append(", certification=");
        sbT.append(this.n);
        sbT.append(", language=");
        b3.x(sbT, this.o, ", languages=", this.p, ", tagline=");
        tb2.A(sbT, this.q, ", homepage=", this.r, ", colors=");
        sbT.append(this.s);
        sbT.append(", englishTitle=");
        sbT.append(this.t);
        sbT.append(", animeType=");
        sbT.append(this.u);
        sbT.append(", externalIds=");
        sbT.append(this.v);
        sbT.append(", imdbRating=");
        sbT.append(this.w);
        sbT.append(", malRating=");
        sbT.append(this.x);
        sbT.append(", externalRatings=");
        sbT.append(this.y);
        sbT.append(", relatedRecommendations=");
        sbT.append(this.z);
        sbT.append(", relations=");
        sbT.append(this.A);
        sbT.append(", commentCount=");
        sbT.append(this.B);
        sbT.append(")");
        return sbT.toString();
    }

    public nv9(String str, String str2, Integer num, String str3, String str4, List list, Double d, Integer num2, Integer num3, ea8 ea8Var, String str5, List list2, List list3, String str6, String str7, List list4, String str8, String str9, List list5, String str10, String str11, Map map, Double d2, Double d3, s25 s25Var, List list6, List list7, Integer num4) {
        str.getClass();
        str2.getClass();
        list2.getClass();
        map.getClass();
        this.a = str;
        this.b = str2;
        this.c = num;
        this.d = str3;
        this.e = str4;
        this.f = list;
        this.g = d;
        this.h = num2;
        this.i = num3;
        this.j = ea8Var;
        this.k = str5;
        this.l = list2;
        this.m = list3;
        this.n = str6;
        this.o = str7;
        this.p = list4;
        this.q = str8;
        this.r = str9;
        this.s = list5;
        this.t = str10;
        this.u = str11;
        this.v = map;
        this.w = d2;
        this.x = d3;
        this.y = s25Var;
        this.z = list6;
        this.A = list7;
        this.B = num4;
    }
}
