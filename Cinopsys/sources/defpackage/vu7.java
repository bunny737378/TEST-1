package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class vu7 {
    public final float a;

    public static void a(float f) {
        if ((0.0f > f || f > 1.0f) && f != -1.0f) {
            k17.c("topRatio should be in [0..1] range or -1");
        }
    }

    public static String b(float f) {
        a(0.0f);
        if (f == 0.0f) {
            return "LineHeightStyle.Alignment.Top";
        }
        a(0.5f);
        if (f == 0.5f) {
            return "LineHeightStyle.Alignment.Center";
        }
        a(-1.0f);
        if (f == -1.0f) {
            return "LineHeightStyle.Alignment.Proportional";
        }
        a(1.0f);
        if (f == 1.0f) {
            return "LineHeightStyle.Alignment.Bottom";
        }
        return "LineHeightStyle.Alignment(topPercentage = " + f + ")";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vu7) {
            return Float.compare(this.a, ((vu7) obj).a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return b(this.a);
    }
}
