package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class i1c implements z2c {
    public final int a;
    public final double b;

    public i1c(double d, int i) {
        this.a = i;
        this.b = d;
    }

    public final int a() {
        return this.a;
    }

    public final double b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i1c)) {
            return false;
        }
        i1c i1cVar = (i1c) obj;
        return this.a == i1cVar.a && Double.compare(this.b, i1cVar.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "RateEpisode(episodeNumber=" + this.a + ", rating=" + this.b + ")";
    }
}
