package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class imb {
    public final long a;

    public static final boolean a(long j, long j2) {
        return j == j2;
    }

    public static String b(long j) {
        return bjb.k(j, "PointerId(value=", ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof imb) {
            return this.a == ((imb) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return b(this.a);
    }
}
