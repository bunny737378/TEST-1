package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z93 implements qnb {
    public final et5 q;

    public /* synthetic */ z93(et5 et5Var) {
        this.q = et5Var;
    }

    public static float b(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    public final Object a(long j) {
        return Float.valueOf(b(j));
    }

    public final long c(Object obj) {
        return Float.floatToRawIntBits(((Number) obj).floatValue());
    }

    @Override // defpackage.qnb
    public final long d(long j, long j2, w47 w47Var, eh7 eh7Var) {
        long j3 = ((r47) this.q.b()).a;
        return (((long) yy1.F(w47Var.a + ((int) (j3 >> 32)), (int) (j2 >> 32), (int) (j >> 32), eh7Var == eh7.q)) << 32) | (((long) yy1.F(w47Var.b + ((int) (j3 & 4294967295L)), (int) (j2 & 4294967295L), (int) (j & 4294967295L), true)) & 4294967295L);
    }

    public final boolean e(long j) {
        return Math.abs(b(j)) < 0.5f;
    }

    public final long f(long j, long j2) {
        return Float.floatToRawIntBits(b(j) - b(j2));
    }

    public final c30 g() {
        return leg.G(0.0f, 0.0f, 30);
    }

    public final long h(long j) {
        return Float.floatToRawIntBits(Math.signum(b(j)));
    }

    public final long i(long j, long j2) {
        return Float.floatToRawIntBits(b(j2) + b(j));
    }

    public final float j(long j) {
        return Math.abs(b(j));
    }

    public final long k(float f, long j) {
        return Float.floatToRawIntBits(b(j) * f);
    }

    public final long l(long j) {
        float fB = b(j);
        return ((Boolean) this.q.b()).booleanValue() ? ((long) Float.floatToRawIntBits(fB)) & 4294967295L : ((long) Float.floatToRawIntBits(fB)) << 32;
    }

    public final long m(long j) {
        boolean zBooleanValue = ((Boolean) this.q.b()).booleanValue();
        int i = (int) (4294967295L & j);
        int i2 = (int) (j >> 32);
        float fIntBitsToFloat = 0.0f;
        if (Math.abs(Float.intBitsToFloat(i)) >= Math.abs(Float.intBitsToFloat(i2))) {
            if (zBooleanValue) {
                fIntBitsToFloat = Float.intBitsToFloat(i);
            }
        } else if (!zBooleanValue) {
            fIntBitsToFloat = Float.intBitsToFloat(i2);
        }
        return Float.floatToRawIntBits(fIntBitsToFloat);
    }
}
