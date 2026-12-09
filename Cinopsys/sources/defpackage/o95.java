package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class o95 {
    public final float a;
    public final float b;

    public o95(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o95)) {
            return false;
        }
        o95 o95Var = (o95) obj;
        return Float.compare(this.a, o95Var.a) == 0 && Float.compare(this.b, o95Var.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return lra.o("FestiveRing(radiusDp=", this.a, ", alpha=", this.b, ")");
    }
}
