package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class e6h {
    public static final f6h[] b = {new f6h(0), new f6h(4294967296L), new f6h(8589934592L)};
    public final long a;

    public static final boolean a(long j, long j2) {
        return j == j2;
    }

    public static final long b(long j) {
        return b[(int) ((j & 1095216660480L) >>> 32)].a;
    }

    public static final float c(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    public static final boolean d(long j) {
        return (j & 1095216660480L) == 8589934592L;
    }

    public static String e(long j) {
        long jB = b(j);
        if (f6h.a(jB, 0L)) {
            return "Unspecified";
        }
        if (f6h.a(jB, 4294967296L)) {
            return c(j) + ".sp";
        }
        if (!f6h.a(jB, 8589934592L)) {
            return "Invalid";
        }
        return c(j) + ".em";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e6h) {
            return this.a == ((e6h) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return e(this.a);
    }
}
