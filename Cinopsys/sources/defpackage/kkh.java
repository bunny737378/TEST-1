package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class kkh {
    public static final jkh Companion = new jkh();
    public static final zj7[] s = {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, e77.H(ip7.t, new sjh(6)), null};
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final Integer l;
    public final Integer m;
    public final Double n;
    public final Integer o;
    public final Double p;
    public final List q;
    public final String r;

    public /* synthetic */ kkh(int i, int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Integer num, Integer num2, Double d, Integer num3, Double d2, List list, String str11) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, ikh.a.e());
            throw null;
        }
        this.a = i2;
        this.b = str;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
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
            this.h = str7;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str8;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = str9;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = str10;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = num;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = num2;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = d;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = num3;
        }
        if ((32768 & i) == 0) {
            this.p = null;
        } else {
            this.p = d2;
        }
        if ((65536 & i) == 0) {
            this.q = null;
        } else {
            this.q = list;
        }
        if ((i & 131072) == 0) {
            this.r = null;
        } else {
            this.r = str11;
        }
    }

    public final String a() {
        return this.g;
    }

    public final Integer b() {
        return this.l;
    }

    public final String c() {
        return this.i;
    }

    public final String d() {
        return this.j;
    }

    public final int e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kkh)) {
            return false;
        }
        kkh kkhVar = (kkh) obj;
        return this.a == kkhVar.a && e77.i(this.b, kkhVar.b) && e77.i(this.c, kkhVar.c) && e77.i(this.d, kkhVar.d) && e77.i(this.e, kkhVar.e) && e77.i(this.f, kkhVar.f) && e77.i(this.g, kkhVar.g) && e77.i(this.h, kkhVar.h) && e77.i(this.i, kkhVar.i) && e77.i(this.j, kkhVar.j) && e77.i(this.k, kkhVar.k) && e77.i(this.l, kkhVar.l) && e77.i(this.m, kkhVar.m) && e77.i(this.n, kkhVar.n) && e77.i(this.o, kkhVar.o) && e77.i(this.p, kkhVar.p) && e77.i(this.q, kkhVar.q) && e77.i(this.r, kkhVar.r);
    }

    public final String f() {
        return this.b;
    }

    public final String g() {
        return this.d;
    }

    public final String h() {
        return this.h;
    }

    public final int hashCode() {
        int iE = bjb.e(Integer.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.g;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.h;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.i;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.j;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.k;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Integer num = this.l;
        int iHashCode10 = (iHashCode9 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.m;
        int iHashCode11 = (iHashCode10 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Double d = this.n;
        int iHashCode12 = (iHashCode11 + (d == null ? 0 : d.hashCode())) * 31;
        Integer num3 = this.o;
        int iHashCode13 = (iHashCode12 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Double d2 = this.p;
        int iHashCode14 = (iHashCode13 + (d2 == null ? 0 : d2.hashCode())) * 31;
        List list = this.q;
        int iHashCode15 = (iHashCode14 + (list == null ? 0 : list.hashCode())) * 31;
        String str10 = this.r;
        return iHashCode15 + (str10 != null ? str10.hashCode() : 0);
    }

    public final String i() {
        return this.c;
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("TmdbPersonCastCredit(id=", this.a, ", mediaType=", this.b, ", title=");
        tb2.A(sbS, this.c, ", name=", this.d, ", originalTitle=");
        tb2.A(sbS, this.e, ", originalName=", this.f, ", character=");
        tb2.A(sbS, this.g, ", releaseDate=", this.h, ", firstAirDate=");
        tb2.A(sbS, this.i, ", firstCreditAirDate=", this.j, ", posterPath=");
        b3.v(this.l, this.k, ", episodeCount=", ", order=", sbS);
        fk2.x(sbS, this.m, ", voteAverage=", this.n, ", voteCount=");
        fk2.x(sbS, this.o, ", popularity=", this.p, ", originCountry=");
        sbS.append(this.q);
        sbS.append(", overview=");
        sbS.append(this.r);
        sbS.append(")");
        return sbS.toString();
    }
}
