package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class a14 implements w04 {
    public final float q;
    public final float t;
    public final zn5 u;

    public a14(float f, float f2, zn5 zn5Var) {
        this.q = f;
        this.t = f2;
        this.u = zn5Var;
    }

    @Override // defpackage.w04
    public final float N(long j) {
        if (f6h.a(e6h.b(j), 4294967296L)) {
            return this.u.b(e6h.c(j));
        }
        ds.r("Only Sp can convert to Px");
        return 0.0f;
    }

    @Override // defpackage.w04
    public final float b() {
        return this.q;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a14)) {
            return false;
        }
        a14 a14Var = (a14) obj;
        return Float.compare(this.q, a14Var.q) == 0 && Float.compare(this.t, a14Var.t) == 0 && this.u.equals(a14Var.u);
    }

    public final int hashCode() {
        return this.u.hashCode() + fk2.b(this.t, Float.hashCode(this.q) * 31, 31);
    }

    @Override // defpackage.w04
    public final float r0() {
        return this.t;
    }

    public final String toString() {
        StringBuilder sbT = cg5.t("DensityWithConverter(density=", this.q, ", fontScale=", this.t, ", converter=");
        sbT.append(this.u);
        sbT.append(")");
        return sbT.toString();
    }

    @Override // defpackage.w04
    public final long y(float f) {
        return qt.M(this.u.a(f), 4294967296L);
    }
}
