package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qwd implements ywd {
    public final double a;

    public qwd(double d) {
        this.a = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qwd) && Double.compare(this.a, ((qwd) obj).a) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.a);
    }

    public final String toString() {
        return "SubmitSeasonRating(rating=" + this.a + ")";
    }
}
