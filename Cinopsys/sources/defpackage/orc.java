package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class orc extends src {
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final Integer e;
    public final String f;
    public final String g;
    public final Double h;
    public final Integer i;
    public final Double j;
    public final Double k;
    public final String l;
    public final bsc m;

    public orc(int i, String str, String str2, String str3, Integer num, String str4, String str5, Double d, Integer num2, Double d2, Double d3) {
        bjb.z(str, str2, str3);
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = num;
        this.f = str4;
        this.g = str5;
        this.h = d;
        this.i = num2;
        this.j = d2;
        this.k = d3;
        this.l = num != null ? String.valueOf(num.intValue()) : null;
        this.m = bsc.q;
    }

    public static orc k(orc orcVar, Double d) {
        int i = orcVar.a;
        String str = orcVar.b;
        String str2 = orcVar.c;
        String str3 = orcVar.d;
        Integer num = orcVar.e;
        String str4 = orcVar.f;
        String str5 = orcVar.g;
        Double d2 = orcVar.h;
        Integer num2 = orcVar.i;
        Double d3 = orcVar.k;
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new orc(i, str, str2, str3, num, str4, str5, d2, num2, d, d3);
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
        if (!(obj instanceof orc)) {
            return false;
        }
        orc orcVar = (orc) obj;
        return this.a == orcVar.a && e77.i(this.b, orcVar.b) && e77.i(this.c, orcVar.c) && e77.i(this.d, orcVar.d) && e77.i(this.e, orcVar.e) && e77.i(this.f, orcVar.f) && e77.i(this.g, orcVar.g) && e77.i(this.h, orcVar.h) && e77.i(this.i, orcVar.i) && e77.i(this.j, orcVar.j) && e77.i(this.k, orcVar.k);
    }

    @Override // defpackage.src
    public final String f() {
        return this.l;
    }

    @Override // defpackage.src
    public final String g() {
        return this.d;
    }

    @Override // defpackage.src
    public final Double h() {
        return this.h;
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.e(bjb.e(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
        Integer num = this.e;
        int iHashCode = (iE + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.f;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.g;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d = this.h;
        int iHashCode4 = (iHashCode3 + (d == null ? 0 : d.hashCode())) * 31;
        Integer num2 = this.i;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Double d2 = this.j;
        int iHashCode6 = (iHashCode5 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.k;
        return iHashCode6 + (d3 != null ? d3.hashCode() : 0);
    }

    @Override // defpackage.src
    public final bsc i() {
        return this.m;
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("Movie(rating=", this.a, ", ratedAt=", this.b, ", backendId=");
        tb2.A(sbS, this.c, ", title=", this.d, ", year=");
        fk2.v(this.e, ", posterUrl=", this.f, ", backdropUrl=", sbS);
        fk2.z(sbS, this.g, ", traktRating=", this.h, ", tmdbId=");
        fk2.x(sbS, this.i, ", currentUserRating=", this.j, ", ratingPrecise=");
        sbS.append(this.k);
        sbS.append(")");
        return sbS.toString();
    }

    public /* synthetic */ orc(int i, String str, String str2, String str3, Integer num, String str4, String str5, Double d, Integer num2, Double d2, int i2) {
        this(i, str, str2, str3, num, str4, str5, d, num2, (Double) null, (i2 & 1024) != 0 ? null : d2);
    }
}
