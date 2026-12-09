package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class lmf {
    public static final kmf Companion = new kmf();
    public static final zj7[] t = {null, null, null, null, null, null, null, null, null, null, null, null, null, e77.H(ip7.t, new b4f(26)), null, null, null, null, null};
    public final String a;
    public final String b;
    public final String c;
    public final Integer d;
    public final String e;
    public final String f;
    public final String g;
    public final iqf h;
    public final xaf i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final List n;
    public final String o;
    public final Integer p;
    public final String q;
    public final String r;
    public final String s;

    public /* synthetic */ lmf(int i, String str, String str2, String str3, Integer num, String str4, String str5, String str6, iqf iqfVar, xaf xafVar, String str7, String str8, String str9, String str10, List list, String str11, Integer num2, String str12, String str13, String str14) {
        if (257 != (i & 257)) {
            n7b.c0(i, 257, jmf.a.e());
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
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = num;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str4;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str5;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str6;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = iqfVar;
        }
        this.i = xafVar;
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = str7;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = str8;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = str9;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = str10;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = list;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = str11;
        }
        if ((32768 & i) == 0) {
            this.p = null;
        } else {
            this.p = num2;
        }
        if ((65536 & i) == 0) {
            this.q = null;
        } else {
            this.q = str12;
        }
        if ((131072 & i) == 0) {
            this.r = null;
        } else {
            this.r = str13;
        }
        if ((i & 262144) == 0) {
            this.s = null;
        } else {
            this.s = str14;
        }
    }

    public final String a() {
        return this.k;
    }

    public final String b() {
        return this.l;
    }

    public final String c() {
        return this.f;
    }

    public final List d() {
        return this.n;
    }

    public final xaf e() {
        return this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lmf)) {
            return false;
        }
        lmf lmfVar = (lmf) obj;
        return e77.i(this.a, lmfVar.a) && e77.i(this.b, lmfVar.b) && e77.i(this.c, lmfVar.c) && e77.i(this.d, lmfVar.d) && e77.i(this.e, lmfVar.e) && e77.i(this.f, lmfVar.f) && e77.i(this.g, lmfVar.g) && e77.i(this.h, lmfVar.h) && e77.i(this.i, lmfVar.i) && e77.i(this.j, lmfVar.j) && e77.i(this.k, lmfVar.k) && e77.i(this.l, lmfVar.l) && e77.i(this.m, lmfVar.m) && e77.i(this.n, lmfVar.n) && e77.i(this.o, lmfVar.o) && e77.i(this.p, lmfVar.p) && e77.i(this.q, lmfVar.q) && e77.i(this.r, lmfVar.r) && e77.i(this.s, lmfVar.s);
    }

    public final String f() {
        return this.o;
    }

    public final String g() {
        return this.g;
    }

    public final String h() {
        return this.e;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.d;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.g;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        iqf iqfVar = this.h;
        int iHashCode8 = (this.i.hashCode() + ((iHashCode7 + (iqfVar == null ? 0 : iqfVar.hashCode())) * 31)) * 31;
        String str6 = this.j;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.k;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.l;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.m;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        List list = this.n;
        int iHashCode13 = (iHashCode12 + (list == null ? 0 : list.hashCode())) * 31;
        String str10 = this.o;
        int iHashCode14 = (iHashCode13 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Integer num2 = this.p;
        int iHashCode15 = (iHashCode14 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str11 = this.q;
        int iHashCode16 = (iHashCode15 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.r;
        int iHashCode17 = (iHashCode16 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.s;
        return iHashCode17 + (str13 != null ? str13.hashCode() : 0);
    }

    public final iqf i() {
        return this.h;
    }

    public final String j() {
        return this.m;
    }

    public final String k() {
        return this.q;
    }

    public final String l() {
        return this.s;
    }

    public final String m() {
        return this.a;
    }

    public final String n() {
        return this.b;
    }

    public final Integer o() {
        return this.p;
    }

    public final String p() {
        return this.j;
    }

    public final Integer q() {
        return this.d;
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("SimklSearchItem(title=", this.a, ", titleEn=", this.b, ", titleRomaji=");
        b3.v(this.d, this.c, ", year=", ", poster=", sbT);
        tb2.A(sbT, this.e, ", fanart=", this.f, ", overview=");
        sbT.append(this.g);
        sbT.append(", ratings=");
        sbT.append(this.h);
        sbT.append(", ids=");
        sbT.append(this.i);
        sbT.append(", type=");
        sbT.append(this.j);
        sbT.append(", animeType=");
        tb2.A(sbT, this.k, ", endpointType=", this.l, ", releaseDate=");
        b3.x(sbT, this.m, ", genres=", this.n, ", network=");
        b3.v(this.p, this.o, ", totalEpisodes=", ", runtime=", sbT);
        tb2.A(sbT, this.q, ", country=", this.r, ", status=");
        return tb2.q(sbT, this.s, ")");
    }
}
