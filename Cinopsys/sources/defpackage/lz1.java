package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lz1 implements p8a {
    public final nb1 q;
    public final jb1 t;
    public final float u;
    public float v;

    public lz1(nb1 nb1Var, jb1 jb1Var, float f) {
        nb1Var.getClass();
        jb1Var.getClass();
        this.q = nb1Var;
        this.t = jb1Var;
        this.u = f;
        this.v = Float.NaN;
    }

    @Override // defpackage.p8a
    public final long K0(int i, long j, long j2) {
        if (i != 1) {
            return 0L;
        }
        int i2 = (int) (j2 & 4294967295L);
        if (Float.intBitsToFloat(i2) > 0.0f) {
            return a(Float.intBitsToFloat(i2));
        }
        return 0L;
    }

    @Override // defpackage.p8a
    public final Object P0(long j, ja3 ja3Var) {
        if (Float.isNaN(this.v)) {
            return new qxi(0L);
        }
        float f = this.v;
        this.v = Float.NaN;
        float fE = qxi.e(j) / this.u;
        float f2 = 1.0f;
        if (fE >= -300.0f && (fE > 300.0f || f <= 0.5f)) {
            f2 = 0.0f;
        }
        this.q.d(f2);
        return new qxi(j);
    }

    public final long a(float f) {
        boolean zIsNaN = Float.isNaN(this.v);
        nb1 nb1Var = this.q;
        if (zIsNaN) {
            this.v = ((Number) nb1Var.f.d()).floatValue();
        }
        float f2 = this.v;
        float f3 = f / this.u;
        jb1 jb1Var = this.t;
        jb1Var.getClass();
        float f4 = jb1Var.f - jb1Var.g;
        if (f4 > 0.0f) {
            f2 -= f3 / f4;
        }
        float fT = zsk.t(f2, 0.0f, 1.0f);
        this.v = fT;
        i53.A(nb1Var.a, null, null, new mb1(nb1Var, fT, null, (byte) 0), 3);
        return ((long) Float.floatToRawIntBits(f)) & 4294967295L;
    }

    @Override // defpackage.p8a
    public final long c0(int i, long j) {
        float fFloatValue = Float.isNaN(this.v) ? ((Number) this.q.f.d()).floatValue() : this.v;
        if (i != 1) {
            return 0L;
        }
        int i2 = (int) (j & 4294967295L);
        if (Float.intBitsToFloat(i2) >= 0.0f || fFloatValue >= 1.0f) {
            return 0L;
        }
        return a(Float.intBitsToFloat(i2));
    }
}
