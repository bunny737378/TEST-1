package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dt5 {
    public final Integer a;
    public final String b;
    public final Integer c;
    public final Double d;
    public final Double e;
    public final Double f;
    public final int g;
    public final int h;
    public final int i;
    public final Integer j;
    public final String k;
    public final String l;

    public /* synthetic */ dt5(Integer num, String str, Integer num2, Double d, Double d2, Double d3, int i, int i2, int i3, int i4) {
        this((i4 & 1) != 0 ? null : num, (i4 & 2) != 0 ? null : str, (i4 & 4) != 0 ? null : num2, (i4 & 8) != 0 ? null : d, (i4 & 16) != 0 ? null : d2, (i4 & 32) != 0 ? null : d3, (i4 & 64) != 0 ? 0 : i, (i4 & 128) != 0 ? 0 : i2, (i4 & 256) != 0 ? 0 : i3, null, null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dt5)) {
            return false;
        }
        dt5 dt5Var = (dt5) obj;
        return e77.i(this.a, dt5Var.a) && e77.i(this.b, dt5Var.b) && e77.i(this.c, dt5Var.c) && e77.i(this.d, dt5Var.d) && e77.i(this.e, dt5Var.e) && e77.i(this.f, dt5Var.f) && this.g == dt5Var.g && this.h == dt5Var.h && this.i == dt5Var.i && e77.i(this.j, dt5Var.j) && e77.i(this.k, dt5Var.k) && e77.i(this.l, dt5Var.l);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.c;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Double d = this.d;
        int iHashCode4 = (iHashCode3 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.e;
        int iHashCode5 = (iHashCode4 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.f;
        int iB = bjb.b(this.i, bjb.b(this.h, bjb.b(this.g, (iHashCode5 + (d3 == null ? 0 : d3.hashCode())) * 31, 31), 31), 31);
        Integer num3 = this.j;
        int iHashCode6 = (iB + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str2 = this.k;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.l;
        return iHashCode7 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FunFacts(averageMovieRuntime=");
        sb.append(this.a);
        sb.append(", longestMovieTitle=");
        sb.append(this.b);
        sb.append(", longestMovieRuntime=");
        fk2.x(sb, this.c, ", averageRatingGiven=", this.d, ", averageMovieRating=");
        sb.append(this.e);
        sb.append(", averageShowRating=");
        sb.append(this.f);
        sb.append(", totalRewatches=");
        lra.B(sb, this.g, ", movieRewatches=", this.h, ", episodeRewatches=");
        sb.append(this.i);
        sb.append(", totalPlays=");
        sb.append(this.j);
        sb.append(", earliestWatchedAt=");
        return cg5.r(sb, this.k, ", latestWatchedAt=", this.l, ")");
    }

    public dt5(Integer num, String str, Integer num2, Double d, Double d2, Double d3, int i, int i2, int i3, Integer num3, String str2, String str3) {
        this.a = num;
        this.b = str;
        this.c = num2;
        this.d = d;
        this.e = d2;
        this.f = d3;
        this.g = i;
        this.h = i2;
        this.i = i3;
        this.j = num3;
        this.k = str2;
        this.l = str3;
    }
}
