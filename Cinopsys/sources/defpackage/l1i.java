package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class l1i {
    public static final zj7[] B;
    public static final k1i Companion = new k1i();
    public final String A;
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
    public final Boolean x;
    public final Boolean y;
    public final String z;

    static {
        wwh wwhVar = new wwh((byte) 9);
        ip7 ip7Var = ip7.t;
        B = new zj7[]{null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, e77.H(ip7Var, wwhVar), e77.H(ip7Var, new wwh((byte) 10)), e77.H(ip7Var, new wwh((byte) 11)), e77.H(ip7Var, new wwh((byte) 12)), null, null, null, null, null, null, null};
    }

    public /* synthetic */ l1i(int i, String str, Integer num, yyh yyhVar, String str2, String str3, Integer num2, String str4, String str5, String str6, String str7, Double d, Integer num3, Integer num4, String str8, String str9, List list, List list2, List list3, List list4, String str10, bzh bzhVar, vth vthVar, String str11, Boolean bool, Boolean bool2, String str12) {
        if (5 != (i & 5)) {
            n7b.c0(i, 5, j1i.a.e());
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
            this.x = bool;
        }
        if ((16777216 & i) == 0) {
            this.y = null;
        } else {
            this.y = bool2;
        }
        if ((i & 33554432) == 0) {
            this.z = null;
        } else {
            this.z = str12;
        }
        this.A = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l1i)) {
            return false;
        }
        l1i l1iVar = (l1i) obj;
        return e77.i(this.a, l1iVar.a) && e77.i(this.b, l1iVar.b) && e77.i(this.c, l1iVar.c) && e77.i(this.d, l1iVar.d) && e77.i(this.e, l1iVar.e) && e77.i(this.f, l1iVar.f) && e77.i(this.g, l1iVar.g) && e77.i(this.h, l1iVar.h) && e77.i(this.i, l1iVar.i) && e77.i(this.j, l1iVar.j) && e77.i(this.k, l1iVar.k) && e77.i(this.l, l1iVar.l) && e77.i(this.m, l1iVar.m) && e77.i(this.n, l1iVar.n) && e77.i(this.o, l1iVar.o) && e77.i(this.p, l1iVar.p) && e77.i(this.q, l1iVar.q) && e77.i(this.r, l1iVar.r) && e77.i(this.s, l1iVar.s) && e77.i(this.t, l1iVar.t) && e77.i(this.u, l1iVar.u) && e77.i(this.v, l1iVar.v) && e77.i(this.w, l1iVar.w) && e77.i(this.x, l1iVar.x) && e77.i(this.y, l1iVar.y) && e77.i(this.z, l1iVar.z) && e77.i(this.A, l1iVar.A);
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
        Boolean bool = this.x;
        int iHashCode23 = (iHashCode22 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.y;
        int iHashCode24 = (iHashCode23 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str11 = this.z;
        int iHashCode25 = (iHashCode24 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.A;
        return iHashCode25 + (str12 != null ? str12.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("TraktMovie(title=", this.a, ", year=", this.b, ", ids=");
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
        sbO.append(", released=");
        sbO.append(this.w);
        sbO.append(", afterCredits=");
        sbO.append(this.x);
        sbO.append(", duringCredits=");
        sbO.append(this.y);
        sbO.append(", certification=");
        sbO.append(this.z);
        sbO.append(", englishTitle=");
        return tb2.q(sbO, this.A, ")");
    }

    public l1i(String str, Integer num, yyh yyhVar, String str2, String str3, Integer num2, String str4, String str5, String str6, String str7, Double d, Integer num3, Integer num4, String str8, String str9, List list, List list2, List list3, List list4, String str10, bzh bzhVar, vth vthVar, String str11, Boolean bool, Boolean bool2, String str12, String str13) {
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
        this.x = bool;
        this.y = bool2;
        this.z = str12;
        this.A = str13;
    }

    public /* synthetic */ l1i(String str, Integer num, yyh yyhVar, String str2, Integer num2, Double d, List list, bzh bzhVar, String str3, int i) {
        this(str, num, yyhVar, (String) null, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : num2, (String) null, (String) null, (String) null, (String) null, (i & 1024) != 0 ? null : d, (Integer) null, (Integer) null, (String) null, (String) null, (List) null, (List) null, (131072 & i) != 0 ? null : list, (List) null, (String) null, bzhVar, (vth) null, (i & 4194304) != 0 ? null : str3, (Boolean) null, (Boolean) null, (String) null, (String) null);
    }
}
