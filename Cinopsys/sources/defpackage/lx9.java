package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lx9 implements qx9 {
    public final double a;

    public lx9(double d) {
        this.a = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof lx9) && Double.compare(this.a, ((lx9) obj).a) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.a);
    }

    public final String toString() {
        return "SubmitRating(rating=" + this.a + ")";
    }
}
