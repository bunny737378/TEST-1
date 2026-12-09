package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class rg1 implements um {
    public final float a;
    public final float b;

    public rg1(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    @Override // defpackage.um
    public final long a(long j, long j2, eh7 eh7Var) {
        float f = (((int) (j2 >> 32)) - ((int) (j >> 32))) / 2.0f;
        float f2 = (((int) (j2 & 4294967295L)) - ((int) (j & 4294967295L))) / 2.0f;
        eh7 eh7Var2 = eh7.q;
        float f3 = this.a;
        if (eh7Var != eh7Var2) {
            f3 *= -1.0f;
        }
        return (((long) Math.round((f3 + 1.0f) * f)) << 32) | (((long) Math.round((1.0f + this.b) * f2)) & 4294967295L);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rg1)) {
            return false;
        }
        rg1 rg1Var = (rg1) obj;
        return Float.compare(this.a, rg1Var.a) == 0 && Float.compare(this.b, rg1Var.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return lra.o("BiasAlignment(horizontalBias=", this.a, ", verticalBias=", this.b, ")");
    }
}
