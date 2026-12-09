package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bz5 {
    public final t06 a;
    public final t06 b;
    public final t06 c;

    public bz5(t06 t06Var, t06 t06Var2, t06 t06Var3) {
        this.a = t06Var;
        this.b = t06Var2;
        this.c = t06Var3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bz5)) {
            return false;
        }
        bz5 bz5Var = (bz5) obj;
        return e77.i(this.a, bz5Var.a) && e77.i(this.b, bz5Var.b) && e77.i(this.c, bz5Var.c);
    }

    public final int hashCode() {
        t06 t06Var = this.a;
        int iHashCode = (t06Var == null ? 0 : t06Var.hashCode()) * 31;
        t06 t06Var2 = this.b;
        int iHashCode2 = (iHashCode + (t06Var2 == null ? 0 : t06Var2.hashCode())) * 31;
        t06 t06Var3 = this.c;
        return (iHashCode2 + (t06Var3 != null ? t06Var3.hashCode() : 0)) * 961;
    }

    public final String toString() {
        return "GlassInteractionResponse(lightingIntensity=" + this.a + ", refractionMultiplier=" + this.b + ", whitePointDelta=" + this.c + ", scaleX=null, scaleY=null)";
    }
}
