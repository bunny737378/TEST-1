package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kk4 {
    public final String a;
    public final Integer b;
    public final String c;
    public final Integer d;
    public final String e;
    public final Integer f;
    public final Integer g;
    public final Double h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;
    public final String p;
    public final Integer q;
    public final String r;
    public final String s;
    public final Double t;

    public kk4(String str, Integer num, String str2, Integer num2, String str3, Integer num3, Integer num4, Double d, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, Integer num5, String str12, String str13, Double d2) {
        str.getClass();
        str13.getClass();
        this.a = str;
        this.b = num;
        this.c = str2;
        this.d = num2;
        this.e = str3;
        this.f = num3;
        this.g = num4;
        this.h = d;
        this.i = str4;
        this.j = str5;
        this.k = str6;
        this.l = str7;
        this.m = str8;
        this.n = str9;
        this.o = str10;
        this.p = str11;
        this.q = num5;
        this.r = str12;
        this.s = str13;
        this.t = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kk4)) {
            return false;
        }
        kk4 kk4Var = (kk4) obj;
        return e77.i(this.a, kk4Var.a) && e77.i(this.b, kk4Var.b) && e77.i(this.c, kk4Var.c) && e77.i(this.d, kk4Var.d) && e77.i(this.e, kk4Var.e) && e77.i(this.f, kk4Var.f) && e77.i(this.g, kk4Var.g) && e77.i(this.h, kk4Var.h) && e77.i(this.i, kk4Var.i) && e77.i(this.j, kk4Var.j) && e77.i(this.k, kk4Var.k) && e77.i(this.l, kk4Var.l) && e77.i(this.m, kk4Var.m) && e77.i(this.n, kk4Var.n) && e77.i(this.o, kk4Var.o) && e77.i(this.p, kk4Var.p) && e77.i(this.q, kk4Var.q) && e77.i(this.r, kk4Var.r) && e77.i(this.s, kk4Var.s) && e77.i(this.t, kk4Var.t);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.d;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num3 = this.f;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.g;
        int iHashCode7 = (iHashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Double d = this.h;
        int iHashCode8 = (iHashCode7 + (d == null ? 0 : d.hashCode())) * 31;
        String str3 = this.i;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.j;
        int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.k;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.l;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.m;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.n;
        int iHashCode14 = (iHashCode13 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.o;
        int iHashCode15 = (iHashCode14 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.p;
        int iHashCode16 = (iHashCode15 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Integer num5 = this.q;
        int iHashCode17 = (iHashCode16 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str11 = this.r;
        int iE = bjb.e((iHashCode17 + (str11 == null ? 0 : str11.hashCode())) * 31, 31, this.s);
        Double d2 = this.t;
        return iE + (d2 != null ? d2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("DroppedMovieRow(backendId=", this.a, ", tmdbId=", this.b, ", title=");
        b3.v(this.d, this.c, ", year=", ", imdbId=", sbO);
        b3.v(this.f, this.e, ", userRating=", ", runtime=", sbO);
        fk2.x(sbO, this.g, ", rating=", this.h, ", releaseDate=");
        tb2.A(sbO, this.i, ", cachedTitle=", this.j, ", posterUrl=");
        tb2.A(sbO, this.k, ", fanartUrl=", this.l, ", posterColors=");
        tb2.A(sbO, this.m, ", overview=", this.n, ", certification=");
        tb2.A(sbO, this.o, ", genres=", this.p, ", cachedRuntime=");
        fk2.v(this.q, ", cachedReleaseDate=", this.r, ", hiddenAt=", sbO);
        sbO.append(this.s);
        sbO.append(", hiddenRating=");
        sbO.append(this.t);
        sbO.append(")");
        return sbO.toString();
    }
}
