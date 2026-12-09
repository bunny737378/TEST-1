package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class l95 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final int j;

    public l95(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, int i) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
        this.g = f7;
        this.h = f8;
        this.i = f9;
        this.j = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l95)) {
            return false;
        }
        l95 l95Var = (l95) obj;
        return Float.compare(this.a, l95Var.a) == 0 && Float.compare(this.b, l95Var.b) == 0 && Float.compare(this.c, l95Var.c) == 0 && Float.compare(this.d, l95Var.d) == 0 && Float.compare(this.e, l95Var.e) == 0 && Float.compare(this.f, l95Var.f) == 0 && Float.compare(this.g, l95Var.g) == 0 && Float.compare(this.h, l95Var.h) == 0 && Float.compare(this.i, l95Var.i) == 0 && this.j == l95Var.j;
    }

    public final int hashCode() {
        return Integer.hashCode(this.j) + fk2.b(this.i, fk2.b(this.h, fk2.b(this.g, fk2.b(this.f, fk2.b(this.e, fk2.b(this.d, fk2.b(this.c, fk2.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbT = cg5.t("FestiveMote(x=", this.a, ", y=", this.b, ", size=");
        tb2.z(sbT, this.c, ", alpha=", this.d, ", rotation=");
        tb2.z(sbT, this.e, ", delay=", this.f, ", sway=");
        tb2.z(sbT, this.g, ", depth=", this.h, ", phase=");
        sbT.append(this.i);
        sbT.append(", index=");
        sbT.append(this.j);
        sbT.append(")");
        return sbT.toString();
    }
}
