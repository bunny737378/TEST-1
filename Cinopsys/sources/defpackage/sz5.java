package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class sz5 {
    public final jy5 a;
    public final float b;
    public final float c;
    public final float d;
    public final long e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final float j;
    public final float k;
    public final float l;
    public final float m;
    public final float n;
    public final float o;
    public final float p;
    public final mb3 q;
    public final float r;
    public final float s;

    public sz5(jy5 jy5Var, float f, float f2, float f3, long j, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, mb3 mb3Var, float f15, float f16) {
        this.a = jy5Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = j;
        this.f = f4;
        this.g = f5;
        this.h = f6;
        this.i = f7;
        this.j = f8;
        this.k = f9;
        this.l = f10;
        this.m = f11;
        this.n = f12;
        this.o = f13;
        this.p = f14;
        this.q = mb3Var;
        this.r = f15;
        this.s = f16;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sz5)) {
            return false;
        }
        sz5 sz5Var = (sz5) obj;
        return this.a.equals(sz5Var.a) && Float.compare(this.b, sz5Var.b) == 0 && Float.compare(this.c, sz5Var.c) == 0 && Float.compare(this.d, sz5Var.d) == 0 && ili.a(this.e, sz5Var.e) && Float.compare(this.f, sz5Var.f) == 0 && Float.compare(this.g, sz5Var.g) == 0 && Float.compare(this.h, sz5Var.h) == 0 && Float.compare(this.i, sz5Var.i) == 0 && Float.compare(this.j, sz5Var.j) == 0 && Float.compare(this.k, sz5Var.k) == 0 && Float.compare(this.l, sz5Var.l) == 0 && Float.compare(this.m, sz5Var.m) == 0 && Float.compare(this.n, sz5Var.n) == 0 && Float.compare(this.o, sz5Var.o) == 0 && Float.compare(this.p, sz5Var.p) == 0 && this.q.equals(sz5Var.q) && Float.compare(this.r, sz5Var.r) == 0 && Float.compare(this.s, sz5Var.s) == 0;
    }

    public final int hashCode() {
        return fk2.b(this.s, fk2.b(this.r, (this.q.hashCode() + fk2.b(this.p, fk2.b(this.o, fk2.b(this.n, fk2.b(this.m, fk2.b(this.l, fk2.b(this.k, fk2.b(this.j, fk2.b(this.i, fk2.b(this.h, fk2.b(this.g, fk2.b(this.f, bjb.d(fk2.b(this.d, fk2.b(this.c, fk2.b(this.b, this.a.hashCode() * 31, 31), 31), 31), 31, this.e), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31)) * 31, 31), 31);
    }

    public final String toString() {
        String strI = wl2.i(this.e);
        StringBuilder sb = new StringBuilder("GlassOpticalEffectKey(coordinates=");
        sb.append(this.a);
        sb.append(", refractionStrength=");
        sb.append(this.b);
        sb.append(", refractionFoldStrength=");
        tb2.z(sb, this.c, ", ambientResponse=", this.d, ", tint=");
        sb.append(strI);
        sb.append(", edgeSoftnessPx=");
        sb.append(this.f);
        sb.append(", refractionHeightPx=");
        tb2.z(sb, this.g, ", chromaticAberrationStrength=", this.h, ", surfaceProfile=");
        tb2.z(sb, this.i, ", chromaticAberrationMode=", this.j, ", contrast=");
        tb2.z(sb, this.k, ", whitePoint=", this.l, ", chromaMultiplier=");
        tb2.z(sb, this.m, ", refractionScalePx=", this.n, ", contentNormalBlend=");
        tb2.z(sb, this.o, ", fresnelExponent=", this.p, ", cornerRadii=");
        sb.append(this.q);
        sb.append(", sampleStepPx=");
        sb.append(this.r);
        sb.append(", edgeRefractionWidthPx=");
        return bvc.k(sb, this.s, ", mergedField=null)");
    }
}
