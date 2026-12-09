package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xyg {
    public final int a;

    public /* synthetic */ xyg(int i) {
        this.a = i;
    }

    public static final /* synthetic */ xyg a() {
        return new xyg(3);
    }

    public static String b(int i) {
        if (i == 1) {
            return "Left";
        }
        if (i == 2) {
            return "Right";
        }
        if (i == 3) {
            return "Center";
        }
        if (i == 4) {
            return "Justify";
        }
        if (i == 5) {
            return "Start";
        }
        if (i == 6) {
            return "End";
        }
        return i == 0 ? "Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xyg) {
            return this.a == ((xyg) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return b(this.a);
    }
}
