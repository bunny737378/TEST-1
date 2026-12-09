package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class r95 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public r95(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r95)) {
            return false;
        }
        r95 r95Var = (r95) obj;
        return Float.compare(this.a, r95Var.a) == 0 && Float.compare(this.b, r95Var.b) == 0 && Float.compare(this.c, r95Var.c) == 0 && Float.compare(this.d, r95Var.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + fk2.b(this.c, fk2.b(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbT = cg5.t("FestiveSpark(angle=", this.a, ", speed=", this.b, ", size=");
        sbT.append(this.c);
        sbT.append(", spin=");
        sbT.append(this.d);
        sbT.append(")");
        return sbT.toString();
    }
}
