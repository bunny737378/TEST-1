package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class n0a {
    public final long a;
    public final String b;
    public final Integer c;
    public final String d;
    public final String e;
    public final String f;
    public final Integer g;
    public final d3j h;
    public final Integer i;
    public final Double j;
    public final String k;
    public final String l;
    public final String m;
    public final long n;
    public final Integer o;
    public final Double p;
    public final String q;
    public final Long r;
    public final int s;
    public final boolean t;
    public final boolean u;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ n0a(String str, Integer num, String str2, String str3, String str4, Integer num2, d3j d3jVar, Integer num3, Double d, String str5, String str6, String str7, long j, Integer num4, Double d2, String str8, Long l, int i, boolean z, boolean z2, int i2) {
        long jA;
        String str9 = (i2 & 8) != 0 ? null : str2;
        String str10 = (i2 & 16) != 0 ? null : str3;
        Integer num5 = (i2 & 64) != 0 ? null : num2;
        d3j d3jVar2 = (i2 & 128) != 0 ? d3j.q : d3jVar;
        Integer num6 = (i2 & 256) != 0 ? null : num3;
        Double d3 = (i2 & 512) != 0 ? null : d;
        String str11 = (i2 & 1024) != 0 ? null : str5;
        String str12 = (i2 & 2048) != 0 ? null : str6;
        String str13 = (i2 & 4096) != 0 ? null : str7;
        if ((i2 & 8192) != 0) {
            gu3 gu3Var = gu3.a;
            jA = gu3.A();
        } else {
            jA = j;
        }
        this(0L, str, num, str9, str10, str4, num5, d3jVar2, num6, d3, str11, str12, str13, jA, (i2 & 16384) != 0 ? null : num4, (32768 & i2) != 0 ? null : d2, (65536 & i2) != 0 ? null : str8, (131072 & i2) != 0 ? null : l, (262144 & i2) != 0 ? 0 : i, (524288 & i2) != 0 ? false : z, (i2 & 1048576) != 0 ? false : z2);
    }

    public static n0a a(n0a n0aVar, Integer num, String str, d3j d3jVar, Integer num2, Double d, String str2, String str3, String str4, long j, Integer num3, Double d2, String str5, int i, boolean z, boolean z2, int i2) {
        long j2 = n0aVar.a;
        String str6 = n0aVar.b;
        Integer num4 = (i2 & 4) != 0 ? n0aVar.c : num;
        String str7 = (i2 & 8) != 0 ? n0aVar.d : str;
        String str8 = n0aVar.e;
        String str9 = str7;
        String str10 = n0aVar.f;
        Integer num5 = n0aVar.g;
        d3j d3jVar2 = (i2 & 128) != 0 ? n0aVar.h : d3jVar;
        Integer num6 = (i2 & 256) != 0 ? n0aVar.i : num2;
        Double d3 = (i2 & 512) != 0 ? n0aVar.j : d;
        String str11 = (i2 & 1024) != 0 ? n0aVar.k : str2;
        String str12 = (i2 & 2048) != 0 ? n0aVar.l : str3;
        String str13 = (i2 & 4096) != 0 ? n0aVar.m : str4;
        Integer num7 = num4;
        long j3 = (i2 & 8192) != 0 ? n0aVar.n : j;
        Integer num8 = (i2 & 16384) != 0 ? n0aVar.o : num3;
        Double d4 = (32768 & i2) != 0 ? n0aVar.p : d2;
        String str14 = (65536 & i2) != 0 ? n0aVar.q : str5;
        Long l = n0aVar.r;
        int i3 = (262144 & i2) != 0 ? n0aVar.s : i;
        boolean z3 = (524288 & i2) != 0 ? n0aVar.t : z;
        boolean z4 = (i2 & 1048576) != 0 ? n0aVar.u : z2;
        n0aVar.getClass();
        str6.getClass();
        str10.getClass();
        d3jVar2.getClass();
        return new n0a(j2, str6, num7, str9, str8, str10, num5, d3jVar2, num6, d3, str11, str12, str13, j3, num8, d4, str14, l, i3, z3, z4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0a)) {
            return false;
        }
        n0a n0aVar = (n0a) obj;
        return this.a == n0aVar.a && e77.i(this.b, n0aVar.b) && e77.i(this.c, n0aVar.c) && e77.i(this.d, n0aVar.d) && e77.i(this.e, n0aVar.e) && e77.i(this.f, n0aVar.f) && e77.i(this.g, n0aVar.g) && this.h == n0aVar.h && e77.i(this.i, n0aVar.i) && e77.i(this.j, n0aVar.j) && e77.i(this.k, n0aVar.k) && e77.i(this.l, n0aVar.l) && e77.i(this.m, n0aVar.m) && this.n == n0aVar.n && e77.i(this.o, n0aVar.o) && e77.i(this.p, n0aVar.p) && e77.i(this.q, n0aVar.q) && e77.i(this.r, n0aVar.r) && this.s == n0aVar.s && this.t == n0aVar.t && this.u == n0aVar.u;
    }

    public final int hashCode() {
        int iE = bjb.e(Long.hashCode(this.a) * 31, 31, this.b);
        Integer num = this.c;
        int iHashCode = (iE + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iE2 = bjb.e((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f);
        Integer num2 = this.g;
        int iHashCode3 = (this.h.hashCode() + ((iE2 + (num2 == null ? 0 : num2.hashCode())) * 31)) * 31;
        Integer num3 = this.i;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Double d = this.j;
        int iHashCode5 = (iHashCode4 + (d == null ? 0 : d.hashCode())) * 31;
        String str3 = this.k;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.l;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.m;
        int iD = bjb.d((iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.n);
        Integer num4 = this.o;
        int iHashCode8 = (iD + (num4 == null ? 0 : num4.hashCode())) * 31;
        Double d2 = this.p;
        int iHashCode9 = (iHashCode8 + (d2 == null ? 0 : d2.hashCode())) * 31;
        String str6 = this.q;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Long l = this.r;
        return Boolean.hashCode(this.u) + tb2.d(bjb.b(this.s, (iHashCode10 + (l != null ? l.hashCode() : 0)) * 31, 31), 31, this.t);
    }

    public final String toString() {
        StringBuilder sbJ = ee6.j(this.a, "MovieEntity(id=", ", backendId=", this.b);
        sbJ.append(", tmdbId=");
        sbJ.append(this.c);
        sbJ.append(", imdbId=");
        sbJ.append(this.d);
        tb2.A(sbJ, ", slug=", this.e, ", title=", this.f);
        sbJ.append(", year=");
        sbJ.append(this.g);
        sbJ.append(", watchState=");
        sbJ.append(this.h);
        sbJ.append(", userRating=");
        sbJ.append(this.i);
        sbJ.append(", userRatingPrecise=");
        sbJ.append(this.j);
        tb2.A(sbJ, ", watchedAt=", this.k, ", watchlistedAt=", this.l);
        sbJ.append(", ratedAt=");
        sbJ.append(this.m);
        sbJ.append(", updatedAt=");
        sbJ.append(this.n);
        sbJ.append(", runtime=");
        sbJ.append(this.o);
        sbJ.append(", rating=");
        sbJ.append(this.p);
        sbJ.append(", releaseDate=");
        sbJ.append(this.q);
        sbJ.append(", metadataRefreshedAt=");
        sbJ.append(this.r);
        sbJ.append(", plays=");
        sbJ.append(this.s);
        sbJ.append(", watchlistRemoteConfirmed=");
        sbJ.append(this.t);
        sbJ.append(", ratingRemoteConfirmed=");
        sbJ.append(this.u);
        sbJ.append(")");
        return sbJ.toString();
    }

    public n0a(long j, String str, Integer num, String str2, String str3, String str4, Integer num2, d3j d3jVar, Integer num3, Double d, String str5, String str6, String str7, long j2, Integer num4, Double d2, String str8, Long l, int i, boolean z, boolean z2) {
        str.getClass();
        str4.getClass();
        d3jVar.getClass();
        this.a = j;
        this.b = str;
        this.c = num;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = num2;
        this.h = d3jVar;
        this.i = num3;
        this.j = d;
        this.k = str5;
        this.l = str6;
        this.m = str7;
        this.n = j2;
        this.o = num4;
        this.p = d2;
        this.q = str8;
        this.r = l;
        this.s = i;
        this.t = z;
        this.u = z2;
    }
}
