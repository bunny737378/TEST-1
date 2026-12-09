package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class r16 {
    public jhd a;
    public tz5 b;
    public float c;
    public long d;
    public float e;
    public long f;
    public long g;
    public float h;
    public um i;
    public float j;
    public hjg k;
    public wa2 l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public bz5 t;
    public float u;
    public id5 v;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r16)) {
            return false;
        }
        r16 r16Var = (r16) obj;
        return e77.i(this.a, r16Var.a) && e77.i(this.b, r16Var.b) && Float.compare(this.c, r16Var.c) == 0 && ili.a(this.d, r16Var.d) && Float.compare(this.e, r16Var.e) == 0 && ili.a(this.f, r16Var.f) && ili.a(this.g, r16Var.g) && cf4.c(this.h, r16Var.h) && this.i.equals(r16Var.i) && Float.compare(this.j, r16Var.j) == 0 && this.k == r16Var.k && this.l == r16Var.l && Float.compare(this.m, r16Var.m) == 0 && Float.compare(this.n, r16Var.n) == 0 && Float.compare(this.o, r16Var.o) == 0 && Float.compare(this.p, r16Var.p) == 0 && Float.compare(this.q, r16Var.q) == 0 && Float.compare(this.r, r16Var.r) == 0 && Float.compare(this.s, r16Var.s) == 0 && e77.i(this.t, r16Var.t) && Float.compare(this.u, r16Var.u) == 0 && this.v.equals(r16Var.v);
    }

    public final int hashCode() {
        int iB = fk2.b(this.s, fk2.b(this.r, fk2.b(this.q, fk2.b(this.p, fk2.b(this.o, fk2.b(this.n, fk2.b(this.m, (this.l.hashCode() + ((this.k.hashCode() + fk2.b(this.j, (this.i.hashCode() + fk2.b(this.h, bjb.d(bjb.d(fk2.b(this.e, bjb.d(fk2.b(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31), 31, this.d), 31), 31, this.f), 31, this.g), 31)) * 31, 31)) * 31)) * 31, 31), 31), 31), 31), 31), 31), 29791);
        bz5 bz5Var = this.t;
        return this.v.hashCode() + fk2.b(this.u, (iB + (bz5Var == null ? 0 : bz5Var.hashCode())) * 31, 31);
    }

    public final String toString() {
        jhd jhdVar = this.a;
        tz5 tz5Var = this.b;
        float f = this.c;
        String strI = wl2.i(this.d);
        float f2 = this.e;
        String strI2 = wl2.i(this.f);
        String strI3 = wl2.i(this.g);
        String strD = cf4.d(this.h);
        um umVar = this.i;
        float f3 = this.j;
        hjg hjgVar = this.k;
        wa2 wa2Var = this.l;
        float f4 = this.m;
        float f5 = this.n;
        float f6 = this.o;
        float f7 = this.p;
        float f8 = this.q;
        float f9 = this.r;
        float f10 = this.s;
        bz5 bz5Var = this.t;
        float f11 = this.u;
        id5 id5Var = this.v;
        StringBuilder sb = new StringBuilder("GlassStyleValues(shape=");
        sb.append(jhdVar);
        sb.append(", optics=");
        sb.append(tz5Var);
        sb.append(", specularIntensity=");
        sb.append(f);
        sb.append(", edgeShadow=");
        sb.append(strI);
        sb.append(", ambientResponse=");
        sb.append(f2);
        sb.append(", backgroundColor=");
        sb.append(strI2);
        sb.append(", tint=");
        tb2.A(sb, strI3, ", edgeSoftness=", strD, ", lightPosition=");
        sb.append(umVar);
        sb.append(", chromaticAberrationStrength=");
        sb.append(f3);
        sb.append(", surfaceProfile=");
        sb.append(hjgVar);
        sb.append(", chromaticAberrationMode=");
        sb.append(wa2Var);
        sb.append(", alpha=");
        tb2.z(sb, f4, ", contrast=", f5, ", whitePoint=");
        tb2.z(sb, f6, ", chromaMultiplier=", f7, ", contentNormalBlend=");
        tb2.z(sb, f8, ", specularExponent=", f9, ", fresnelExponent=");
        sb.append(f10);
        sb.append(", hoveredInteraction=null, focusedInteraction=null, pressedInteraction=");
        sb.append(bz5Var);
        sb.append(", interactionLightRadiusFraction=");
        sb.append(f11);
        sb.append(", interactionPositionAnimationSpec=");
        sb.append(id5Var);
        sb.append(")");
        return sb.toString();
    }
}
