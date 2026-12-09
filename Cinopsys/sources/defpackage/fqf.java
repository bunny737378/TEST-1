package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class fqf {
    public static final eqf Companion = new eqf();
    public static final zj7[] y = {null, null, null, null, null, null, null, null, null, null, e77.H(ip7.t, new anf(2)), null, null, null, null, null, null, null, null, null, null, null, null, null};
    public final String a;
    public final String b;
    public final Integer c;
    public final String d;
    public final String e;
    public final iqf f;
    public final xaf g;
    public final String h;
    public final String i;
    public final String j;
    public final List k;
    public final String l;
    public final String m;
    public final Integer n;
    public final String o;
    public final String p;
    public final String q;
    public final Integer r;
    public final Integer s;
    public final Integer t;
    public final String u;
    public final String v;
    public final String w;
    public final String x;

    public /* synthetic */ fqf(int i, String str, String str2, Integer num, String str3, String str4, iqf iqfVar, xaf xafVar, String str5, String str6, String str7, List list, String str8, String str9, Integer num2, String str10, String str11, String str12, Integer num3, Integer num4, Integer num5, String str13, String str14, String str15, String str16) {
        if (65 != (i & 65)) {
            n7b.c0(i, 65, dqf.a.e());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str4;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = iqfVar;
        }
        this.g = xafVar;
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
            this.k = list;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = str8;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = str9;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = num2;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = str10;
        }
        if ((32768 & i) == 0) {
            this.p = null;
        } else {
            this.p = str11;
        }
        if ((65536 & i) == 0) {
            this.q = null;
        } else {
            this.q = str12;
        }
        if ((131072 & i) == 0) {
            this.r = null;
        } else {
            this.r = num3;
        }
        if ((262144 & i) == 0) {
            this.s = null;
        } else {
            this.s = num4;
        }
        if ((524288 & i) == 0) {
            this.t = null;
        } else {
            this.t = num5;
        }
        if ((1048576 & i) == 0) {
            this.u = null;
        } else {
            this.u = str13;
        }
        if ((2097152 & i) == 0) {
            this.v = null;
        } else {
            this.v = str14;
        }
        if ((4194304 & i) == 0) {
            this.w = null;
        } else {
            this.w = str15;
        }
        if ((i & 8388608) == 0) {
            this.x = null;
        } else {
            this.x = str16;
        }
    }

    public final String a() {
        return this.i;
    }

    public final String b() {
        return this.e;
    }

    public final List c() {
        return this.k;
    }

    public final xaf d() {
        return this.g;
    }

    public final String e() {
        return this.m;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fqf)) {
            return false;
        }
        fqf fqfVar = (fqf) obj;
        return e77.i(this.a, fqfVar.a) && e77.i(this.b, fqfVar.b) && e77.i(this.c, fqfVar.c) && e77.i(this.d, fqfVar.d) && e77.i(this.e, fqfVar.e) && e77.i(this.f, fqfVar.f) && e77.i(this.g, fqfVar.g) && e77.i(this.h, fqfVar.h) && e77.i(this.i, fqfVar.i) && e77.i(this.j, fqfVar.j) && e77.i(this.k, fqfVar.k) && e77.i(this.l, fqfVar.l) && e77.i(this.m, fqfVar.m) && e77.i(this.n, fqfVar.n) && e77.i(this.o, fqfVar.o) && e77.i(this.p, fqfVar.p) && e77.i(this.q, fqfVar.q) && e77.i(this.r, fqfVar.r) && e77.i(this.s, fqfVar.s) && e77.i(this.t, fqfVar.t) && e77.i(this.u, fqfVar.u) && e77.i(this.v, fqfVar.v) && e77.i(this.w, fqfVar.w) && e77.i(this.x, fqfVar.x);
    }

    public final String f() {
        return this.j;
    }

    public final String g() {
        return this.d;
    }

    public final iqf h() {
        return this.f;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        iqf iqfVar = this.f;
        int iHashCode6 = (this.g.hashCode() + ((iHashCode5 + (iqfVar == null ? 0 : iqfVar.hashCode())) * 31)) * 31;
        String str4 = this.h;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.i;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.j;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List list = this.k;
        int iHashCode10 = (iHashCode9 + (list == null ? 0 : list.hashCode())) * 31;
        String str7 = this.l;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.m;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num2 = this.n;
        int iHashCode13 = (iHashCode12 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str9 = this.o;
        int iHashCode14 = (iHashCode13 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.p;
        int iHashCode15 = (iHashCode14 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.q;
        int iHashCode16 = (iHashCode15 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Integer num3 = this.r;
        int iHashCode17 = (iHashCode16 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.s;
        int iHashCode18 = (iHashCode17 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.t;
        int iHashCode19 = (iHashCode18 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str12 = this.u;
        int iHashCode20 = (iHashCode19 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.v;
        int iHashCode21 = (iHashCode20 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.w;
        int iHashCode22 = (iHashCode21 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.x;
        return iHashCode22 + (str15 != null ? str15.hashCode() : 0);
    }

    public final String i() {
        return this.l;
    }

    public final String j() {
        return this.o;
    }

    public final String k() {
        return this.q;
    }

    public final String l() {
        return this.a;
    }

    public final String m() {
        return this.b;
    }

    public final Integer n() {
        return this.n;
    }

    public final String o() {
        return this.h;
    }

    public final Integer p() {
        return this.c;
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("SimklTrendingItem(title=", this.a, ", titleRomaji=", this.b, ", year=");
        fk2.v(this.c, ", poster=", this.d, ", fanart=", sbT);
        sbT.append(this.e);
        sbT.append(", ratings=");
        sbT.append(this.f);
        sbT.append(", ids=");
        sbT.append(this.g);
        sbT.append(", type=");
        sbT.append(this.h);
        sbT.append(", animeType=");
        tb2.A(sbT, this.i, ", overview=", this.j, ", genres=");
        sbT.append(this.k);
        sbT.append(", releaseDate=");
        sbT.append(this.l);
        sbT.append(", network=");
        b3.v(this.n, this.m, ", totalEpisodes=", ", runtime=", sbT);
        tb2.A(sbT, this.o, ", country=", this.p, ", status=");
        b3.v(this.r, this.q, ", rank=", ", planToWatch=", sbT);
        fk2.y(sbT, this.s, ", watched=", this.t, ", theater=");
        tb2.A(sbT, this.u, ", dvdDate=", this.v, ", metadata=");
        return cg5.r(sbT, this.w, ", trailer=", this.x, ")");
    }
}
