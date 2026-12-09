package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nrc extends src {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final Double k;
    public final Integer l;
    public final Double m;
    public final Double n;
    public final String o;
    public final String p;
    public final bsc q;

    public nrc(int i, String str, String str2, int i2, int i3, String str3, String str4, String str5, String str6, String str7, Double d, Integer num, Double d2, Double d3) {
        bjb.z(str, str2, str4);
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
        this.f = str3;
        this.g = str4;
        this.h = str5;
        this.i = str6;
        this.j = str7;
        this.k = d;
        this.l = num;
        this.m = d2;
        this.n = d3;
        this.o = str4;
        this.p = lt4.x(i2, i3).concat(str3 != null ? " - ".concat(str3) : "");
        this.q = bsc.v;
    }

    public static nrc k(nrc nrcVar, Double d) {
        int i = nrcVar.a;
        String str = nrcVar.b;
        String str2 = nrcVar.c;
        int i2 = nrcVar.d;
        int i3 = nrcVar.e;
        String str3 = nrcVar.f;
        String str4 = nrcVar.g;
        String str5 = nrcVar.h;
        String str6 = nrcVar.i;
        String str7 = nrcVar.j;
        Double d2 = nrcVar.k;
        Integer num = nrcVar.l;
        Double d3 = nrcVar.n;
        str.getClass();
        str2.getClass();
        str4.getClass();
        return new nrc(i, str, str2, i2, i3, str3, str4, str5, str6, str7, d2, num, d, d3);
    }

    @Override // defpackage.src
    public final String a() {
        return this.i;
    }

    @Override // defpackage.src
    public final Double b() {
        return this.m;
    }

    @Override // defpackage.src
    public final String c() {
        return this.b;
    }

    @Override // defpackage.src
    public final int d() {
        return this.a;
    }

    @Override // defpackage.src
    public final Double e() {
        return this.n;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nrc)) {
            return false;
        }
        nrc nrcVar = (nrc) obj;
        return this.a == nrcVar.a && e77.i(this.b, nrcVar.b) && e77.i(this.c, nrcVar.c) && this.d == nrcVar.d && this.e == nrcVar.e && e77.i(this.f, nrcVar.f) && e77.i(this.g, nrcVar.g) && e77.i(this.h, nrcVar.h) && e77.i(this.i, nrcVar.i) && e77.i(this.j, nrcVar.j) && e77.i(this.k, nrcVar.k) && e77.i(this.l, nrcVar.l) && e77.i(this.m, nrcVar.m) && e77.i(this.n, nrcVar.n);
    }

    @Override // defpackage.src
    public final String f() {
        return this.p;
    }

    @Override // defpackage.src
    public final String g() {
        return this.o;
    }

    @Override // defpackage.src
    public final Double h() {
        return this.k;
    }

    public final int hashCode() {
        int iB = bjb.b(this.e, bjb.b(this.d, bjb.e(bjb.e(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31), 31);
        String str = this.f;
        int iE = bjb.e((iB + (str == null ? 0 : str.hashCode())) * 31, 31, this.g);
        String str2 = this.h;
        int iHashCode = (iE + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.i;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.j;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Double d = this.k;
        int iHashCode4 = (iHashCode3 + (d == null ? 0 : d.hashCode())) * 31;
        Integer num = this.l;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Double d2 = this.m;
        int iHashCode6 = (iHashCode5 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.n;
        return iHashCode6 + (d3 != null ? d3.hashCode() : 0);
    }

    @Override // defpackage.src
    public final bsc i() {
        return this.q;
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("Episode(rating=", this.a, ", ratedAt=", this.b, ", showBackendId=");
        cg5.w(this.d, this.c, ", seasonNumber=", ", episodeNumber=", sbS);
        fk2.u(this.e, ", episodeTitle=", this.f, ", showTitle=", sbS);
        tb2.A(sbS, this.g, ", posterUrl=", this.h, ", backdropUrl=");
        tb2.A(sbS, this.i, ", stillUrl=", this.j, ", traktRating=");
        sbS.append(this.k);
        sbS.append(", showTmdbId=");
        sbS.append(this.l);
        sbS.append(", currentUserRating=");
        sbS.append(this.m);
        sbS.append(", ratingPrecise=");
        sbS.append(this.n);
        sbS.append(")");
        return sbS.toString();
    }

    public /* synthetic */ nrc(int i, String str, String str2, int i2, int i3, String str3, String str4, String str5, String str6, String str7, Double d, Integer num, Double d2, int i4) {
        this(i, str, str2, i2, i3, str3, str4, str5, str6, str7, d, num, (Double) null, (i4 & 8192) != 0 ? null : d2);
    }
}
