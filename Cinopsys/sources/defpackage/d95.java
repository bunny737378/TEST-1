package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class d95 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;

    public d95(float f, float f2, float f3, float f4, float f5) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d95)) {
            return false;
        }
        d95 d95Var = (d95) obj;
        return Float.compare(this.a, d95Var.a) == 0 && Float.compare(this.b, d95Var.b) == 0 && Float.compare(this.c, d95Var.c) == 0 && Float.compare(this.d, d95Var.d) == 0 && Float.compare(this.e, d95Var.e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.e) + fk2.b(this.d, fk2.b(this.c, fk2.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbT = cg5.t("FestiveFireSpark(angle=", this.a, ", reach=", this.b, ", size=");
        tb2.z(sbT, this.c, ", spin=", this.d, ", phase=");
        return bvc.k(sbT, this.e, ")");
    }
}
