package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class cf4 implements Comparable {
    public final float q;

    public /* synthetic */ cf4(float f) {
        this.q = f;
    }

    public static final /* synthetic */ cf4 a(float f) {
        return new cf4(f);
    }

    public static int b(float f, float f2) {
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            return 0;
        }
        return Float.compare(f, f2);
    }

    public static final boolean c(float f, float f2) {
        return Float.compare(f, f2) == 0;
    }

    public static String d(float f) {
        if (Float.isNaN(f)) {
            return "Dp.Unspecified";
        }
        return f + ".dp";
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return b(this.q, ((cf4) obj).q);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cf4) {
            return Float.compare(this.q, ((cf4) obj).q) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.q);
    }

    public final String toString() {
        return d(this.q);
    }
}
