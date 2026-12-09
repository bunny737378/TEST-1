package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ju7 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;

    public ju7(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = (float) Math.ceil(f + f2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ju7)) {
            return false;
        }
        ju7 ju7Var = (ju7) obj;
        return Float.compare(this.a, ju7Var.a) == 0 && Float.compare(this.b, ju7Var.b) == 0 && Float.compare(this.c, ju7Var.c) == 0 && Float.compare(this.d, ju7Var.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + fk2.b(this.c, fk2.b(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbT = cg5.t("LineBands(text=", this.a, ", gap=", this.b, ", tickGap=");
        sbT.append(this.c);
        sbT.append(", plot=");
        sbT.append(this.d);
        sbT.append(")");
        return sbT.toString();
    }
}
