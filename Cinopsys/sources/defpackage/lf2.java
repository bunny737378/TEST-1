package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lf2 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ long t;
    public final /* synthetic */ et5 u;

    public /* synthetic */ lf2(long j, et5 et5Var, byte b) {
        this.q = b;
        this.t = j;
        this.u = et5Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        long j = this.t;
        woi woiVar = woi.a;
        et5 et5Var = this.u;
        switch (b) {
            case 0:
                ph4 ph4Var = (ph4) obj;
                ph4Var.getClass();
                ph4.H0(ph4Var, this.t, 0L, 0L, ((Number) et5Var.b()).floatValue(), null, 0, 118);
                break;
            case 1:
                ph4.H0((ph4) obj, this.t, 0L, 0L, zsk.t(((Number) et5Var.b()).floatValue(), 0.0f, 1.0f), null, 0, 118);
                break;
            case 2:
                ph4 ph4Var2 = (ph4) obj;
                ph4Var2.getClass();
                float fFloatValue = ((Number) et5Var.b()).floatValue();
                if (fFloatValue > 0.0f && fFloatValue < 1.0f) {
                    float fY0 = ph4Var2.y0(7.0f) * fFloatValue;
                    long jC = wl2.c((1.0f - fFloatValue) * 0.8f, j);
                    float f = -fY0;
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L);
                    float f2 = fY0 * 2.0f;
                    long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (ph4Var2.i() >> 32)) + f2)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (ph4Var2.i() & 4294967295L)) + f2)) & 4294967295L);
                    float fIntBitsToFloat = (Float.intBitsToFloat((int) (ph4Var2.i() >> 32)) + f2) / 2.0f;
                    ph4.H(ph4Var2, jC, jFloatToRawIntBits, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), new gdg(ph4Var2.y0(1.5f), 0.0f, 0, 0, null, 30), 0.0f, 224);
                }
                break;
            default:
                ph4 ph4Var3 = (ph4) obj;
                ph4Var3.getClass();
                float fFloatValue2 = ((Number) et5Var.b()).floatValue();
                ph4Var3.t0(wl2.c(ee6.b(fFloatValue2, 600.0f, 600.0f, 0.0f, 1.0f) * 0.35f * (1.0f - zsk.t((fFloatValue2 - 3000.0f) / 1000.0f, 0.0f, 1.0f)), j), ph4.m0(ph4Var3.i(), 0L), new gdg(ph4Var3.y0(1.0f), 0.0f, 0, 0, u6e.x(new float[]{ph4Var3.y0(2.0f), ph4Var3.y0(6.0f)}), 14));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ lf2(et5 et5Var, long j, byte b) {
        this.q = b;
        this.u = et5Var;
        this.t = j;
    }
}
