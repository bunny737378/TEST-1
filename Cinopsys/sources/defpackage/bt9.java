package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bt9 {
    public final long a;

    public /* synthetic */ bt9(long j) {
        this.a = j;
    }

    public static final /* synthetic */ bt9 a(long j) {
        return new bt9(j);
    }

    public static long b(long j, long j2) {
        return 1 | ((j & 2147483647L) << 1) | (((long) ((((short) Float.intBitsToFloat((int) (j2 >> 32))) << 16) | (((short) Float.intBitsToFloat((int) (j2 & 4294967295L))) & 65535))) << 32);
    }

    public static final boolean c(long j) {
        return (j & 1) != 0;
    }

    public static final long d(long j) {
        int i = (int) (j >>> 32);
        return (((long) Float.floatToRawIntBits((short) (i >>> 16))) << 32) | (((long) Float.floatToRawIntBits((short) (i & 65535))) & 4294967295L);
    }

    public static final long e(long j) {
        return (j >> 1) & 2147483647L;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof bt9) {
            return this.a == ((bt9) obj).a;
        }
        return false;
    }

    public final /* synthetic */ long f() {
        return this.a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return bjb.k(this.a, "IndirectPointerEventData(packedValue=", ")");
    }
}
