package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class awe implements lwe {
    public final double a;

    public awe(double d) {
        this.a = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof awe) && Double.compare(this.a, ((awe) obj).a) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.a);
    }

    public final String toString() {
        return "SubmitRating(rating=" + this.a + ")";
    }
}
