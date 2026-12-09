package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class prc extends src {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final Double h;
    public final Integer i;
    public final Double j;
    public final Double k;
    public final String l;
    public final String m;
    public final bsc n;

    public prc(int i, String str, String str2, int i2, String str3, String str4, String str5, Double d, Integer num, Double d2, Double d3) {
        bjb.z(str, str2, str3);
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = d;
        this.i = num;
        this.j = d2;
        this.k = d3;
        this.l = str3;
        this.m = bjb.C(i2, "Season ");
        this.n = bsc.u;
    }

    public static prc k(prc prcVar, Double d) {
        int i = prcVar.a;
        String str = prcVar.b;
        String str2 = prcVar.c;
        int i2 = prcVar.d;
        String str3 = prcVar.e;
        String str4 = prcVar.f;
        String str5 = prcVar.g;
        Double d2 = prcVar.h;
        Integer num = prcVar.i;
        Double d3 = prcVar.k;
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new prc(i, str, str2, i2, str3, str4, str5, d2, num, d, d3);
    }

    @Override // defpackage.src
    public final String a() {
        return this.g;
    }

    @Override // defpackage.src
    public final Double b() {
        return this.j;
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
        return this.k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof prc)) {
            return false;
        }
        prc prcVar = (prc) obj;
        return this.a == prcVar.a && e77.i(this.b, prcVar.b) && e77.i(this.c, prcVar.c) && this.d == prcVar.d && e77.i(this.e, prcVar.e) && e77.i(this.f, prcVar.f) && e77.i(this.g, prcVar.g) && e77.i(this.h, prcVar.h) && e77.i(this.i, prcVar.i) && e77.i(this.j, prcVar.j) && e77.i(this.k, prcVar.k);
    }

    @Override // defpackage.src
    public final String f() {
        return this.m;
    }

    @Override // defpackage.src
    public final String g() {
        return this.l;
    }

    @Override // defpackage.src
    public final Double h() {
        return this.h;
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.b(this.d, bjb.e(bjb.e(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31), 31, this.e);
        String str = this.f;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.g;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d = this.h;
        int iHashCode3 = (iHashCode2 + (d == null ? 0 : d.hashCode())) * 31;
        Integer num = this.i;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Double d2 = this.j;
        int iHashCode5 = (iHashCode4 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.k;
        return iHashCode5 + (d3 != null ? d3.hashCode() : 0);
    }

    @Override // defpackage.src
    public final bsc i() {
        return this.n;
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("Season(rating=", this.a, ", ratedAt=", this.b, ", showBackendId=");
        cg5.w(this.d, this.c, ", seasonNumber=", ", showTitle=", sbS);
        tb2.A(sbS, this.e, ", posterUrl=", this.f, ", backdropUrl=");
        fk2.z(sbS, this.g, ", traktRating=", this.h, ", showTmdbId=");
        fk2.x(sbS, this.i, ", currentUserRating=", this.j, ", ratingPrecise=");
        sbS.append(this.k);
        sbS.append(")");
        return sbS.toString();
    }

    public /* synthetic */ prc(int i, String str, String str2, int i2, String str3, String str4, String str5, Double d, Integer num, Double d2, int i3) {
        this(i, str, str2, i2, str3, str4, str5, d, num, (Double) null, (i3 & 1024) != 0 ? null : d2);
    }
}
