package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class i06 {
    public final long a;
    public final long b;
    public final long c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final float j;
    public final mb3 k;
    public final float l;
    public final float m;
    public final float n;
    public final float o;

    public i06(long j, long j2, long j3, float f, float f2, float f3, float f4, float f5, float f6, float f7, mb3 mb3Var, float f8, float f9, float f10, float f11) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = f;
        this.e = f2;
        this.f = f3;
        this.g = f4;
        this.h = f5;
        this.i = f6;
        this.j = f7;
        this.k = mb3Var;
        this.l = f8;
        this.m = f9;
        this.n = f10;
        this.o = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i06)) {
            return false;
        }
        i06 i06Var = (i06) obj;
        return ysf.a(this.a, i06Var.a) && rma.c(this.b, i06Var.b) && ysf.a(this.c, i06Var.c) && Float.compare(this.d, i06Var.d) == 0 && Float.compare(this.e, i06Var.e) == 0 && Float.compare(this.f, i06Var.f) == 0 && Float.compare(this.g, i06Var.g) == 0 && Float.compare(this.h, i06Var.h) == 0 && Float.compare(this.i, i06Var.i) == 0 && Float.compare(this.j, i06Var.j) == 0 && this.k.equals(i06Var.k) && Float.compare(this.l, i06Var.l) == 0 && Float.compare(this.m, i06Var.m) == 0 && Float.compare(this.n, i06Var.n) == 0 && Float.compare(this.o, i06Var.o) == 0;
    }

    public final int hashCode() {
        return fk2.b(this.o, fk2.b(this.n, fk2.b(this.m, fk2.b(this.l, (this.k.hashCode() + fk2.b(this.j, fk2.b(this.i, fk2.b(this.h, fk2.b(this.g, fk2.b(this.f, fk2.b(this.e, fk2.b(this.d, bjb.d(bjb.d(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31), 31), 31), 31), 31), 31), 31)) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        String strE = ysf.e(this.a);
        String strK = rma.k(this.b);
        String strE2 = ysf.e(this.c);
        StringBuilder sbT = tb2.t("GlassRefractionDetailEffectKey(sampleSize=", strE, ", materialOrigin=", strK, ", materialSize=");
        sbT.append(strE2);
        sbT.append(", sampleStepPx=");
        sbT.append(this.d);
        sbT.append(", refractionStrength=");
        tb2.z(sbT, this.e, ", refractionFoldStrength=", this.f, ", refractionHeightPx=");
        tb2.z(sbT, this.g, ", refractionScalePx=", this.h, ", surfaceProfile=");
        tb2.z(sbT, this.i, ", edgeSoftnessPx=", this.j, ", cornerRadii=");
        sbT.append(this.k);
        sbT.append(", detailWidthPx=");
        sbT.append(this.l);
        sbT.append(", detailIntensity=");
        tb2.z(sbT, this.m, ", detailVisibility=", this.n, ", edgeRefractionWidthPx=");
        return bvc.k(sbT, this.o, ", mergedField=null)");
    }
}
