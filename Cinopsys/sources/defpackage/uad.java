package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class uad {
    public final tad a;
    public final float b;
    public final long c;
    public final float d;
    public final long e;
    public final long f;
    public final float g;
    public final long h;
    public final float i;
    public final float j;
    public final float k;
    public final float l;
    public final float m;
    public final float n;
    public final float o;
    public final float p;
    public final float q;
    public final float r;
    public final mb3 s;
    public final wl2 t;

    public uad(tad tadVar, float f, long j, float f2, long j2, long j3, float f3, long j4, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, mb3 mb3Var, wl2 wl2Var) {
        this.a = tadVar;
        this.b = f;
        this.c = j;
        this.d = f2;
        this.e = j2;
        this.f = j3;
        this.g = f3;
        this.h = j4;
        this.i = f4;
        this.j = f5;
        this.k = f6;
        this.l = f7;
        this.m = f8;
        this.n = f9;
        this.o = f10;
        this.p = f11;
        this.q = f12;
        this.r = f13;
        this.s = mb3Var;
        this.t = wl2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uad)) {
            return false;
        }
        uad uadVar = (uad) obj;
        return this.a.equals(uadVar.a) && Float.compare(this.b, uadVar.b) == 0 && ili.a(this.c, uadVar.c) && Float.compare(this.d, uadVar.d) == 0 && ili.a(this.e, uadVar.e) && ili.a(this.f, uadVar.f) && Float.compare(this.g, uadVar.g) == 0 && rma.c(this.h, uadVar.h) && Float.compare(this.i, uadVar.i) == 0 && Float.compare(this.j, uadVar.j) == 0 && Float.compare(this.k, uadVar.k) == 0 && Float.compare(this.l, uadVar.l) == 0 && Float.compare(this.m, uadVar.m) == 0 && Float.compare(this.n, uadVar.n) == 0 && Float.compare(this.o, uadVar.o) == 0 && Float.compare(this.p, uadVar.p) == 0 && Float.compare(this.q, uadVar.q) == 0 && Float.compare(this.r, uadVar.r) == 0 && this.s.equals(uadVar.s) && e77.i(this.t, uadVar.t);
    }

    public final int hashCode() {
        int iHashCode = (this.s.hashCode() + fk2.b(this.r, fk2.b(this.q, fk2.b(this.p, fk2.b(this.o, fk2.b(this.n, fk2.b(this.m, fk2.b(this.l, fk2.b(this.k, fk2.b(this.j, fk2.b(this.i, bjb.d(fk2.b(this.g, bjb.d(bjb.d(fk2.b(this.d, bjb.d(fk2.b(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31), 31, this.e), 31, this.f), 31), 31, this.h), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31)) * 961;
        wl2 wl2Var = this.t;
        return iHashCode + (wl2Var == null ? 0 : Long.hashCode(wl2Var.a));
    }

    public final String toString() {
        String strI = wl2.i(this.c);
        String strI2 = wl2.i(this.e);
        String strI3 = wl2.i(this.f);
        String strK = rma.k(this.h);
        StringBuilder sb = new StringBuilder("ResolvedGlassStyle(resolvedOptics=");
        sb.append(this.a);
        sb.append(", specularIntensity=");
        sb.append(this.b);
        sb.append(", edgeShadow=");
        sb.append(strI);
        sb.append(", ambientResponse=");
        sb.append(this.d);
        sb.append(", backgroundColor=");
        tb2.A(sb, strI2, ", tint=", strI3, ", edgeSoftnessPx=");
        sb.append(this.g);
        sb.append(", lightPosition=");
        sb.append(strK);
        sb.append(", chromaticAberrationStrength=");
        tb2.z(sb, this.i, ", surfaceProfile=", this.j, ", chromaticAberrationMode=");
        tb2.z(sb, this.k, ", alpha=", this.l, ", contrast=");
        tb2.z(sb, this.m, ", whitePoint=", this.n, ", chromaMultiplier=");
        tb2.z(sb, this.o, ", contentNormalBlend=", this.p, ", specularExponent=");
        tb2.z(sb, this.q, ", fresnelExponent=", this.r, ", cornerRadii=");
        sb.append(this.s);
        sb.append(", mergedField=null, fallbackBaseColor=");
        sb.append(this.t);
        sb.append(")");
        return sb.toString();
    }
}
