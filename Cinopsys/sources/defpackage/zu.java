package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zu {
    public final float a;
    public final float b;

    public zu(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zu)) {
            return false;
        }
        zu zuVar = (zu) obj;
        return Float.compare(this.a, zuVar.a) == 0 && Float.compare(this.b, zuVar.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return lra.o("FlingResult(distanceCoefficient=", this.a, ", velocityCoefficient=", this.b, ")");
    }
}
