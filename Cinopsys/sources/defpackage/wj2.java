package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wj2 implements p8a {
    public static final pq6 u = new pq6(new nz(25), new v52(9), 29);
    public float q;
    public final b4b t = new b4b(0.0f);

    @Override // defpackage.p8a
    public final long K0(int i, long j, long j2) {
        int i2 = (int) (j2 & 4294967295L);
        if (Float.intBitsToFloat(i2) <= 0.0f) {
            return 0L;
        }
        b4b b4bVar = this.t;
        float fIntBitsToFloat = Float.intBitsToFloat(i2) + b4bVar.h();
        float f = fIntBitsToFloat <= 0.0f ? fIntBitsToFloat : 0.0f;
        float fH = f - b4bVar.h();
        b4bVar.i(f);
        return ((long) Float.floatToRawIntBits(fH)) & 4294967295L;
    }

    public final float a() {
        if (this.q > 0.0f) {
            return zsk.t((-this.t.h()) / this.q, 0.0f, 1.0f);
        }
        return 0.0f;
    }

    @Override // defpackage.p8a
    public final long c0(int i, long j) {
        int i2 = (int) (j & 4294967295L);
        if (Float.intBitsToFloat(i2) >= 0.0f) {
            return 0L;
        }
        b4b b4bVar = this.t;
        float fIntBitsToFloat = Float.intBitsToFloat(i2) + b4bVar.h();
        float f = -this.q;
        if (fIntBitsToFloat < f) {
            fIntBitsToFloat = f;
        }
        float fH = fIntBitsToFloat - b4bVar.h();
        b4bVar.i(fIntBitsToFloat);
        return ((long) Float.floatToRawIntBits(fH)) & 4294967295L;
    }
}
