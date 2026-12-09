package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qrc extends src {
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
    public final boolean l;
    public final String m;
    public final bsc n;

    public qrc(int i, String str, String str2, String str3, Integer num, String str4, String str5, Double d, Integer num2, Double d2, Double d3, boolean z) {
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
        this.l = z;
        this.m = num != null ? String.valueOf(num.intValue()) : null;
        this.n = bsc.t;
    }

    public static qrc k(qrc qrcVar, Double d) {
        int i = qrcVar.a;
        String str = qrcVar.b;
        String str2 = qrcVar.c;
        String str3 = qrcVar.d;
        Integer num = qrcVar.e;
        String str4 = qrcVar.f;
        String str5 = qrcVar.g;
        Double d2 = qrcVar.h;
        Integer num2 = qrcVar.i;
        Double d3 = qrcVar.k;
        boolean z = qrcVar.l;
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new qrc(i, str, str2, str3, num, str4, str5, d2, num2, d, d3, z);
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
        if (!(obj instanceof qrc)) {
            return false;
        }
        qrc qrcVar = (qrc) obj;
        return this.a == qrcVar.a && e77.i(this.b, qrcVar.b) && e77.i(this.c, qrcVar.c) && e77.i(this.d, qrcVar.d) && e77.i(this.e, qrcVar.e) && e77.i(this.f, qrcVar.f) && e77.i(this.g, qrcVar.g) && e77.i(this.h, qrcVar.h) && e77.i(this.i, qrcVar.i) && e77.i(this.j, qrcVar.j) && e77.i(this.k, qrcVar.k) && this.l == qrcVar.l;
    }

    @Override // defpackage.src
    public final String f() {
        return this.m;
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
        return Boolean.hashCode(this.l) + ((iHashCode6 + (d3 != null ? d3.hashCode() : 0)) * 31);
    }

    @Override // defpackage.src
    public final bsc i() {
        return this.n;
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("Show(rating=", this.a, ", ratedAt=", this.b, ", backendId=");
        tb2.A(sbS, this.c, ", title=", this.d, ", year=");
        fk2.v(this.e, ", posterUrl=", this.f, ", backdropUrl=", sbS);
        fk2.z(sbS, this.g, ", traktRating=", this.h, ", tmdbId=");
        fk2.x(sbS, this.i, ", currentUserRating=", this.j, ", ratingPrecise=");
        sbS.append(this.k);
        sbS.append(", isAnimeFilm=");
        sbS.append(this.l);
        sbS.append(")");
        return sbS.toString();
    }

    public /* synthetic */ qrc(int i, String str, String str2, String str3, Integer num, String str4, String str5, Double d, Integer num2, Double d2, boolean z, int i2) {
        this(i, str, str2, str3, num, str4, str5, d, num2, (Double) null, (i2 & 1024) != 0 ? null : d2, (i2 & 2048) != 0 ? false : z);
    }
}
