package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class s0a {
    public final String a;
    public final Integer b;
    public final String c;
    public final Integer d;
    public final String e;
    public final d3j f;
    public final Integer g;
    public final String h;
    public final String i;
    public final Integer j;
    public final Double k;
    public final String l;
    public final int m;
    public final String n;
    public final String o;
    public final String p;
    public final String q;
    public final String r;
    public final String s;
    public final String t;
    public final Integer u;
    public final String v;
    public final String w;

    public s0a(String str, Integer num, String str2, Integer num2, String str3, d3j d3jVar, Integer num3, String str4, String str5, Integer num4, Double d, String str6, int i, String str7, String str8, String str9, String str10, String str11, String str12, String str13, Integer num5, String str14, String str15) {
        str.getClass();
        str2.getClass();
        d3jVar.getClass();
        this.a = str;
        this.b = num;
        this.c = str2;
        this.d = num2;
        this.e = str3;
        this.f = d3jVar;
        this.g = num3;
        this.h = str4;
        this.i = str5;
        this.j = num4;
        this.k = d;
        this.l = str6;
        this.m = i;
        this.n = str7;
        this.o = str8;
        this.p = str9;
        this.q = str10;
        this.r = str11;
        this.s = str12;
        this.t = str13;
        this.u = num5;
        this.v = str14;
        this.w = str15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s0a)) {
            return false;
        }
        s0a s0aVar = (s0a) obj;
        return e77.i(this.a, s0aVar.a) && e77.i(this.b, s0aVar.b) && e77.i(this.c, s0aVar.c) && e77.i(this.d, s0aVar.d) && e77.i(this.e, s0aVar.e) && this.f == s0aVar.f && e77.i(this.g, s0aVar.g) && e77.i(this.h, s0aVar.h) && e77.i(this.i, s0aVar.i) && e77.i(this.j, s0aVar.j) && e77.i(this.k, s0aVar.k) && e77.i(this.l, s0aVar.l) && this.m == s0aVar.m && e77.i(this.n, s0aVar.n) && e77.i(this.o, s0aVar.o) && e77.i(this.p, s0aVar.p) && e77.i(this.q, s0aVar.q) && e77.i(this.r, s0aVar.r) && e77.i(this.s, s0aVar.s) && e77.i(this.t, s0aVar.t) && e77.i(this.u, s0aVar.u) && e77.i(this.v, s0aVar.v) && e77.i(this.w, s0aVar.w);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iE = bjb.e((iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31, this.c);
        Integer num2 = this.d;
        int iHashCode2 = (iE + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.e;
        int iHashCode3 = (this.f.hashCode() + ((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        Integer num3 = this.g;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str2 = this.h;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.i;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num4 = this.j;
        int iHashCode7 = (iHashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Double d = this.k;
        int iHashCode8 = (iHashCode7 + (d == null ? 0 : d.hashCode())) * 31;
        String str4 = this.l;
        int iB = bjb.b(this.m, (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31, 31);
        String str5 = this.n;
        int iHashCode9 = (iB + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.o;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.p;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.q;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.r;
        int iHashCode13 = (iHashCode12 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.s;
        int iHashCode14 = (iHashCode13 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.t;
        int iHashCode15 = (iHashCode14 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Integer num5 = this.u;
        int iHashCode16 = (iHashCode15 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str12 = this.v;
        int iHashCode17 = (iHashCode16 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.w;
        return iHashCode17 + (str13 != null ? str13.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("MovieProgressRow(backendId=", this.a, ", tmdbId=", this.b, ", title=");
        b3.v(this.d, this.c, ", year=", ", imdbId=", sbO);
        sbO.append(this.e);
        sbO.append(", watchState=");
        sbO.append(this.f);
        sbO.append(", userRating=");
        fk2.v(this.g, ", watchedAt=", this.h, ", watchlistedAt=", sbO);
        b3.v(this.j, this.i, ", runtime=", ", rating=", sbO);
        sbO.append(this.k);
        sbO.append(", releaseDate=");
        sbO.append(this.l);
        sbO.append(", plays=");
        fk2.u(this.m, ", cachedTitle=", this.n, ", posterUrl=", sbO);
        tb2.A(sbO, this.o, ", fanartUrl=", this.p, ", posterColors=");
        tb2.A(sbO, this.q, ", overview=", this.r, ", certification=");
        tb2.A(sbO, this.s, ", genres=", this.t, ", cachedRuntime=");
        fk2.v(this.u, ", cachedReleaseDate=", this.v, ", regionalReleaseDate=", sbO);
        return tb2.q(sbO, this.w, ")");
    }
}
