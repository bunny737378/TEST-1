package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class p06 {
    public final float A;
    public final float B;
    public final jy5 a;
    public final float b;
    public final float c;
    public final float d;
    public final long e;
    public final float f;
    public final float g;
    public final long h;
    public final long i;
    public final float j;
    public final float k;
    public final float l;
    public final float m;
    public final float n;
    public final float o;
    public final float p;
    public final float q;
    public final float r;
    public final float s;
    public final float t;
    public final float u;
    public final float v;
    public final float w;
    public final mb3 x;
    public final long y;
    public final float z;

    public p06(jy5 jy5Var, float f, float f2, float f3, long j, float f4, float f5, long j2, long j3, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, mb3 mb3Var, long j4, float f20, float f21, float f22) {
        this.a = jy5Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = j;
        this.f = f4;
        this.g = f5;
        this.h = j2;
        this.i = j3;
        this.j = f6;
        this.k = f7;
        this.l = f8;
        this.m = f9;
        this.n = f10;
        this.o = f11;
        this.p = f12;
        this.q = f13;
        this.r = f14;
        this.s = f15;
        this.t = f16;
        this.u = f17;
        this.v = f18;
        this.w = f19;
        this.x = mb3Var;
        this.y = j4;
        this.z = f20;
        this.A = f21;
        this.B = f22;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p06)) {
            return false;
        }
        p06 p06Var = (p06) obj;
        return this.a.equals(p06Var.a) && Float.compare(this.b, p06Var.b) == 0 && Float.compare(this.c, p06Var.c) == 0 && Float.compare(this.d, p06Var.d) == 0 && ili.a(this.e, p06Var.e) && Float.compare(this.f, p06Var.f) == 0 && Float.compare(this.g, p06Var.g) == 0 && ili.a(this.h, p06Var.h) && ili.a(this.i, p06Var.i) && Float.compare(this.j, p06Var.j) == 0 && Float.compare(this.k, p06Var.k) == 0 && Float.compare(this.l, p06Var.l) == 0 && Float.compare(this.m, p06Var.m) == 0 && Float.compare(this.n, p06Var.n) == 0 && Float.compare(this.o, p06Var.o) == 0 && Float.compare(this.p, p06Var.p) == 0 && Float.compare(this.q, p06Var.q) == 0 && Float.compare(this.r, p06Var.r) == 0 && Float.compare(this.s, p06Var.s) == 0 && Float.compare(this.t, p06Var.t) == 0 && Float.compare(this.u, p06Var.u) == 0 && Float.compare(this.v, p06Var.v) == 0 && Float.compare(this.w, p06Var.w) == 0 && this.x.equals(p06Var.x) && rma.c(this.y, p06Var.y) && Float.compare(this.z, p06Var.z) == 0 && Float.compare(this.A, p06Var.A) == 0 && Float.compare(this.B, p06Var.B) == 0;
    }

    public final int hashCode() {
        return fk2.b(this.B, fk2.b(this.A, fk2.b(this.z, bjb.d((this.x.hashCode() + fk2.b(this.w, fk2.b(this.v, fk2.b(this.u, fk2.b(this.t, fk2.b(this.s, fk2.b(this.r, fk2.b(this.q, fk2.b(this.p, fk2.b(this.o, fk2.b(this.n, fk2.b(this.m, fk2.b(this.l, fk2.b(this.k, fk2.b(this.j, bjb.d(bjb.d(fk2.b(this.g, fk2.b(this.f, bjb.d(fk2.b(this.d, fk2.b(this.c, fk2.b(this.b, this.a.hashCode() * 31, 31), 31), 31), 31, this.e), 31), 31), 31, this.h), 31, this.i), 31), 31), 961), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31)) * 31, 31, this.y), 31), 31), 31);
    }

    public final String toString() {
        String strI = wl2.i(this.e);
        String strI2 = wl2.i(this.h);
        String strI3 = wl2.i(this.i);
        String strK = rma.k(this.y);
        StringBuilder sb = new StringBuilder("GlassRenderParams(coordinates=");
        sb.append(this.a);
        sb.append(", refractionStrength=");
        sb.append(this.b);
        sb.append(", refractionFoldStrength=");
        tb2.z(sb, this.c, ", specularIntensity=", this.d, ", edgeShadow=");
        sb.append(strI);
        sb.append(", depth=");
        sb.append(this.f);
        sb.append(", ambientResponse=");
        sb.append(this.g);
        sb.append(", backgroundColor=");
        sb.append(strI2);
        sb.append(", tint=");
        sb.append(strI3);
        sb.append(", edgeSoftnessPx=");
        sb.append(this.j);
        sb.append(", blurRadiusPx=");
        tb2.z(sb, this.k, ", blurSigmaPx=", this.l, ", progressive=null, refractionHeightPx=");
        tb2.z(sb, this.m, ", chromaticAberrationStrength=", this.n, ", surfaceProfile=");
        tb2.z(sb, this.o, ", chromaticAberrationMode=", this.p, ", contrast=");
        tb2.z(sb, this.q, ", whitePoint=", this.r, ", chromaMultiplier=");
        tb2.z(sb, this.s, ", refractionScalePx=", this.t, ", contentNormalBlend=");
        tb2.z(sb, this.u, ", specularExponent=", this.v, ", fresnelExponent=");
        sb.append(this.w);
        sb.append(", cornerRadii=");
        sb.append(this.x);
        sb.append(", lightPosition=");
        sb.append(strK);
        sb.append(", sampleStepPx=");
        sb.append(this.z);
        sb.append(", refractionDetailIntensity=");
        sb.append(this.A);
        sb.append(", edgeRefractionWidthPx=");
        sb.append(this.B);
        sb.append(", mergedField=null)");
        return sb.toString();
    }
}
