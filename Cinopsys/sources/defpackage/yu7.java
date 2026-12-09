package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class yu7 {
    public static final yu7 d;
    public final float a;
    public final int b;
    public final int c;

    static {
        vu7.a(-1.0f);
        d = new yu7(-1.0f, 17, 0);
    }

    public yu7(float f, int i, int i2) {
        this.a = f;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yu7)) {
            return false;
        }
        yu7 yu7Var = (yu7) obj;
        return Float.compare(this.a, yu7Var.a) == 0 && this.b == yu7Var.b && this.c == yu7Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + bjb.b(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        String str;
        String strB = vu7.b(this.a);
        String str2 = "Invalid";
        int i = this.b;
        if (i == 1) {
            str = "LineHeightStyle.Trim.FirstLineTop";
        } else if (i == 16) {
            str = "LineHeightStyle.Trim.LastLineBottom";
        } else if (i == 17) {
            str = "LineHeightStyle.Trim.Both";
        } else {
            str = i == 0 ? "LineHeightStyle.Trim.None" : "Invalid";
        }
        int i2 = this.c;
        if (i2 == 0) {
            str2 = "LineHeightStyle.Mode.Fixed";
        } else if (i2 == 1) {
            str2 = "LineHeightStyle.Mode.Minimum";
        } else if (i2 == 2) {
            str2 = "LineHeightStyle.Mode.Tight";
        } else if (i2 == 3) {
            str2 = "LineHeightStyle.Mode.PerLine";
        }
        return tb2.q(tb2.t("LineHeightStyle(alignment=", strB, ", trim=", str, ",mode="), str2, ")");
    }
}
