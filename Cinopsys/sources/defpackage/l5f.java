package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class l5f {
    public static final k5f Companion = new k5f();
    public static final zj7[] v = {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, e77.H(ip7.t, new b4f(5)), null};
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final xaf f;
    public final String g;
    public final Integer h;
    public final Integer i;
    public final Integer j;
    public final iqf k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;
    public final Integer p;
    public final String q;
    public final String r;
    public final String s;
    public final List t;
    public final String u;

    public /* synthetic */ l5f(int i, String str, String str2, String str3, String str4, String str5, xaf xafVar, String str6, Integer num, Integer num2, Integer num3, iqf iqfVar, String str7, String str8, String str9, String str10, Integer num4, String str11, String str12, String str13, List list, String str14) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str4;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str5;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = xafVar;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str6;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = num;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = num2;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = num3;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = iqfVar;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = str7;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = str8;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = str9;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = str10;
        }
        if ((32768 & i) == 0) {
            this.p = null;
        } else {
            this.p = num4;
        }
        if ((65536 & i) == 0) {
            this.q = null;
        } else {
            this.q = str11;
        }
        if ((131072 & i) == 0) {
            this.r = null;
        } else {
            this.r = str12;
        }
        if ((262144 & i) == 0) {
            this.s = null;
        } else {
            this.s = str13;
        }
        if ((524288 & i) == 0) {
            this.t = null;
        } else {
            this.t = list;
        }
        if ((i & 1048576) == 0) {
            this.u = null;
        } else {
            this.u = str14;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l5f)) {
            return false;
        }
        l5f l5fVar = (l5f) obj;
        return e77.i(this.a, l5fVar.a) && e77.i(this.b, l5fVar.b) && e77.i(this.c, l5fVar.c) && e77.i(this.d, l5fVar.d) && e77.i(this.e, l5fVar.e) && e77.i(this.f, l5fVar.f) && e77.i(this.g, l5fVar.g) && e77.i(this.h, l5fVar.h) && e77.i(this.i, l5fVar.i) && e77.i(this.j, l5fVar.j) && e77.i(this.k, l5fVar.k) && e77.i(this.l, l5fVar.l) && e77.i(this.m, l5fVar.m) && e77.i(this.n, l5fVar.n) && e77.i(this.o, l5fVar.o) && e77.i(this.p, l5fVar.p) && e77.i(this.q, l5fVar.q) && e77.i(this.r, l5fVar.r) && e77.i(this.s, l5fVar.s) && e77.i(this.t, l5fVar.t) && e77.i(this.u, l5fVar.u);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        xaf xafVar = this.f;
        int iHashCode6 = (iHashCode5 + (xafVar == null ? 0 : xafVar.hashCode())) * 31;
        String str6 = this.g;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.h;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.i;
        int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.j;
        int iHashCode10 = (iHashCode9 + (num3 == null ? 0 : num3.hashCode())) * 31;
        iqf iqfVar = this.k;
        int iHashCode11 = (iHashCode10 + (iqfVar == null ? 0 : iqfVar.hashCode())) * 31;
        String str7 = this.l;
        int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.m;
        int iHashCode13 = (iHashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.n;
        int iHashCode14 = (iHashCode13 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.o;
        int iHashCode15 = (iHashCode14 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Integer num4 = this.p;
        int iHashCode16 = (iHashCode15 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str11 = this.q;
        int iHashCode17 = (iHashCode16 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.r;
        int iHashCode18 = (iHashCode17 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.s;
        int iHashCode19 = (iHashCode18 + (str13 == null ? 0 : str13.hashCode())) * 31;
        List list = this.t;
        int iHashCode20 = (iHashCode19 + (list == null ? 0 : list.hashCode())) * 31;
        String str14 = this.u;
        return iHashCode20 + (str14 != null ? str14.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("SimklCalendarV2Metadata(title=", this.a, ", titleRomaji=", this.b, ", url=");
        tb2.A(sbT, this.c, ", poster=", this.d, ", fanart=");
        sbT.append(this.e);
        sbT.append(", ids=");
        sbT.append(this.f);
        sbT.append(", releaseDate=");
        b3.v(this.h, this.g, ", rank=", ", watched=", sbT);
        fk2.y(sbT, this.i, ", planToWatch=", this.j, ", ratings=");
        sbT.append(this.k);
        sbT.append(", country=");
        sbT.append(this.l);
        sbT.append(", originalLanguage=");
        tb2.A(sbT, this.m, ", runtime=", this.n, ", status=");
        b3.v(this.p, this.o, ", totalEpisodes=", ", animeType=", sbT);
        tb2.A(sbT, this.q, ", network=", this.r, ", dvdDate=");
        b3.x(sbT, this.s, ", genres=", this.t, ", trailer=");
        return tb2.q(sbT, this.u, ")");
    }
}
