package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class tkh {
    public static final skh Companion = new skh();
    public static final zj7[] o = {null, null, null, null, null, null, null, null, null, null, null, e77.H(ip7.t, new sjh(10)), null, null};
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final Integer h;
    public final String i;
    public final String j;
    public final String k;
    public final List l;
    public final wkh m;
    public final nkh n;

    public /* synthetic */ tkh(int i, int i2, String str, String str2, String str3, String str4, String str5, String str6, Integer num, String str7, String str8, String str9, List list, wkh wkhVar, nkh nkhVar) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, rkh.a.e());
            throw null;
        }
        this.a = i2;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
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
            this.h = num;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str7;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = str8;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = str9;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = list;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = wkhVar;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = nkhVar;
        }
    }

    public final String a() {
        return this.c;
    }

    public final String b() {
        return this.d;
    }

    public final nkh c() {
        return this.n;
    }

    public final String d() {
        return this.i;
    }

    public final String e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tkh)) {
            return false;
        }
        tkh tkhVar = (tkh) obj;
        return this.a == tkhVar.a && e77.i(this.b, tkhVar.b) && e77.i(this.c, tkhVar.c) && e77.i(this.d, tkhVar.d) && e77.i(this.e, tkhVar.e) && e77.i(this.f, tkhVar.f) && e77.i(this.g, tkhVar.g) && e77.i(this.h, tkhVar.h) && e77.i(this.i, tkhVar.i) && e77.i(this.j, tkhVar.j) && e77.i(this.k, tkhVar.k) && e77.i(this.l, tkhVar.l) && e77.i(this.m, tkhVar.m) && e77.i(this.n, tkhVar.n);
    }

    public final String f() {
        return this.f;
    }

    public final String g() {
        String str = this.j;
        if (str != null) {
            return "https://image.tmdb.org/t/p/w500".concat(str);
        }
        return null;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.g;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.h;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        String str7 = this.i;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.j;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.k;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        List list = this.l;
        int iHashCode12 = (iHashCode11 + (list == null ? 0 : list.hashCode())) * 31;
        wkh wkhVar = this.m;
        int iHashCode13 = (iHashCode12 + (wkhVar == null ? 0 : wkhVar.hashCode())) * 31;
        nkh nkhVar = this.n;
        return iHashCode13 + (nkhVar != null ? nkhVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("TmdbPersonDetails(id=", this.a, ", name=", this.b, ", biography=");
        tb2.A(sbS, this.c, ", birthday=", this.d, ", deathday=");
        tb2.A(sbS, this.e, ", placeOfBirth=", this.f, ", homepage=");
        b3.v(this.h, this.g, ", gender=", ", knownForDepartment=", sbS);
        tb2.A(sbS, this.i, ", profilePath=", this.j, ", imdbId=");
        b3.x(sbS, this.k, ", alsoKnownAs=", this.l, ", externalIds=");
        sbS.append(this.m);
        sbS.append(", combinedCredits=");
        sbS.append(this.n);
        sbS.append(")");
        return sbS.toString();
    }
}
