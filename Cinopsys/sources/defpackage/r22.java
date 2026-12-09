package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r22 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ float t;
    public final /* synthetic */ float u;

    public /* synthetic */ r22(float f, float f2, byte b) {
        this.q = b;
        this.t = f;
        this.u = f2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        float f = 5.0f;
        int i = 0;
        woi woiVar = woi.a;
        float f2 = this.u;
        float f3 = this.t;
        switch (b) {
            case 0:
                god godVar = (god) obj;
                godVar.getClass();
                float[] fArr = {38.5f, 61.5f};
                while (i < 2) {
                    float f4 = fArr[i];
                    float f5 = f3 - (f2 * 2.0f);
                    float f6 = 0.7f + f5;
                    godVar.e(f4 - 4.3f, f6);
                    godVar.h(f4, f5 - 0.9f, 4.3f + f4, f6);
                    i++;
                }
                return woiVar;
            case 1:
                god godVar2 = (god) obj;
                godVar2.getClass();
                godVar2.e(27.0f, 37.0f);
                godVar2.b(19.0f, 35.0f + f3, 11.0f, 40.0f - f2, 1.0f, 37.0f + f3);
                float f7 = 43.0f + f2;
                godVar2.d(3.0f, f7);
                godVar2.b(12.0f, 46.0f - f3, 19.0f, 41.0f + f2, 27.0f, 42.0f);
                godVar2.m();
                godVar2.e(27.0f, 41.0f);
                godVar2.b(20.0f, f7, 14.0f, 49.0f - f3, 5.0f, 51.0f + f2);
                godVar2.d(9.0f, 55.0f + f3);
                godVar2.b(16.0f, 52.0f - f2, 21.0f, 47.0f + f3, 28.0f, 45.0f);
                godVar2.m();
                return woiVar;
            case 2:
                god godVar3 = (god) obj;
                godVar3.getClass();
                while (i < 3) {
                    float f8 = i;
                    float fU = (((k2g.U(f3, 0.3f * f8, 2) * 30.0f) + (120.0f * f8)) * 3.1415927f) / 180.0f;
                    float fU2 = k2g.U(f3, f8 * 0.21f, 6) * 1.6f;
                    double d = fU;
                    float f9 = f;
                    godVar3.e(b3.b((float) Math.cos(d), f2, 0.9f, 50.0f), b3.b((float) Math.sin(d), f2, 0.9f, 85.0f));
                    double d2 = fU + 0.25f;
                    float f10 = f2 + 3.0f;
                    godVar3.d((((float) Math.cos(d2)) * f10) + 50.0f + fU2, (((float) Math.sin(d2)) * f10) + 85.0f);
                    double d3 = fU - 0.1f;
                    float f11 = f2 + f9;
                    godVar3.d((((float) Math.cos(d3)) * f11) + 50.0f, (((float) Math.sin(d3)) * f11) + 85.0f + fU2);
                    double d4 = fU + 0.2f;
                    float f12 = 7.5f + f2;
                    godVar3.d((((float) Math.cos(d4)) * f12) + 50.0f, (((float) Math.sin(d4)) * f12) + 85.0f);
                    i++;
                    f = f9;
                }
                return woiVar;
            case 3:
                god godVar4 = (god) obj;
                godVar4.getClass();
                godVar4.f(f3, f2, 5.0f, 5.0f);
                return woiVar;
            case 4:
                god godVar5 = (god) obj;
                godVar5.getClass();
                godVar5.i(new float[]{50.0f, 12.0f, 74.0f, 19.0f, 82.0f, 41.0f, 86.0f + f3, 63.0f, 85.0f + f2, 81.0f, 78.0f, 92.0f, 22.0f, 92.0f, 15.0f - f2, 81.0f, 14.0f - f3, 63.0f, 18.0f, 41.0f, 26.0f, 19.0f}, true, 0.9f);
                return woiVar;
            case 5:
                god godVar6 = (god) obj;
                godVar6.getClass();
                godVar6.e(80.0f, 73.0f);
                godVar6.h(81.0f, 67.0f, f3 - 1.5f, f2 + 1.5f);
                return woiVar;
            case 6:
                god godVar7 = (god) obj;
                godVar7.getClass();
                godVar7.e(80.0f, 73.0f);
                godVar7.h(81.0f, 67.0f, f3 - 1.5f, f2 + 1.5f);
                return woiVar;
            case 7:
                god godVar8 = (god) obj;
                godVar8.getClass();
                float f13 = 0.6f + f2;
                godVar8.e(f3 - 4.6f, f13);
                godVar8.h(f3, f2 + 2.6f, 4.6f + f3, f13);
                return woiVar;
            case 8:
                god godVar9 = (god) obj;
                godVar9.getClass();
                godVar9.e(f3 - 3.4f, f2 - 2.0f);
                godVar9.d(f3 - 8.0f, f2 - 4.6f);
                godVar9.d(f3 - 3.0f, 0.2f + f2);
                godVar9.m();
                godVar9.e(f3 - 2.6f, 1.6f + f2);
                godVar9.d(f3 - 7.4f, f2 + 2.6f);
                godVar9.d(f3 - 2.2f, f2 + 3.0f);
                godVar9.m();
                return woiVar;
            case 9:
                god godVar10 = (god) obj;
                godVar10.getClass();
                float f14 = f3 - 4.0f;
                float f15 = f2 - 2.6f;
                godVar10.e(f14, f15);
                float f16 = f3 + 1.0f;
                float f17 = 5.6f + f3;
                godVar10.h(f16, f2 - 4.0f, f17, f2 - 1.6f);
                godVar10.d(f17, 0.2f + f2);
                godVar10.h(f16, 1.0f + f2, f14, 2.4f + f2);
                godVar10.h(f3 - 5.4f, f2, f14, f15);
                godVar10.m();
                return woiVar;
            case 10:
                god godVar11 = (god) obj;
                godVar11.getClass();
                godVar11.e(80.0f, 47.0f);
                float f18 = f3 * 0.8f;
                float f19 = f2 * 0.8f;
                godVar11.h(83.0f + f18, 63.0f, f19 + 81.0f, 81.0f);
                godVar11.e(20.0f, 47.0f);
                godVar11.h(17.0f - f18, 63.0f, 19.0f - f19, 81.0f);
                return woiVar;
            case 11:
                god godVar12 = (god) obj;
                godVar12.getClass();
                hz1.s0(godVar12, hz1.E(f3, f2, new float[]{50.0f, 18.0f, 68.0f, 20.0f, 80.0f, 28.0f, 86.0f, 42.0f, 88.0f, 58.0f, 89.0f, 72.0f, 92.0f, 86.0f, 87.0f, 82.0f, 84.0f, 90.0f, 80.0f, 80.0f, 50.0f, 80.0f, 20.0f, 80.0f, 16.0f, 90.0f, 13.0f, 82.0f, 8.0f, 86.0f, 11.0f, 72.0f, 12.0f, 58.0f, 14.0f, 42.0f, 20.0f, 28.0f, 32.0f, 20.0f}));
                return woiVar;
            case 12:
                god godVar13 = (god) obj;
                godVar13.getClass();
                hz1.t0(godVar13, 53.0f, 52.0f, 41.0f, 112.0f, f3 + 122.0f, f2 * 9.5f);
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                god godVar14 = (god) obj;
                godVar14.getClass();
                godVar14.e(f3, f2 + 8.0f);
                godVar14.h(f3 - 4.5f, f2 + 4.0f, f3, f2);
                godVar14.h(4.5f + f3, f2 - 4.0f, f3, f2 - 8.0f);
                return woiVar;
            case 14:
                god godVar15 = (god) obj;
                godVar15.getClass();
                godVar15.e(64.0f, 96.0f);
                godVar15.b(84.0f, 94.0f, 92.0f, 78.0f, (f3 * 2.0f) + 88.0f, 64.0f);
                godVar15.b((f3 * 3.0f) + 85.0f, 54.0f - (3.0f * f2), (4.0f * f2) + (f3 * 4.0f) + 80.0f, 50.0f, (6.0f * f2) + (f3 * 5.0f) + 77.0f, 54.0f - (f2 * 2.0f));
                return woiVar;
            case 15:
                ((w04) obj).getClass();
                return new r47((((long) ul8.R(f3)) << 32) | (((long) ul8.R(f2)) & 4294967295L));
            default:
                ph4 ph4Var = (ph4) obj;
                ph4Var.getClass();
                float fPow = 1.0f - ((float) Math.pow(1.0f - f3, 0.125d));
                while (i < 8) {
                    float fY0 = (1.0f - (i / 8.0f)) * ph4Var.y0(32.0f);
                    long jC = wl2.c(fPow, -72057594037927936L);
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(-fY0)) << 32) | (((long) Float.floatToRawIntBits(ph4Var.y0(12.0f) - fY0)) & 4294967295L);
                    float f20 = 2.0f * fY0;
                    long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (ph4Var.i() >> 32)) + f20)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)) + f20)) & 4294967295L);
                    float fY1 = ph4Var.y0(f2) + fY0;
                    ph4.H(ph4Var, jC, jFloatToRawIntBits, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(fY1)) << 32) | (((long) Float.floatToRawIntBits(fY1)) & 4294967295L), null, 0.0f, 240);
                    i++;
                }
                return woiVar;
        }
    }
}
