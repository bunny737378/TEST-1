package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class vz5 {
    public final p06 a;
    public final jz5 b;
    public final iz5 c;
    public final long d;
    public final w06 e;
    public final float f;
    public final a57 g;
    public final hy5 h;
    public final sz5 i;
    public final i06 j;
    public final z06 k;

    public vz5(p06 p06Var, jz5 jz5Var, iz5 iz5Var, long j, w06 w06Var, float f, a57 a57Var, hy5 hy5Var, sz5 sz5Var, i06 i06Var, z06 z06Var) {
        jz5Var.getClass();
        this.a = p06Var;
        this.b = jz5Var;
        this.c = iz5Var;
        this.d = j;
        this.e = w06Var;
        this.f = f;
        this.g = a57Var;
        this.h = hy5Var;
        this.i = sz5Var;
        this.j = i06Var;
        this.k = z06Var;
    }

    public static vz5 a(vz5 vz5Var, w06 w06Var, int i) {
        p06 p06Var = vz5Var.a;
        jz5 jz5Var = vz5Var.b;
        iz5 iz5Var = vz5Var.c;
        long j = vz5Var.d;
        float f = vz5Var.f;
        a57 a57Var = (i & 64) != 0 ? vz5Var.g : null;
        hy5 hy5Var = vz5Var.h;
        sz5 sz5Var = vz5Var.i;
        i06 i06Var = vz5Var.j;
        z06 z06Var = vz5Var.k;
        jz5Var.getClass();
        w06Var.getClass();
        return new vz5(p06Var, jz5Var, iz5Var, j, w06Var, f, a57Var, hy5Var, sz5Var, i06Var, z06Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vz5)) {
            return false;
        }
        vz5 vz5Var = (vz5) obj;
        return this.a.equals(vz5Var.a) && e77.i(this.b, vz5Var.b) && this.c.equals(vz5Var.c) && a57.b(this.d, vz5Var.d) && this.e.equals(vz5Var.e) && Float.compare(this.f, vz5Var.f) == 0 && e77.i(this.g, vz5Var.g) && e77.i(this.h, vz5Var.h) && this.i.equals(vz5Var.i) && e77.i(this.j, vz5Var.j) && e77.i(this.k, vz5Var.k);
    }

    public final int hashCode() {
        int iB = fk2.b(this.f, (this.e.hashCode() + bjb.d((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31, this.d)) * 31, 31);
        a57 a57Var = this.g;
        int iHashCode = (iB + (a57Var == null ? 0 : Long.hashCode(a57Var.a))) * 31;
        hy5 hy5Var = this.h;
        int iHashCode2 = (this.i.hashCode() + ((iHashCode + (hy5Var == null ? 0 : hy5Var.hashCode())) * 31)) * 31;
        i06 i06Var = this.j;
        int iHashCode3 = (iHashCode2 + (i06Var == null ? 0 : i06Var.hashCode())) * 31;
        z06 z06Var = this.k;
        return iHashCode3 + (z06Var != null ? z06Var.hashCode() : 0);
    }

    public final String toString() {
        return "GlassPreparedRender(params=" + this.a + ", interactionUniforms=" + this.b + ", interactionTopology=" + this.c + ", interactionPatchSize=" + a57.c(this.d) + ", plan=" + this.e + ", alpha=" + this.f + ", groupCompositeSize=" + this.g + ", blurKey=" + this.h + ", opticalKey=" + this.i + ", refractionDetailKey=" + this.j + ", rimKey=" + this.k + ")";
    }
}
