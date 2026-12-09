package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class hai {
    public static final zj7[] C;
    public static final gai Companion = new gai();
    public final String A;
    public final String B;
    public final String a;
    public final Integer b;
    public final yyh c;
    public final String d;
    public final String e;
    public final Integer f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final Double k;
    public final Integer l;
    public final Integer m;
    public final String n;
    public final String o;
    public final List p;
    public final List q;
    public final List r;
    public final List s;
    public final String t;
    public final bzh u;
    public final vth v;
    public final String w;
    public final Integer x;
    public final String y;
    public final cth z;

    static {
        wwh wwhVar = new wwh((byte) 13);
        ip7 ip7Var = ip7.t;
        C = new zj7[]{null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, e77.H(ip7Var, wwhVar), e77.H(ip7Var, new wwh((byte) 14)), e77.H(ip7Var, new wwh((byte) 15)), e77.H(ip7Var, new wwh((byte) 16)), null, null, null, null, null, null, null, null};
    }

    public /* synthetic */ hai(int i, String str, Integer num, yyh yyhVar, String str2, String str3, Integer num2, String str4, String str5, String str6, String str7, Double d, Integer num3, Integer num4, String str8, String str9, List list, List list2, List list3, List list4, String str10, bzh bzhVar, vth vthVar, String str11, Integer num5, String str12, cth cthVar, String str13) {
        if (5 != (i & 5)) {
            n7b.c0(i, 5, fai.a.e());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
        this.c = yyhVar;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str3;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = num2;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str4;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str5;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str6;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = str7;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = d;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = num3;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = num4;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = str8;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = str9;
        }
        if ((32768 & i) == 0) {
            this.p = null;
        } else {
            this.p = list;
        }
        if ((65536 & i) == 0) {
            this.q = null;
        } else {
            this.q = list2;
        }
        if ((131072 & i) == 0) {
            this.r = null;
        } else {
            this.r = list3;
        }
        if ((262144 & i) == 0) {
            this.s = null;
        } else {
            this.s = list4;
        }
        if ((524288 & i) == 0) {
            this.t = null;
        } else {
            this.t = str10;
        }
        if ((1048576 & i) == 0) {
            this.u = null;
        } else {
            this.u = bzhVar;
        }
        if ((2097152 & i) == 0) {
            this.v = null;
        } else {
            this.v = vthVar;
        }
        if ((4194304 & i) == 0) {
            this.w = null;
        } else {
            this.w = str11;
        }
        if ((8388608 & i) == 0) {
            this.x = null;
        } else {
            this.x = num5;
        }
        if ((16777216 & i) == 0) {
            this.y = null;
        } else {
            this.y = str12;
        }
        if ((33554432 & i) == 0) {
            this.z = null;
        } else {
            this.z = cthVar;
        }
        if ((i & 67108864) == 0) {
            this.A = null;
        } else {
            this.A = str13;
        }
        this.B = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hai)) {
            return false;
        }
        hai haiVar = (hai) obj;
        return e77.i(this.a, haiVar.a) && e77.i(this.b, haiVar.b) && e77.i(this.c, haiVar.c) && e77.i(this.d, haiVar.d) && e77.i(this.e, haiVar.e) && e77.i(this.f, haiVar.f) && e77.i(this.g, haiVar.g) && e77.i(this.h, haiVar.h) && e77.i(this.i, haiVar.i) && e77.i(this.j, haiVar.j) && e77.i(this.k, haiVar.k) && e77.i(this.l, haiVar.l) && e77.i(this.m, haiVar.m) && e77.i(this.n, haiVar.n) && e77.i(this.o, haiVar.o) && e77.i(this.p, haiVar.p) && e77.i(this.q, haiVar.q) && e77.i(this.r, haiVar.r) && e77.i(this.s, haiVar.s) && e77.i(this.t, haiVar.t) && e77.i(this.u, haiVar.u) && e77.i(this.v, haiVar.v) && e77.i(this.w, haiVar.w) && e77.i(this.x, haiVar.x) && e77.i(this.y, haiVar.y) && e77.i(this.z, haiVar.z) && e77.i(this.A, haiVar.A) && e77.i(this.B, haiVar.B);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iHashCode2 = (this.c.hashCode() + ((iHashCode + (num == null ? 0 : num.hashCode())) * 31)) * 31;
        String str = this.d;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.f;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.g;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.h;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.i;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.j;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Double d = this.k;
        int iHashCode10 = (iHashCode9 + (d == null ? 0 : d.hashCode())) * 31;
        Integer num3 = this.l;
        int iHashCode11 = (iHashCode10 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.m;
        int iHashCode12 = (iHashCode11 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str7 = this.n;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.o;
        int iHashCode14 = (iHashCode13 + (str8 == null ? 0 : str8.hashCode())) * 31;
        List list = this.p;
        int iHashCode15 = (iHashCode14 + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.q;
        int iHashCode16 = (iHashCode15 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List list3 = this.r;
        int iHashCode17 = (iHashCode16 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List list4 = this.s;
        int iHashCode18 = (iHashCode17 + (list4 == null ? 0 : list4.hashCode())) * 31;
        String str9 = this.t;
        int iHashCode19 = (iHashCode18 + (str9 == null ? 0 : str9.hashCode())) * 31;
        bzh bzhVar = this.u;
        int iHashCode20 = (iHashCode19 + (bzhVar == null ? 0 : bzhVar.hashCode())) * 31;
        vth vthVar = this.v;
        int iHashCode21 = (iHashCode20 + (vthVar == null ? 0 : vthVar.hashCode())) * 31;
        String str10 = this.w;
        int iHashCode22 = (iHashCode21 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Integer num5 = this.x;
        int iHashCode23 = (iHashCode22 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str11 = this.y;
        int iHashCode24 = (iHashCode23 + (str11 == null ? 0 : str11.hashCode())) * 31;
        cth cthVar = this.z;
        int iHashCode25 = (iHashCode24 + (cthVar == null ? 0 : cthVar.hashCode())) * 31;
        String str12 = this.A;
        int iHashCode26 = (iHashCode25 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.B;
        return iHashCode26 + (str13 != null ? str13.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("TraktShow(title=", this.a, ", year=", this.b, ", ids=");
        sbO.append(this.c);
        sbO.append(", tagline=");
        sbO.append(this.d);
        sbO.append(", overview=");
        b3.v(this.f, this.e, ", runtime=", ", country=", sbO);
        tb2.A(sbO, this.g, ", trailer=", this.h, ", homepage=");
        tb2.A(sbO, this.i, ", status=", this.j, ", rating=");
        sbO.append(this.k);
        sbO.append(", votes=");
        sbO.append(this.l);
        sbO.append(", commentCount=");
        fk2.v(this.m, ", updatedAt=", this.n, ", language=", sbO);
        b3.x(sbO, this.o, ", languages=", this.p, ", availableTranslations=");
        b3.y(sbO, this.q, ", genres=", this.r, ", subgenres=");
        sbO.append(this.s);
        sbO.append(", originalTitle=");
        sbO.append(this.t);
        sbO.append(", images=");
        sbO.append(this.u);
        sbO.append(", colors=");
        sbO.append(this.v);
        sbO.append(", firstAired=");
        b3.v(this.x, this.w, ", airedEpisodes=", ", certification=", sbO);
        sbO.append(this.y);
        sbO.append(", airs=");
        sbO.append(this.z);
        sbO.append(", network=");
        return cg5.r(sbO, this.A, ", englishTitle=", this.B, ")");
    }

    public hai(String str, Integer num, yyh yyhVar, String str2, String str3, Integer num2, String str4, String str5, String str6, String str7, Double d, Integer num3, Integer num4, String str8, String str9, List list, List list2, List list3, List list4, String str10, bzh bzhVar, vth vthVar, String str11, Integer num5, String str12, cth cthVar, String str13, String str14) {
        str.getClass();
        yyhVar.getClass();
        this.a = str;
        this.b = num;
        this.c = yyhVar;
        this.d = str2;
        this.e = str3;
        this.f = num2;
        this.g = str4;
        this.h = str5;
        this.i = str6;
        this.j = str7;
        this.k = d;
        this.l = num3;
        this.m = num4;
        this.n = str8;
        this.o = str9;
        this.p = list;
        this.q = list2;
        this.r = list3;
        this.s = list4;
        this.t = str10;
        this.u = bzhVar;
        this.v = vthVar;
        this.w = str11;
        this.x = num5;
        this.y = str12;
        this.z = cthVar;
        this.A = str13;
        this.B = str14;
    }

    public /* synthetic */ hai(String str, Integer num, yyh yyhVar, String str2, Integer num2, Double d, List list, bzh bzhVar, String str3, Integer num3, int i) {
        this(str, (i & 2) != 0 ? null : num, yyhVar, (String) null, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : num2, (String) null, (String) null, (String) null, (String) null, (i & 1024) != 0 ? null : d, (Integer) null, (Integer) null, (String) null, (String) null, (List) null, (List) null, (131072 & i) != 0 ? null : list, (List) null, (String) null, bzhVar, (vth) null, (4194304 & i) != 0 ? null : str3, (i & 8388608) != 0 ? null : num3, (String) null, (cth) null, (String) null, (String) null);
    }
}
