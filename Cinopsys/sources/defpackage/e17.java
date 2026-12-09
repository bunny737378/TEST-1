package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class e17 {
    public final ew a;
    public final float b;
    public final float c;
    public final long d;
    public final float e;

    public e17(float[] fArr, int i, w81 w81Var) {
        fArr.getClass();
        w81Var.getClass();
        float[] fArr2 = w71.a;
        float f = i / 2.0f;
        float f2 = 0.97f * f;
        ew ewVarS = d77.s(fArr, ((0.78f * f2) * 0.88f) / 100.0f);
        b1d b1dVarH = ewVarS.h();
        ewVarS.o((((long) Float.floatToRawIntBits(f - Float.intBitsToFloat((int) (b1dVarH.d() >> 32)))) << 32) | (((long) Float.floatToRawIntBits((f - (0.07f * f2)) - Float.intBitsToFloat((int) (b1dVarH.d() & 4294967295L)))) & 4294967295L));
        this.a = ewVarS;
        float fMax = Math.max(0.5f, f2 / 80.0f);
        float[] fArr3 = shg.h;
        this.b = fArr3[0] * fMax;
        this.c = fArr3[1] * fMax;
        this.d = o7g.g0(w81Var) << 32;
        this.e = w81Var == w81.B ? 0.55f : 1.0f;
    }
}
