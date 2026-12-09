package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class o86 {
    public static final o86 d = new o86(1.0f, 1.0f, 0);
    public final float a;
    public final float b;
    public final long c;

    public o86(float f, float f2, long j) {
        this.a = f;
        this.b = f2;
        this.c = j;
        if (Math.abs(f) > Float.MAX_VALUE || f <= 0.0f) {
            ds.i("scaleX must be finite and greater than zero");
            throw null;
        }
        if (Math.abs(f2) > Float.MAX_VALUE || f2 <= 0.0f) {
            ds.i("scaleY must be finite and greater than zero");
            throw null;
        }
        if (Math.abs(Float.intBitsToFloat((int) (j >> 32))) > Float.MAX_VALUE || Math.abs(Float.intBitsToFloat((int) (j & 4294967295L))) > Float.MAX_VALUE) {
            ds.i("pivot must be finite");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o86)) {
            return false;
        }
        o86 o86Var = (o86) obj;
        return this.a == o86Var.a && this.b == o86Var.b && rma.c(this.c, o86Var.c);
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + fk2.b(this.b, Float.hashCode(this.a) * 31, 31);
    }
}
