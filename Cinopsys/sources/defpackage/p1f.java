package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class p1f {
    public final String A;
    public final String B;
    public final String a;
    public final Integer b;
    public final String c;
    public final Integer d;
    public final String e;
    public final Double f;
    public final Integer g;
    public final Integer h;
    public final String i;
    public final int j;
    public final String k;
    public final boolean l;
    public final String m;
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
    public final int x;
    public final int y;
    public final Integer z;

    public p1f(String str, Integer num, String str2, Integer num2, String str3, Double d, Integer num3, Integer num4, String str4, int i, String str5, boolean z, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, Integer num5, String str14, String str15, int i2, int i3, Integer num6, String str16, String str17) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = num;
        this.c = str2;
        this.d = num2;
        this.e = str3;
        this.f = d;
        this.g = num3;
        this.h = num4;
        this.i = str4;
        this.j = i;
        this.k = str5;
        this.l = z;
        this.m = str6;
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
        this.x = i2;
        this.y = i3;
        this.z = num6;
        this.A = str16;
        this.B = str17;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p1f)) {
            return false;
        }
        p1f p1fVar = (p1f) obj;
        return e77.i(this.a, p1fVar.a) && e77.i(this.b, p1fVar.b) && e77.i(this.c, p1fVar.c) && e77.i(this.d, p1fVar.d) && e77.i(this.e, p1fVar.e) && e77.i(this.f, p1fVar.f) && e77.i(this.g, p1fVar.g) && e77.i(this.h, p1fVar.h) && e77.i(this.i, p1fVar.i) && this.j == p1fVar.j && e77.i(this.k, p1fVar.k) && this.l == p1fVar.l && e77.i(this.m, p1fVar.m) && e77.i(this.n, p1fVar.n) && e77.i(this.o, p1fVar.o) && e77.i(this.p, p1fVar.p) && e77.i(this.q, p1fVar.q) && e77.i(this.r, p1fVar.r) && e77.i(this.s, p1fVar.s) && e77.i(this.t, p1fVar.t) && e77.i(this.u, p1fVar.u) && e77.i(this.v, p1fVar.v) && e77.i(this.w, p1fVar.w) && this.x == p1fVar.x && this.y == p1fVar.y && e77.i(this.z, p1fVar.z) && e77.i(this.A, p1fVar.A) && e77.i(this.B, p1fVar.B);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iE = bjb.e((iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31, this.c);
        Integer num2 = this.d;
        int iHashCode2 = (iE + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.e;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Double d = this.f;
        int iHashCode4 = (iHashCode3 + (d == null ? 0 : d.hashCode())) * 31;
        Integer num3 = this.g;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.h;
        int iHashCode6 = (iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str2 = this.i;
        int iB = bjb.b(this.j, (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.k;
        int iD = tb2.d((iB + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.l);
        String str4 = this.m;
        int iHashCode7 = (iD + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.n;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.o;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.p;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.q;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.r;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.s;
        int iHashCode13 = (iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.t;
        int iHashCode14 = (iHashCode13 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Integer num5 = this.u;
        int iHashCode15 = (iHashCode14 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str12 = this.v;
        int iHashCode16 = (iHashCode15 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.w;
        int iB2 = bjb.b(this.y, bjb.b(this.x, (iHashCode16 + (str13 == null ? 0 : str13.hashCode())) * 31, 31), 31);
        Integer num6 = this.z;
        int iHashCode17 = (iB2 + (num6 == null ? 0 : num6.hashCode())) * 31;
        String str14 = this.A;
        int iHashCode18 = (iHashCode17 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.B;
        return iHashCode18 + (str15 != null ? str15.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("ShowWatchingRow(backendId=", this.a, ", tmdbId=", this.b, ", title=");
        b3.v(this.d, this.c, ", year=", ", imdbId=", sbO);
        fk2.z(sbO, this.e, ", rating=", this.f, ", userRating=");
        fk2.y(sbO, this.g, ", runtime=", this.h, ", lastWatchedAt=");
        cg5.w(this.j, this.i, ", plays=", ", firstAired=", sbO);
        bvc.x(this.k, ", isAnime=", ", animeType=", sbO, this.l);
        tb2.A(sbO, this.m, ", cachedTitle=", this.n, ", posterUrl=");
        tb2.A(sbO, this.o, ", fanartUrl=", this.p, ", posterColors=");
        tb2.A(sbO, this.q, ", overview=", this.r, ", certification=");
        tb2.A(sbO, this.s, ", genres=", this.t, ", cachedRuntime=");
        fk2.v(this.u, ", network=", this.v, ", cachedFirstAired=", sbO);
        cg5.w(this.x, this.w, ", calculatedCompleted=", ", calculatedAired=", sbO);
        sbO.append(this.y);
        sbO.append(", calculatedUnaired=");
        sbO.append(this.z);
        sbO.append(", englishTitle=");
        return cg5.r(sbO, this.A, ", status=", this.B, ")");
    }
}
