package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class yfi {
    public final long a;

    public /* synthetic */ yfi(long j) {
        this.a = j;
    }

    public static long a(float f, long j) {
        return v7h.I(Float.intBitsToFloat((int) (j >> 32)), f);
    }

    public static final boolean b(long j, long j2) {
        return j == j2;
    }

    public static String c(long j) {
        return bjb.k(j, "TransformOrigin(packedValue=", ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof yfi) {
            return this.a == ((yfi) obj).a;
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
