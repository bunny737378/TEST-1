package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class z06 {
    public final jy5 a;
    public final float b;
    public final long c;
    public final float d;
    public final float e;
    public final mb3 f;
    public final long g;
    public final float h;

    public z06(jy5 jy5Var, float f, long j, float f2, float f3, mb3 mb3Var, long j2, float f4) {
        this.a = jy5Var;
        this.b = f;
        this.c = j;
        this.d = f2;
        this.e = f3;
        this.f = mb3Var;
        this.g = j2;
        this.h = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z06)) {
            return false;
        }
        z06 z06Var = (z06) obj;
        return this.a.equals(z06Var.a) && Float.compare(this.b, z06Var.b) == 0 && ili.a(this.c, z06Var.c) && Float.compare(this.d, z06Var.d) == 0 && Float.compare(this.e, z06Var.e) == 0 && this.f.equals(z06Var.f) && rma.c(this.g, z06Var.g) && Float.compare(this.h, z06Var.h) == 0;
    }

    public final int hashCode() {
        return fk2.b(this.h, bjb.d((this.f.hashCode() + fk2.b(this.e, fk2.b(this.d, bjb.d(fk2.b(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31), 31)) * 31, 31, this.g), 31);
    }

    public final String toString() {
        return "GlassRimEffectKey(coordinates=" + this.a + ", specularIntensity=" + this.b + ", edgeShadow=" + wl2.i(this.c) + ", specularExponent=" + this.d + ", edgeSoftnessPx=" + this.e + ", cornerRadii=" + this.f + ", lightPosition=" + rma.k(this.g) + ", sampleStepPx=" + this.h + ", mergedField=null)";
    }
}
