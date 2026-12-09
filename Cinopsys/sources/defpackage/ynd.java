package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ynd {
    public final long a;

    public static String a(long j) {
        return lra.o("ScaleFactor(", Float.intBitsToFloat((int) (j >> 32)), ", ", Float.intBitsToFloat((int) (j & 4294967295L)), ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ynd) {
            return this.a == ((ynd) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return a(this.a);
    }
}
