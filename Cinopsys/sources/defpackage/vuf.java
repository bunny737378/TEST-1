package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vuf {
    public final long a;

    public /* synthetic */ vuf(long j) {
        this.a = j;
    }

    public static final float a(long j) {
        if (j != uuf.d(Float.NaN, Float.NaN)) {
            return Float.intBitsToFloat((int) (j & 4294967295L));
        }
        ds.r("SliderRange is unspecified");
        return 0.0f;
    }

    public static final float b(long j) {
        if (j != uuf.d(Float.NaN, Float.NaN)) {
            return Float.intBitsToFloat((int) (j >> 32));
        }
        ds.r("SliderRange is unspecified");
        return 0.0f;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vuf) {
            return this.a == ((vuf) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        long jD = uuf.d(Float.NaN, Float.NaN);
        long j = this.a;
        if (j == jD) {
            return "FloatRange.Unspecified";
        }
        return b(j) + ".." + a(j);
    }
}
