package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ef4 {
    public final long a;

    public static final float a(long j) {
        return Float.intBitsToFloat((int) (j >> 32)) + 0.0f;
    }

    public static final float b(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L)) + 0.0f;
    }

    public static String c(long j) {
        return j != 9205357640488583168L ? bjb.q("(", cf4.d(a(j)), ", ", cf4.d(b(j)), ")") : "DpOffset.Unspecified";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ef4) {
            return this.a == ((ef4) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return c(this.a);
    }
}
