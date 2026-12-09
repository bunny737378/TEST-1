package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class o96 implements p96 {
    public static void a(float f) {
        if (Math.abs(f) > Float.MAX_VALUE || f < 0.0f || f > 1.0f) {
            ds.i("qualityFraction needs to be finite and in the range 0 <= x <= 1f");
        }
    }

    public final boolean equals(Object obj) {
        return obj instanceof o96;
    }

    public final int hashCode() {
        return 1056964608;
    }

    public final String toString() {
        return "Fixed(qualityFraction=0.5)";
    }
}
