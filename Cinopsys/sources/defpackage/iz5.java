package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class iz5 {
    public final boolean a;
    public final boolean b;
    public final float c;

    public iz5(float f, boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iz5)) {
            return false;
        }
        iz5 iz5Var = (iz5) obj;
        return this.a == iz5Var.a && this.b == iz5Var.b && Float.compare(this.c, iz5Var.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + tb2.d(Boolean.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return bvc.k(bvc.o("GlassInteractionTopology(hasOptics=", this.a, ", hasLighting=", this.b, ", maxRefractionMultiplier="), this.c, ")");
    }
}
