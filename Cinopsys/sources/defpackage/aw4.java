package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class aw4 {
    public final int a;
    public final Integer b;
    public final Double c;

    public aw4(int i, Double d, Integer num) {
        this.a = i;
        this.b = num;
        this.c = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aw4)) {
            return false;
        }
        aw4 aw4Var = (aw4) obj;
        return this.a == aw4Var.a && e77.i(this.b, aw4Var.b) && e77.i(this.c, aw4Var.c);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Double d = this.c;
        return iHashCode2 + (d != null ? d.hashCode() : 0);
    }

    public final String toString() {
        return "EpisodeRatingStatus(episodeNumber=" + this.a + ", rating=" + this.b + ", ratingPrecise=" + this.c + ")";
    }
}
