package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class s25 {
    public final Double a;
    public final Integer b;
    public final Integer c;
    public final Double d;
    public final Double e;
    public final Double f;
    public final Integer g;
    public final Double h;
    public final Double i;
    public final Double j;
    public final Integer k;
    public final Integer l;
    public final Integer m;
    public final Integer n;
    public final String o;
    public final String p;

    public /* synthetic */ s25(Double d, Integer num, Integer num2, Double d2, Double d3, Double d4, Integer num3, Double d5, Double d6, Double d7, Integer num4, Integer num5, Integer num6, Integer num7, String str, String str2, int i) {
        this((i & 1) != 0 ? null : d, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : num2, (i & 8) != 0 ? null : d2, (i & 16) != 0 ? null : d3, (i & 32) != 0 ? null : d4, (i & 64) != 0 ? null : num3, (i & 128) != 0 ? null : d5, (i & 256) != 0 ? null : d6, (i & 512) != 0 ? null : d7, (i & 1024) != 0 ? null : num4, (i & 2048) != 0 ? null : num5, (i & 4096) != 0 ? null : num6, (i & 8192) != 0 ? null : num7, (i & 16384) != 0 ? null : str, (i & 32768) != 0 ? null : str2);
    }

    public final boolean a() {
        return this.a == null && this.b == null && this.c == null && this.d == null && this.e == null && this.f == null && this.g == null && this.h == null && this.i == null && this.j == null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s25)) {
            return false;
        }
        s25 s25Var = (s25) obj;
        return e77.i(this.a, s25Var.a) && e77.i(this.b, s25Var.b) && e77.i(this.c, s25Var.c) && e77.i(this.d, s25Var.d) && e77.i(this.e, s25Var.e) && e77.i(this.f, s25Var.f) && e77.i(this.g, s25Var.g) && e77.i(this.h, s25Var.h) && e77.i(this.i, s25Var.i) && e77.i(this.j, s25Var.j) && e77.i(this.k, s25Var.k) && e77.i(this.l, s25Var.l) && e77.i(this.m, s25Var.m) && e77.i(this.n, s25Var.n) && e77.i(this.o, s25Var.o) && e77.i(this.p, s25Var.p);
    }

    public final int hashCode() {
        Double d = this.a;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.c;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Double d2 = this.d;
        int iHashCode4 = (iHashCode3 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.e;
        int iHashCode5 = (iHashCode4 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.f;
        int iHashCode6 = (iHashCode5 + (d4 == null ? 0 : d4.hashCode())) * 31;
        Integer num3 = this.g;
        int iHashCode7 = (iHashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Double d5 = this.h;
        int iHashCode8 = (iHashCode7 + (d5 == null ? 0 : d5.hashCode())) * 31;
        Double d6 = this.i;
        int iHashCode9 = (iHashCode8 + (d6 == null ? 0 : d6.hashCode())) * 31;
        Double d7 = this.j;
        int iHashCode10 = (iHashCode9 + (d7 == null ? 0 : d7.hashCode())) * 31;
        Integer num4 = this.k;
        int iHashCode11 = (iHashCode10 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.l;
        int iHashCode12 = (iHashCode11 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.m;
        int iHashCode13 = (iHashCode12 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.n;
        int iHashCode14 = (iHashCode13 + (num7 == null ? 0 : num7.hashCode())) * 31;
        String str = this.o;
        int iHashCode15 = (iHashCode14 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.p;
        return iHashCode15 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExternalRatings(imdb=");
        sb.append(this.a);
        sb.append(", metacritic=");
        sb.append(this.b);
        sb.append(", rottenTomatoes=");
        fk2.x(sb, this.c, ", tmdb=", this.d, ", letterboxd=");
        sb.append(this.e);
        sb.append(", trakt=");
        sb.append(this.f);
        sb.append(", rottenTomatoesAudience=");
        fk2.x(sb, this.g, ", metacriticUser=", this.h, ", rogerEbert=");
        sb.append(this.i);
        sb.append(", myAnimeList=");
        sb.append(this.j);
        sb.append(", imdbVotes=");
        fk2.y(sb, this.k, ", tmdbVotes=", this.l, ", letterboxdVotes=");
        fk2.y(sb, this.m, ", myAnimeListVotes=", this.n, ", rottenTomatoesState=");
        return cg5.r(sb, this.o, ", rottenTomatoesAudienceState=", this.p, ")");
    }

    public s25(Double d, Integer num, Integer num2, Double d2, Double d3, Double d4, Integer num3, Double d5, Double d6, Double d7, Integer num4, Integer num5, Integer num6, Integer num7, String str, String str2) {
        this.a = d;
        this.b = num;
        this.c = num2;
        this.d = d2;
        this.e = d3;
        this.f = d4;
        this.g = num3;
        this.h = d5;
        this.i = d6;
        this.j = d7;
        this.k = num4;
        this.l = num5;
        this.m = num6;
        this.n = num7;
        this.o = str;
        this.p = str2;
    }
}
