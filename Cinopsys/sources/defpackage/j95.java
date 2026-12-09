package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class j95 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final float g;
    public final long h;

    public j95(float f, float f2, float f3, float f4, float f5, boolean z, float f6, long j) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = z;
        this.g = f6;
        this.h = j;
    }

    public static j95 a(j95 j95Var, float f) {
        return new j95(j95Var.a, j95Var.b, j95Var.c, f, j95Var.e, j95Var.f, j95Var.g, j95Var.h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j95)) {
            return false;
        }
        j95 j95Var = (j95) obj;
        return Float.compare(this.a, j95Var.a) == 0 && Float.compare(this.b, j95Var.b) == 0 && Float.compare(this.c, j95Var.c) == 0 && Float.compare(this.d, j95Var.d) == 0 && Float.compare(this.e, j95Var.e) == 0 && this.f == j95Var.f && Float.compare(this.g, j95Var.g) == 0 && this.h == j95Var.h;
    }

    public final int hashCode() {
        return Long.hashCode(this.h) + fk2.b(this.g, tb2.d(fk2.b(this.e, fk2.b(this.d, fk2.b(this.c, fk2.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31), 31, this.f), 31);
    }

    public final String toString() {
        StringBuilder sbT = cg5.t("FestiveGlint(x=", this.a, ", y=", this.b, ", sizeDp=");
        tb2.z(sbT, this.c, ", alpha=", this.d, ", rotation=");
        sbT.append(this.e);
        sbT.append(", soft=");
        sbT.append(this.f);
        sbT.append(", white=");
        sbT.append(this.g);
        sbT.append(", tint=");
        sbT.append(this.h);
        sbT.append(")");
        return sbT.toString();
    }
}
