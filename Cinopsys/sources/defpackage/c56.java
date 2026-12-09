package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class c56 {
    public final float a;
    public final float b;

    public c56(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c56)) {
            return false;
        }
        c56 c56Var = (c56) obj;
        return Float.compare(this.a, c56Var.a) == 0 && Float.compare(this.b, c56Var.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return lra.o("GradientSlot(hueOffset=", this.a, ", lightness=", this.b, ")");
    }
}
