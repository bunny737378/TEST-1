package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tuc {
    public final String A;
    public final String B;
    public final Double C;
    public final Integer D;
    public final tdb E;
    public final wv0 a;
    public final Double b;
    public final Integer c;
    public final String d;
    public final tdb e;
    public final Double f;
    public final String g;
    public final Double h;
    public final String i;
    public final Integer j;
    public final String k;
    public final Integer l;
    public final String m;
    public final Double n;
    public final String o;
    public final Double p;
    public final String q;
    public final boolean r;
    public final Double s;
    public final Integer t;
    public final Double u;
    public final Double v;
    public final Integer w;
    public final Integer x;
    public final Integer y;
    public final Integer z;

    public tuc(wv0 wv0Var, Double d, Integer num, String str, tdb tdbVar, Double d2, String str2, Double d3, String str3, Integer num2, String str4, Integer num3, String str5, Double d4, String str6, Double d5, String str7, boolean z, Double d6, Integer num4, Double d7, Double d8, Integer num5, Integer num6, Integer num7, Integer num8, String str8, String str9, Double d9, Integer num9, tdb tdbVar2) {
        this.a = wv0Var;
        this.b = d;
        this.c = num;
        this.d = str;
        this.e = tdbVar;
        this.f = d2;
        this.g = str2;
        this.h = d3;
        this.i = str3;
        this.j = num2;
        this.k = str4;
        this.l = num3;
        this.m = str5;
        this.n = d4;
        this.o = str6;
        this.p = d5;
        this.q = str7;
        this.r = z;
        this.s = d6;
        this.t = num4;
        this.u = d7;
        this.v = d8;
        this.w = num5;
        this.x = num6;
        this.y = num7;
        this.z = num8;
        this.A = str8;
        this.B = str9;
        this.C = d9;
        this.D = num9;
        this.E = tdbVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tuc)) {
            return false;
        }
        tuc tucVar = (tuc) obj;
        return this.a == tucVar.a && e77.i(this.b, tucVar.b) && e77.i(this.c, tucVar.c) && e77.i(this.d, tucVar.d) && e77.i(this.e, tucVar.e) && e77.i(this.f, tucVar.f) && e77.i(this.g, tucVar.g) && e77.i(this.h, tucVar.h) && e77.i(this.i, tucVar.i) && e77.i(this.j, tucVar.j) && this.k.equals(tucVar.k) && e77.i(this.l, tucVar.l) && this.m.equals(tucVar.m) && e77.i(this.n, tucVar.n) && e77.i(this.o, tucVar.o) && e77.i(this.p, tucVar.p) && e77.i(this.q, tucVar.q) && this.r == tucVar.r && e77.i(this.s, tucVar.s) && e77.i(this.t, tucVar.t) && e77.i(this.u, tucVar.u) && e77.i(this.v, tucVar.v) && e77.i(this.w, tucVar.w) && e77.i(this.x, tucVar.x) && e77.i(this.y, tucVar.y) && e77.i(this.z, tucVar.z) && e77.i(this.A, tucVar.A) && e77.i(this.B, tucVar.B) && e77.i(this.C, tucVar.C) && e77.i(this.D, tucVar.D) && e77.i(this.E, tucVar.E);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Double d = this.b;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Integer num = this.c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.d;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        tdb tdbVar = this.e;
        int iHashCode5 = (iHashCode4 + (tdbVar == null ? 0 : tdbVar.hashCode())) * 31;
        Double d2 = this.f;
        int iHashCode6 = (iHashCode5 + (d2 == null ? 0 : d2.hashCode())) * 31;
        String str2 = this.g;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d3 = this.h;
        int iHashCode8 = (iHashCode7 + (d3 == null ? 0 : d3.hashCode())) * 31;
        String str3 = this.i;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.j;
        int iE = bjb.e((iHashCode9 + (num2 == null ? 0 : num2.hashCode())) * 31, 31, this.k);
        Integer num3 = this.l;
        int iE2 = bjb.e((iE + (num3 == null ? 0 : num3.hashCode())) * 31, 31, this.m);
        Double d4 = this.n;
        int iHashCode10 = (iE2 + (d4 == null ? 0 : d4.hashCode())) * 31;
        String str4 = this.o;
        int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Double d5 = this.p;
        int iHashCode12 = (iHashCode11 + (d5 == null ? 0 : d5.hashCode())) * 31;
        String str5 = this.q;
        int iD = tb2.d((iHashCode12 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.r);
        Double d6 = this.s;
        int iHashCode13 = (iD + (d6 == null ? 0 : d6.hashCode())) * 31;
        Integer num4 = this.t;
        int iHashCode14 = (iHashCode13 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Double d7 = this.u;
        int iHashCode15 = (iHashCode14 + (d7 == null ? 0 : d7.hashCode())) * 961;
        Double d8 = this.v;
        int iHashCode16 = (iHashCode15 + (d8 == null ? 0 : d8.hashCode())) * 31;
        Integer num5 = this.w;
        int iHashCode17 = (iHashCode16 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.x;
        int iHashCode18 = (iHashCode17 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.y;
        int iHashCode19 = (iHashCode18 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.z;
        int iHashCode20 = (iHashCode19 + (num8 == null ? 0 : num8.hashCode())) * 31;
        String str6 = this.A;
        int iHashCode21 = (iHashCode20 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.B;
        int iHashCode22 = (iHashCode21 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Double d9 = this.C;
        int iHashCode23 = (iHashCode22 + (d9 == null ? 0 : d9.hashCode())) * 31;
        Integer num9 = this.D;
        int iHashCode24 = (iHashCode23 + (num9 == null ? 0 : num9.hashCode())) * 31;
        tdb tdbVar2 = this.E;
        return iHashCode24 + (tdbVar2 != null ? tdbVar2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RatingStripInputs(activeBackend=");
        sb.append(this.a);
        sb.append(", primaryRating=");
        sb.append(this.b);
        sb.append(", primaryVotes=");
        fk2.v(this.c, ", primaryShareUrl=", this.d, ", primaryDistribution=", sb);
        sb.append(this.e);
        sb.append(", imdbRating=");
        sb.append(this.f);
        sb.append(", imdbUrl=");
        fk2.z(sb, this.g, ", malRating=", this.h, ", malUrl=");
        b3.v(this.j, this.i, ", metascore=", ", metacriticSearchUrl=", sb);
        b3.v(this.l, this.k, ", rottenTomatoesPercent=", ", rottenTomatoesSearchUrl=", sb);
        fk2.z(sb, this.m, ", tmdbRating=", this.n, ", tmdbUrl=");
        fk2.z(sb, this.o, ", letterboxdRating=", this.p, ", letterboxdUrl=");
        bvc.x(this.q, ", backendSuppliesRatings=", ", metacriticUserRating=", sb, this.r);
        sb.append(this.s);
        sb.append(", rottenTomatoesAudiencePercent=");
        sb.append(this.t);
        sb.append(", traktRating=");
        sb.append(this.u);
        sb.append(", traktUrl=null, rogerEbertRating=");
        sb.append(this.v);
        sb.append(", imdbVotes=");
        fk2.y(sb, this.w, ", tmdbVotes=", this.x, ", letterboxdVotes=");
        fk2.y(sb, this.y, ", malVotes=", this.z, ", rottenTomatoesStatus=");
        tb2.A(sb, this.A, ", rottenTomatoesAudienceStatus=", this.B, ", traktCommunityRating=");
        sb.append(this.C);
        sb.append(", traktCommunityVotes=");
        sb.append(this.D);
        sb.append(", traktCommunityDistribution=");
        sb.append(this.E);
        sb.append(")");
        return sb.toString();
    }
}
