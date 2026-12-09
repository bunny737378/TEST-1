package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class oy5 {
    public final hy5 a;
    public final float b;
    public final sz5 c;
    public final i06 d;
    public final jz5 e;
    public final wl2 f;

    public oy5(hy5 hy5Var, float f, sz5 sz5Var, i06 i06Var, jz5 jz5Var, wl2 wl2Var) {
        this.a = hy5Var;
        this.b = f;
        this.c = sz5Var;
        this.d = i06Var;
        this.e = jz5Var;
        this.f = wl2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oy5)) {
            return false;
        }
        oy5 oy5Var = (oy5) obj;
        return e77.i(this.a, oy5Var.a) && Float.compare(this.b, oy5Var.b) == 0 && this.c.equals(oy5Var.c) && e77.i(this.d, oy5Var.d) && e77.i(this.e, oy5Var.e) && e77.i(this.f, oy5Var.f);
    }

    public final int hashCode() {
        hy5 hy5Var = this.a;
        int iHashCode = (this.c.hashCode() + fk2.b(this.b, (hy5Var == null ? 0 : hy5Var.hashCode()) * 31, 31)) * 31;
        i06 i06Var = this.d;
        int iHashCode2 = (iHashCode + (i06Var == null ? 0 : i06Var.hashCode())) * 31;
        jz5 jz5Var = this.e;
        int iHashCode3 = (iHashCode2 + (jz5Var == null ? 0 : jz5Var.hashCode())) * 31;
        wl2 wl2Var = this.f;
        return (iHashCode3 + (wl2Var != null ? Long.hashCode(wl2Var.a) : 0)) * 31;
    }

    public final String toString() {
        return "GlassFusedEffectKey(blur=" + this.a + ", depth=" + this.b + ", optical=" + this.c + ", detail=" + this.d + ", interaction=" + this.e + ", backdropBackground=" + this.f + ", backdropMergedBackground=null)";
    }
}
