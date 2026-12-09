package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tk0 {
    public static final float[] d;
    public static final tk0 e;
    public final float a;
    public final float b;
    public final float c;

    static {
        float[] fArr = xj0.a;
        d = fArr;
        e = new tk0(1.0f, (fArr[2] / 2.0f) + fArr[0], (fArr[3] / 2.0f) + fArr[1]);
    }

    public tk0(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final float a(float f, float f2) {
        float f3 = this.a * f;
        float[] fArr = d;
        return f3 / Math.max(fArr[2], (fArr[3] * f) / Math.max(f2, 1.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tk0)) {
            return false;
        }
        tk0 tk0Var = (tk0) obj;
        return Float.compare(this.a, tk0Var.a) == 0 && Float.compare(this.b, tk0Var.b) == 0 && Float.compare(this.c, tk0Var.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + fk2.b(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return bvc.k(cg5.t("AtlasViewport(zoom=", this.a, ", cx=", this.b, ", cy="), this.c, ")");
    }
}
