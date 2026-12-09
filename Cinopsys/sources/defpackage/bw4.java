package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bw4 {
    public final double a;
    public final Integer b;

    public bw4(double d, Integer num) {
        this.a = d;
        this.b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bw4)) {
            return false;
        }
        bw4 bw4Var = (bw4) obj;
        return Double.compare(this.a, bw4Var.a) == 0 && e77.i(this.b, bw4Var.b);
    }

    public final int hashCode() {
        int iHashCode = Double.hashCode(this.a) * 31;
        Integer num = this.b;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "EpisodeRatingValue(rating=" + this.a + ", votes=" + this.b + ")";
    }
}
