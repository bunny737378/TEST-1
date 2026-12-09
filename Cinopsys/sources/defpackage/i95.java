package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class i95 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;

    public i95(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
        this.g = f7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i95)) {
            return false;
        }
        i95 i95Var = (i95) obj;
        return Float.compare(this.a, i95Var.a) == 0 && Float.compare(this.b, i95Var.b) == 0 && Float.compare(this.c, i95Var.c) == 0 && Float.compare(this.d, i95Var.d) == 0 && Float.compare(this.e, i95Var.e) == 0 && Float.compare(this.f, i95Var.f) == 0 && Float.compare(this.g, i95Var.g) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.g) + fk2.b(this.f, fk2.b(this.e, fk2.b(this.d, fk2.b(this.c, fk2.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbT = cg5.t("FestiveFrame(x=", this.a, ", y=", this.b, ", dyDp=");
        tb2.z(sbT, this.c, ", alpha=", this.d, ", rotation=");
        tb2.z(sbT, this.e, ", glow=", this.f, ", scale=");
        return bvc.k(sbT, this.g, ")");
    }
}
