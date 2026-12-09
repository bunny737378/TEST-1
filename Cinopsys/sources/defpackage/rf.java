package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rf implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ et5 t;
    public final /* synthetic */ long u;
    public final /* synthetic */ long v;

    public /* synthetic */ rf(et5 et5Var, long j, long j2, byte b) {
        this.q = b;
        this.t = et5Var;
        this.u = j;
        this.v = j2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        ph4 ph4Var;
        float f;
        ph4 ph4Var2;
        byte b = this.q;
        woi woiVar = woi.a;
        long j = this.v;
        long j2 = this.u;
        et5 et5Var = this.t;
        switch (b) {
            case 0:
                ph4 ph4Var3 = (ph4) obj;
                ph4Var3.getClass();
                float fFloatValue = ((Number) et5Var.b()).floatValue();
                long jG = rn3.g(((wl2.h(j) - wl2.h(j2)) * fFloatValue) + wl2.h(j2), ((wl2.g(j) - wl2.g(j2)) * fFloatValue) + wl2.g(j2), ((wl2.e(j) - wl2.e(j2)) * fFloatValue) + wl2.e(j2), null, 24);
                float fIntBitsToFloat = Float.intBitsToFloat((int) (ph4Var3.i() & 4294967295L)) / 2.0f;
                ph4.H(ph4Var3, jG, 0L, 0L, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), null, 0.0f, 246);
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (ph4Var3.i() >> 32)) - Float.intBitsToFloat((int) (ph4Var3.i() & 4294967295L));
                ph4.X0(ph4Var3, -4294967296L, (Float.intBitsToFloat((int) (ph4Var3.i() & 4294967295L)) / 2.0f) - ph4Var3.y0(2.0f), (((long) Float.floatToRawIntBits((nl4.e.b(fFloatValue) * fIntBitsToFloat2) + (Float.intBitsToFloat((int) (ph4Var3.i() & 4294967295L)) / 2.0f))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (ph4Var3.i() & 4294967295L)) / 2.0f)) & 4294967295L), 0.0f, null, 0, 120);
                break;
            case 1:
                ph4 ph4Var4 = (ph4) obj;
                ph4Var4.getClass();
                float fK = r01.k(((Number) et5Var.b()).floatValue());
                float fH = r01.h(((Number) et5Var.b()).floatValue());
                float fB = ee6.b(fH, 0.08f, 0.22000001f, 0.0f, 1.0f);
                if (fB > 0.0f) {
                    float fY0 = ph4Var4.y0(6.0f) + (ph4Var4.y0(40.0f) / 2.0f);
                    float fIntBitsToFloat3 = Float.intBitsToFloat((int) (ph4Var4.Q0() >> 32)) - fY0;
                    float fIntBitsToFloat4 = Float.intBitsToFloat((int) (ph4Var4.Q0() & 4294967295L)) - fY0;
                    f = 1.0f;
                    float f2 = fY0 * 2.0f;
                    ph4.V(ph4Var4, wl2.c(ee6.b(0.35000002f, fH, 0.05f, 0.0f, 1.0f), j2), -90.0f, fB * 360.0f, (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat4)) & 4294967295L), (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), 0.0f, new gdg(ph4Var4.y0(2.5f), 0.0f, 1, 0, null, 26), 832);
                    ph4Var = ph4Var4;
                } else {
                    ph4Var = ph4Var4;
                    f = 1.0f;
                }
                int i = 0;
                while (i < 2) {
                    float fM = r01.m(i, fK);
                    if (fM <= 0 || fM >= f) {
                        ph4Var2 = ph4Var;
                    } else {
                        ph4Var2 = ph4Var;
                        ph4.X0(ph4Var2, wl2.c((f - fM) * 0.45f, j), (ph4Var.y0(14.0f) * fM) + (ph4Var.y0(40.0f) / 2.0f), 0L, 0.0f, new gdg(ph4Var.y0(2.0f), 0.0f, 0, 0, null, 30), 0, 108);
                    }
                    i++;
                    ph4Var = ph4Var2;
                }
                break;
            default:
                ph4 ph4Var5 = (ph4) obj;
                ph4Var5.getClass();
                float fT = zsk.t(((Number) et5Var.b()).floatValue(), 0.0f, 1.0f);
                float f3 = 1.0f - fT;
                float fY1 = ph4Var5.y0(8.0f) * f3;
                float fY2 = ph4Var5.y0(8.0f) * f3;
                float fY3 = ph4Var5.y0(8.0f) * f3;
                float fY4 = ph4Var5.y0(24.0f) - fY1;
                float fY5 = ph4Var5.y0(16.0f) * f3;
                float fB2 = ee6.b(fT, 0.5f, 0.5f, 0.0f, 1.0f);
                ew ewVarA = hw.a();
                ew.d(ewVarA, new ghd(fY1, fY2, Float.intBitsToFloat((int) (ph4Var5.i() >> 32)) - fY1, Float.intBitsToFloat((int) (ph4Var5.i() & 4294967295L)) - fY3, (((long) Float.floatToRawIntBits(fY4)) << 32) | (((long) Float.floatToRawIntBits(fY4)) & 4294967295L), (((long) Float.floatToRawIntBits(fY4)) << 32) | (((long) Float.floatToRawIntBits(fY4)) & 4294967295L), (((long) Float.floatToRawIntBits(fY5)) << 32) | (((long) Float.floatToRawIntBits(fY5)) & 4294967295L), (((long) Float.floatToRawIntBits(fY5)) << 32) | (((long) Float.floatToRawIntBits(fY5)) & 4294967295L)));
                ph4.d1(ph4Var5, ewVarA, rn3.G(j2, j, fB2), 0.0f, null, 60);
                break;
        }
        return woiVar;
    }
}
