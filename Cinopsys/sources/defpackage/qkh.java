package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class qkh {
    public static final pkh Companion = new pkh();
    public static final zj7[] s = {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, e77.H(ip7.t, new sjh(9)), null};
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
    public final String l;
    public final Integer m;
    public final Double n;
    public final Integer o;
    public final Double p;
    public final List q;
    public final String r;

    public /* synthetic */ qkh(int i, int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, Integer num, Double d, Integer num2, Double d2, List list, String str12) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, okh.a.e());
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
            this.l = str11;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = num;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = d;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = num2;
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
            this.r = str12;
        }
    }

    public final Integer a() {
        return this.m;
    }

    public final String b() {
        return this.j;
    }

    public final String c() {
        return this.k;
    }

    public final int d() {
        return this.a;
    }

    public final String e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qkh)) {
            return false;
        }
        qkh qkhVar = (qkh) obj;
        return this.a == qkhVar.a && e77.i(this.b, qkhVar.b) && e77.i(this.c, qkhVar.c) && e77.i(this.d, qkhVar.d) && e77.i(this.e, qkhVar.e) && e77.i(this.f, qkhVar.f) && e77.i(this.g, qkhVar.g) && e77.i(this.h, qkhVar.h) && e77.i(this.i, qkhVar.i) && e77.i(this.j, qkhVar.j) && e77.i(this.k, qkhVar.k) && e77.i(this.l, qkhVar.l) && e77.i(this.m, qkhVar.m) && e77.i(this.n, qkhVar.n) && e77.i(this.o, qkhVar.o) && e77.i(this.p, qkhVar.p) && e77.i(this.q, qkhVar.q) && e77.i(this.r, qkhVar.r);
    }

    public final String f() {
        return this.d;
    }

    public final String g() {
        return this.i;
    }

    public final String h() {
        return this.c;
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
        String str10 = this.l;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Integer num = this.m;
        int iHashCode11 = (iHashCode10 + (num == null ? 0 : num.hashCode())) * 31;
        Double d = this.n;
        int iHashCode12 = (iHashCode11 + (d == null ? 0 : d.hashCode())) * 31;
        Integer num2 = this.o;
        int iHashCode13 = (iHashCode12 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Double d2 = this.p;
        int iHashCode14 = (iHashCode13 + (d2 == null ? 0 : d2.hashCode())) * 31;
        List list = this.q;
        int iHashCode15 = (iHashCode14 + (list == null ? 0 : list.hashCode())) * 31;
        String str11 = this.r;
        return iHashCode15 + (str11 != null ? str11.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("TmdbPersonCrewCredit(id=", this.a, ", mediaType=", this.b, ", title=");
        tb2.A(sbS, this.c, ", name=", this.d, ", originalTitle=");
        tb2.A(sbS, this.e, ", originalName=", this.f, ", job=");
        tb2.A(sbS, this.g, ", department=", this.h, ", releaseDate=");
        tb2.A(sbS, this.i, ", firstAirDate=", this.j, ", firstCreditAirDate=");
        tb2.A(sbS, this.k, ", posterPath=", this.l, ", episodeCount=");
        fk2.x(sbS, this.m, ", voteAverage=", this.n, ", voteCount=");
        fk2.x(sbS, this.o, ", popularity=", this.p, ", originCountry=");
        sbS.append(this.q);
        sbS.append(", overview=");
        sbS.append(this.r);
        sbS.append(")");
        return sbS.toString();
    }
}
