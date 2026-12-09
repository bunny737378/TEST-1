package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mb3 {
    public static final mb3 e = new mb3(0.0f, 0.0f, 0.0f, 0.0f);
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public mb3(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mb3)) {
            return false;
        }
        mb3 mb3Var = (mb3) obj;
        return Float.compare(this.a, mb3Var.a) == 0 && Float.compare(this.b, mb3Var.b) == 0 && Float.compare(this.c, mb3Var.c) == 0 && Float.compare(this.d, mb3Var.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + fk2.b(this.c, fk2.b(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbT = cg5.t("CornerRadii(topLeft=", this.a, ", topRight=", this.b, ", bottomRight=");
        sbT.append(this.c);
        sbT.append(", bottomLeft=");
        sbT.append(this.d);
        sbT.append(")");
        return sbT.toString();
    }
}
