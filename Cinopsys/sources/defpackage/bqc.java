package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bqc {
    public final Double a;
    public final Integer b;
    public final tdb c;
    public final Double d;
    public final Integer e;
    public final tdb f;
    public final Double g;
    public final Double h;
    public final Integer i;
    public final Integer j;
    public final boolean k;
    public final Integer l;

    public bqc(Double d, Integer num, tdb tdbVar, Double d2, Integer num2, tdb tdbVar2, Double d3, Double d4, Integer num3, Integer num4, boolean z, Integer num5) {
        this.a = d;
        this.b = num;
        this.c = tdbVar;
        this.d = d2;
        this.e = num2;
        this.f = tdbVar2;
        this.g = d3;
        this.h = d4;
        this.i = num3;
        this.j = num4;
        this.k = z;
        this.l = num5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bqc)) {
            return false;
        }
        bqc bqcVar = (bqc) obj;
        return e77.i(this.a, bqcVar.a) && e77.i(this.b, bqcVar.b) && e77.i(this.c, bqcVar.c) && e77.i(this.d, bqcVar.d) && e77.i(this.e, bqcVar.e) && e77.i(this.f, bqcVar.f) && e77.i(this.g, bqcVar.g) && e77.i(this.h, bqcVar.h) && e77.i(this.i, bqcVar.i) && e77.i(this.j, bqcVar.j) && this.k == bqcVar.k && e77.i(this.l, bqcVar.l);
    }

    public final int hashCode() {
        Double d = this.a;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        tdb tdbVar = this.c;
        int iHashCode3 = (iHashCode2 + (tdbVar == null ? 0 : tdbVar.hashCode())) * 31;
        Double d2 = this.d;
        int iHashCode4 = (iHashCode3 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Integer num2 = this.e;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        tdb tdbVar2 = this.f;
        int iHashCode6 = (iHashCode5 + (tdbVar2 == null ? 0 : tdbVar2.hashCode())) * 31;
        Double d3 = this.g;
        int iHashCode7 = (iHashCode6 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.h;
        int iHashCode8 = (iHashCode7 + (d4 == null ? 0 : d4.hashCode())) * 31;
        Integer num3 = this.i;
        int iHashCode9 = (iHashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.j;
        int iD = tb2.d((iHashCode9 + (num4 == null ? 0 : num4.hashCode())) * 31, 31, this.k);
        Integer num5 = this.l;
        return iD + (num5 != null ? num5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RailRatings(traktRating=");
        sb.append(this.a);
        sb.append(", traktVotes=");
        sb.append(this.b);
        sb.append(", ratingDistribution=");
        sb.append(this.c);
        sb.append(", traktCommunityRating=");
        sb.append(this.d);
        sb.append(", traktCommunityVotes=");
        sb.append(this.e);
        sb.append(", traktCommunityDistribution=");
        sb.append(this.f);
        sb.append(", imdbRating=");
        sb.append(this.g);
        sb.append(", malRating=");
        sb.append(this.h);
        sb.append(", metascore=");
        fk2.y(sb, this.i, ", rottenTomatoesPercent=", this.j, ", ratingsLoading=");
        sb.append(this.k);
        sb.append(", userRating=");
        sb.append(this.l);
        sb.append(")");
        return sb.toString();
    }
}
