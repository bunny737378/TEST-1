package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dy7 implements gz7 {
    public final int a;
    public final double b;

    public dy7(double d, int i) {
        this.a = i;
        this.b = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dy7)) {
            return false;
        }
        dy7 dy7Var = (dy7) obj;
        return this.a == dy7Var.a && Double.compare(this.b, dy7Var.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "RateEpisode(episodeNumber=" + this.a + ", rating=" + this.b + ")";
    }
}
