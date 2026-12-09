package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qz5 {
    public final j96 a;
    public final tz5 b;
    public final tad c;
    public final float d;
    public final float e;
    public final float f;
    public final long g;
    public final float h;
    public final float i;
    public final float j;
    public final float k;
    public final float l;
    public final float m;
    public final float n;
    public final float o;
    public final float p;
    public final um q;
    public final eh7 r;
    public final float s;

    public qz5(j96 j96Var, tz5 tz5Var, tad tadVar, float f, float f2, float f3, long j, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, um umVar, eh7 eh7Var, float f13) {
        tz5Var.getClass();
        this.a = j96Var;
        this.b = tz5Var;
        this.c = tadVar;
        this.d = f;
        this.e = f2;
        this.f = f3;
        this.g = j;
        this.h = f4;
        this.i = f5;
        this.j = f6;
        this.k = f7;
        this.l = f8;
        this.m = f9;
        this.n = f10;
        this.o = f11;
        this.p = f12;
        this.q = umVar;
        this.r = eh7Var;
        this.s = f13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qz5)) {
            return false;
        }
        qz5 qz5Var = (qz5) obj;
        return this.a.equals(qz5Var.a) && e77.i(this.b, qz5Var.b) && this.c.equals(qz5Var.c) && Float.compare(this.d, qz5Var.d) == 0 && Float.compare(this.e, qz5Var.e) == 0 && Float.compare(this.f, qz5Var.f) == 0 && ili.a(this.g, qz5Var.g) && Float.compare(this.h, qz5Var.h) == 0 && Float.compare(this.i, qz5Var.i) == 0 && Float.compare(this.j, qz5Var.j) == 0 && Float.compare(this.k, qz5Var.k) == 0 && Float.compare(this.l, qz5Var.l) == 0 && Float.compare(this.m, qz5Var.m) == 0 && Float.compare(this.n, qz5Var.n) == 0 && Float.compare(this.o, qz5Var.o) == 0 && Float.compare(this.p, qz5Var.p) == 0 && this.q.equals(qz5Var.q) && this.r == qz5Var.r && Float.compare(this.s, qz5Var.s) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.s) + ((this.r.hashCode() + ((this.q.hashCode() + fk2.b(this.p, fk2.b(this.o, fk2.b(this.n, fk2.b(this.m, fk2.b(this.l, fk2.b(this.k, fk2.b(this.j, fk2.b(this.i, fk2.b(this.h, bjb.d(fk2.b(this.f, fk2.b(this.e, fk2.b(this.d, (this.c.hashCode() + ((this.b.hashCode() + (((((this.a.hashCode() * 31) + 1231) * 31) + 1056964608) * 31)) * 31)) * 31, 31), 31), 31), 31, this.g), 31), 31), 31), 31), 31), 31), 31), 31), 31)) * 31)) * 31);
    }

    public final String toString() {
        String strI = wl2.i(this.g);
        StringBuilder sb = new StringBuilder("GlassMergeKey(input=");
        sb.append(this.a);
        sb.append(", expandLayerBounds=true, qualityFraction=0.5, optics=");
        sb.append(this.b);
        sb.append(", resolvedOptics=");
        sb.append(this.c);
        sb.append(", surfaceProfile=");
        sb.append(this.d);
        sb.append(", specularIntensity=");
        tb2.z(sb, this.e, ", specularExponent=", this.f, ", edgeShadow=");
        sb.append(strI);
        sb.append(", edgeSoftnessPx=");
        sb.append(this.h);
        sb.append(", ambientResponse=");
        tb2.z(sb, this.i, ", chromaticAberrationStrength=", this.j, ", chromaticAberrationMode=");
        tb2.z(sb, this.k, ", contrast=", this.l, ", whitePoint=");
        tb2.z(sb, this.m, ", chromaMultiplier=", this.n, ", contentNormalBlend=");
        tb2.z(sb, this.o, ", fresnelExponent=", this.p, ", lightAlignment=");
        sb.append(this.q);
        sb.append(", layoutDirection=");
        sb.append(this.r);
        sb.append(", alpha=");
        return bvc.k(sb, this.s, ")");
    }
}
