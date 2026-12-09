package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class z04 implements w04 {
    public final float q;
    public final float t;

    public z04(float f, float f2) {
        this.q = f;
        this.t = f2;
    }

    @Override // defpackage.w04
    public final float b() {
        return this.q;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z04)) {
            return false;
        }
        z04 z04Var = (z04) obj;
        return Float.compare(this.q, z04Var.q) == 0 && Float.compare(this.t, z04Var.t) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.t) + (Float.hashCode(this.q) * 31);
    }

    @Override // defpackage.w04
    public final float r0() {
        return this.t;
    }

    public final String toString() {
        return lra.o("DensityImpl(density=", this.q, ", fontScale=", this.t, ")");
    }
}
