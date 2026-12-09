package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gf implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ float t;

    public /* synthetic */ gf(hod hodVar, float f) {
        this.q = (byte) 13;
        this.t = f;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        float f = this.t;
        switch (b) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                return new cf4((52.0f * iIntValue) + 0.0f + (f * (iIntValue + 1)) + 0.0f + 0.0f);
            case 1:
                int iIntValue2 = ((Integer) obj).intValue();
                List list = dg.m;
                return new ef4((((long) Float.floatToRawIntBits((((((((((f + 216.0f) + 0.0f) - 12.0f) + 0.0f) - ((20.0f * (list.size() - iIntValue2)) + 0.0f)) + 0.0f) - ((4.0f * ((list.size() - 1) - iIntValue2)) + 0.0f)) + 0.0f) + 10.0f) + 0.0f)) << 32) | 1114636288);
            case 2:
                god godVar = (god) obj;
                godVar.getClass();
                godVar.e(12.0f, 106.0f);
                float f2 = f + 30.0f;
                float f3 = f + 28.0f;
                godVar.b(12.0f, 90.0f, 22.0f, f2, 40.0f, f3);
                godVar.d(60.0f, f3);
                godVar.b(78.0f, f2, 88.0f, 90.0f, 88.0f, 106.0f);
                godVar.m();
                return woiVar;
            case 3:
                god godVar2 = (god) obj;
                godVar2.getClass();
                float f4 = f + 28.0f;
                godVar2.e(60.0f, f4);
                godVar2.b(78.0f, f + 30.0f, 88.0f, 90.0f, 88.0f, 106.0f);
                godVar2.d(66.0f, 106.0f);
                godVar2.b(68.0f, 90.0f, 66.0f, f + 36.0f, 60.0f, f4);
                godVar2.m();
                return woiVar;
            case 4:
                god godVar3 = (god) obj;
                godVar3.getClass();
                float f5 = 17.0f + f;
                godVar3.e(43.5f, f5);
                godVar3.d(56.5f, f5);
                godVar3.d(56.5f, 24.0f + f);
                godVar3.h(50.0f, f + 28.0f, 43.5f, f + 22.0f);
                godVar3.m();
                return woiVar;
            case 5:
                god godVar4 = (god) obj;
                godVar4.getClass();
                float f6 = f - 27.0f;
                godVar4.e(50.0f, f6);
                float f7 = f - 17.0f;
                float f8 = f - 1.0f;
                godVar4.b(66.0f, f6, 76.0f, f7, 76.0f, f8);
                float f9 = f + 8.0f;
                float f10 = f + 14.0f;
                float f11 = f + 19.0f;
                godVar4.b(76.0f, f9, 72.0f, f10, 64.0f, f11);
                float f12 = 25.5f + f;
                godVar4.d(53.0f, f12);
                godVar4.h(50.0f, f + 27.0f, 47.0f, f12);
                godVar4.d(36.0f, f11);
                godVar4.b(28.0f, f10, 24.0f, f9, 24.0f, f8);
                godVar4.b(24.0f, f7, 34.0f, f6, 50.0f, f6);
                godVar4.m();
                return woiVar;
            case 6:
                god godVar5 = (god) obj;
                godVar5.getClass();
                float f13 = f - 6.0f;
                godVar5.e(73.5f, f13);
                float f14 = f + 19.0f;
                godVar5.b(76.0f, f + 4.0f, 73.0f, f + 13.0f, 64.0f, f14);
                godVar5.d(53.0f, 25.5f + f);
                godVar5.h(51.0f, 26.4f + f, 49.5f, 26.0f + f);
                godVar5.h(60.0f, f14, 66.0f, 12.0f + f);
                godVar5.h(71.0f, f + 5.0f, 73.5f, f13);
                godVar5.m();
                return woiVar;
            case 7:
                god godVar6 = (god) obj;
                godVar6.getClass();
                for (int i = 0; i < 12; i++) {
                    float f15 = i * 30.0f;
                    godVar6.e(50.0f, 46.0f);
                    double d = ((f15 + f) * 3.1415927f) / 180.0f;
                    godVar6.d((((float) Math.cos(d)) * 64.0f) + 50.0f, (((float) Math.sin(d)) * 64.0f) + 46.0f);
                    double d2 = (((f15 + 13.0f) + f) * 3.1415927f) / 180.0f;
                    godVar6.d((((float) Math.cos(d2)) * 64.0f) + 50.0f, (((float) Math.sin(d2)) * 64.0f) + 46.0f);
                    godVar6.m();
                }
                return woiVar;
            case 8:
                god godVar7 = (god) obj;
                godVar7.getClass();
                for (int i2 = 0; i2 < 8; i2++) {
                    for (int i3 = -1; i3 < 8; i3++) {
                        float f16 = (i2 * 13.0f) + 6.0f;
                        float f17 = ((f16 / 100.0f) * 3.4f) + 0.6f;
                        godVar7.f((i3 * 13.0f) + (i2 % 2 == 1 ? 6.5f : 0.0f) + f, f16, f17, f17);
                    }
                }
                return woiVar;
            case 9:
                god godVar8 = (god) obj;
                godVar8.getClass();
                godVar8.e(14.0f, 104.0f);
                float f18 = f + 29.0f;
                float f19 = f + 27.0f;
                godVar8.b(14.0f, 88.0f, 24.0f, f18, 40.0f, f19);
                godVar8.d(60.0f, f19);
                godVar8.b(76.0f, f18, 86.0f, 88.0f, 86.0f, 104.0f);
                godVar8.m();
                return woiVar;
            case 10:
                god godVar9 = (god) obj;
                godVar9.getClass();
                float f20 = 18.0f + f;
                godVar9.e(43.0f, f20);
                godVar9.h(50.0f, 25.0f + f, 57.0f, f20);
                float f21 = 22.0f + f;
                godVar9.d(57.0f, f21);
                godVar9.h(50.0f, f + 28.0f, 43.0f, f21);
                godVar9.m();
                return woiVar;
            case 11:
                int iIntValue3 = ((Integer) obj).intValue();
                return new cf4((52.0f * iIntValue3) + 0.0f + (f * (iIntValue3 + 1)) + 0.0f + 0.0f);
            case 12:
                xcd xcdVar = (xcd) obj;
                float F = rpe.F(xcdVar, f);
                float fG = rpe.G(xcdVar, f);
                xcdVar.p(fG == 0.0f ? 1.0f : F / fG);
                xcdVar.v(v7h.I(0.5f, 0.0f));
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                god godVar10 = (god) obj;
                godVar10.getClass();
                hod.o(godVar10, 18.0f - (3.0f * f), 49.0f, 44.0f, 2.4f, 1.2f);
                hod.o(godVar10, (2.0f * f) + 44.0f, 65.0f, 36.0f, 1.8f, 0.9f);
                hod.o(godVar10, (f * 4.0f) + 30.0f, 28.0f, 30.0f, 1.4f, 0.7f);
                return woiVar;
            case 14:
                b3.C((god) obj, 26.0f, f, 74.0f, f);
                return woiVar;
            case 15:
                god godVar11 = (god) obj;
                godVar11.getClass();
                godVar11.e(55.0f, 34.0f);
                float f22 = 0.5f * f;
                godVar11.b(62.0f, 38.0f, f22 + 61.0f, 46.0f, f + 63.0f, 54.0f);
                godVar11.b(f22 + 58.0f, 47.0f, 57.0f, 41.0f, 52.0f, 37.0f);
                godVar11.m();
                return woiVar;
            case 16:
                god godVar12 = (god) obj;
                godVar12.getClass();
                godVar12.e(31.0f + f, 20.5f);
                float f23 = 28.5f + f;
                godVar12.d(f23, 20.5f);
                godVar12.d(f23, 25.0f);
                godVar12.e(69.0f - f, 20.5f);
                float f24 = 71.5f - f;
                godVar12.d(f24, 20.5f);
                godVar12.d(f24, 25.0f);
                godVar12.e(42.0f, 19.0f);
                godVar12.d(47.0f, 19.0f);
                godVar12.e(53.0f, 19.0f);
                godVar12.d(58.0f, 19.0f);
                godVar12.f(50.0f, 21.0f, 1.6f, 1.6f);
                return woiVar;
            case 17:
                god godVar13 = (god) obj;
                godVar13.getClass();
                godVar13.e(50.0f, 85.0f);
                godVar13.b(44.0f, 75.0f, 33.0f, 76.0f, 35.0f, 84.0f);
                godVar13.b(36.0f, 90.0f, 44.0f, 90.0f, 50.0f, 85.0f);
                godVar13.m();
                godVar13.e(50.0f, 85.0f);
                godVar13.b(56.0f, 75.0f, 67.0f, 76.0f, 65.0f, 84.0f);
                godVar13.b(64.0f, 90.0f, 56.0f, 90.0f, 50.0f, 85.0f);
                godVar13.m();
                godVar13.e(48.5f, 86.0f);
                godVar13.h(44.0f, 93.0f, 42.0f + f, 100.0f);
                godVar13.d(46.5f + f, 98.0f);
                godVar13.h(48.0f, 92.0f, 51.0f, 87.0f);
                godVar13.m();
                godVar13.e(51.5f, 86.0f);
                godVar13.h(56.0f, 93.0f, 58.0f - f, 100.0f);
                godVar13.d(53.5f - f, 98.0f);
                godVar13.h(52.0f, 92.0f, 49.0f, 87.0f);
                godVar13.m();
                return woiVar;
            case 18:
                god godVar14 = (god) obj;
                godVar14.getClass();
                godVar14.e(43.5f, 24.0f);
                float f25 = 5.0f + f;
                godVar14.b(41.0f, 16.0f, 44.0f, 6.0f + f, 54.0f, f25);
                godVar14.b(62.0f, f25, 63.0f, 13.0f + f, 57.0f, 14.0f + f);
                godVar14.b(54.0f, 15.0f, 55.0f, 19.0f, 56.5f, 24.0f);
                godVar14.m();
                return woiVar;
            case 19:
                god godVar15 = (god) obj;
                godVar15.getClass();
                for (int i4 = 0; i4 < 4; i4++) {
                    double dK = k2g.K(f, i4 / 4.0f, 1);
                    float fSin = (((float) Math.sin(dK)) * 0.5f) + 0.5f;
                    float fCos = (((float) Math.cos(dK)) * 38.0f) + 50.0f;
                    float fSin2 = ((((float) Math.sin(dK)) * 6.0f) + 19.0f) - (((float) Math.cos(dK)) * 3.0f);
                    float f26 = (fSin * 2.4f) + 1.3f;
                    float f27 = fSin2 - f26;
                    godVar15.e(fCos, f27);
                    godVar15.h(fCos, fSin2, fCos + f26, fSin2);
                    godVar15.h(fCos, fSin2, fCos, fSin2 + f26);
                    godVar15.h(fCos, fSin2, fCos - f26, fSin2);
                    godVar15.h(fCos, fSin2, fCos, f27);
                    godVar15.m();
                }
                return woiVar;
            case 20:
                god godVar16 = (god) obj;
                godVar16.getClass();
                godVar16.e(27.0f, f + 3.5f);
                godVar16.d(27.0f, f - 3.5f);
                return woiVar;
            case 21:
                god godVar17 = (god) obj;
                godVar17.getClass();
                int[] iArr = {-1, 1};
                for (int i5 = 0; i5 < 2; i5++) {
                    int i6 = iArr[i5];
                    float f28 = (f * 13.0f) + 6.0f;
                    float f29 = (i6 * 25.0f) + 50.0f;
                    float f30 = i6 < 0 ? 145.0f : -35.0f;
                    double d3 = (3.1415927f * f30) / 180.0f;
                    godVar17.e((((float) Math.cos(d3)) * f28) + f29, (((float) Math.sin(d3)) * f28) + 32.0f);
                    godVar17.a(f29, 32.0f, f28, f30, 70.0f);
                }
                return woiVar;
            case 22:
                god godVar18 = (god) obj;
                godVar18.getClass();
                float f31 = f - 6.2f;
                godVar18.e(f31, 29.0f);
                godVar18.h(f - 4.0f, 20.0f, f - 0.6f, 13.6f);
                godVar18.h(f, 12.6f, 0.6f + f, 13.6f);
                godVar18.h(f + 4.0f, 20.0f, 6.2f + f, 29.0f);
                godVar18.h(f, 31.6f, f31, 29.0f);
                godVar18.m();
                return woiVar;
            case 23:
                god godVar19 = (god) obj;
                godVar19.getClass();
                godVar19.e(f - 3.8f, 26.4f);
                godVar19.d(f - 1.2f, 16.2f);
                godVar19.d(f - 0.6f, 17.4f);
                godVar19.d(f - 2.2f, 26.8f);
                godVar19.m();
                return woiVar;
            case 24:
                god godVar20 = (god) obj;
                godVar20.getClass();
                float f32 = f - 5.6f;
                float f33 = f - 2.0f;
                float f34 = 0.2f + f;
                float f35 = 3.2f + f;
                float f36 = 6.4f + f;
                god.j(godVar20, new float[]{82.0f, f - 7.6f, 85.7f, f32, 85.6f, f33, 84.7f, f34, 85.9f, f35, 85.4f, f36, 82.0f, f + 7.8f, 78.6f, f36, 78.1f, f35, 79.3f, f34, 78.4f, f33, 78.3f, f32}, 0.0f, 6);
                return woiVar;
            case 25:
                god godVar21 = (god) obj;
                godVar21.getClass();
                godVar21.e(80.0f, f - 4.5f);
                godVar21.d(83.6f, f - 2.6f);
                godVar21.e(79.8f, f - 2.0f);
                godVar21.d(83.8f, f - 4.8f);
                godVar21.e(80.0f, 2.6f + f);
                godVar21.d(84.0f, f + 5.0f);
                godVar21.e(79.8f, 5.2f + f);
                godVar21.d(84.0f, f + 2.8f);
                return woiVar;
            case 26:
                god godVar22 = (god) obj;
                godVar22.getClass();
                int[] iArr2 = {-1, 1};
                for (int i7 = 0; i7 < 2; i7++) {
                    float f37 = iArr2[i7];
                    float f38 = (16.0f * f37) + 50.0f;
                    godVar22.e(f38, 42.0f);
                    float f39 = (f37 * 12.0f) + f38;
                    godVar22.d(f39, 39.0f - f);
                    godVar22.e(f38, 44.2f);
                    godVar22.d((f37 * 13.0f) + f38, 44.5f);
                    godVar22.e(f38, 46.4f);
                    godVar22.d(f39, f + 50.0f);
                }
                return woiVar;
            case 27:
                god godVar23 = (god) obj;
                godVar23.getClass();
                godVar23.e(35.0f, 44.0f);
                godVar23.h(50.0f, 47.0f, 65.0f, 44.0f);
                float f40 = f * 5.0f;
                float f41 = f40 + 50.0f;
                godVar23.h(63.0f, f41, 50.0f, f40 + 51.0f);
                godVar23.h(37.0f, f41, 35.0f, 44.0f);
                godVar23.m();
                return woiVar;
            case 28:
                god godVar24 = (god) obj;
                godVar24.getClass();
                godVar24.e(41.8f, 68.0f);
                godVar24.h(44.2f, 66.4f + f, 46.4f, 64.8f + f);
                return woiVar;
            default:
                god godVar25 = (god) obj;
                godVar25.getClass();
                godVar25.e(41.8f, 68.2f);
                godVar25.h(44.2f, 66.4f + f, 46.4f, 64.8f + f);
                return woiVar;
        }
    }

    public /* synthetic */ gf(float f, byte b) {
        this.q = b;
        this.t = f;
    }
}
