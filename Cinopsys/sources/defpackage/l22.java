package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l22 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ float t;

    public /* synthetic */ l22(float f, byte b) {
        this.q = b;
        this.t = f;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        float f;
        float f2;
        byte b = this.q;
        int i = 0;
        float f3 = this.t;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                god godVar = (god) obj;
                godVar.getClass();
                godVar.f(f3, 44.5f, 3.91f, 3.91f);
                break;
            case 1:
                god godVar2 = (god) obj;
                godVar2.getClass();
                float f4 = this.t;
                godVar2.e(45.6f, f4);
                godVar2.h(50.0f, 0.8f + f4, 54.4f, f4);
                float f5 = f4 + 5.2f;
                godVar2.b(54.0f, f5, 46.0f, f5, 45.6f, f4);
                godVar2.m();
                break;
            case 2:
                god godVar3 = (god) obj;
                godVar3.getClass();
                godVar3.e(45.8f, f3);
                godVar3.h(50.0f, 4.2f + f3, 54.2f, f3);
                break;
            case 3:
                b3.C((god) obj, f3, 46.0f, f3, 42.6f);
                break;
            case 4:
                god godVar4 = (god) obj;
                godVar4.getClass();
                float[] fArr = new float[10];
                while (i < 10) {
                    double d = ((i / 2) * 0.15f) + (f3 - 0.3f);
                    fArr[i] = i % 2 == 0 ? (((float) Math.cos(d)) * 22.5f) + 50.0f : (((float) Math.sin(d)) * 19.0f) + 43.0f;
                    i++;
                }
                god.j(godVar4, fArr, 0.0f, 4);
                break;
            case 5:
                god godVar5 = (god) obj;
                godVar5.getClass();
                while (i < 6) {
                    float fB = 114.0f - (k2g.B(f3, i / 6.0f, 1) * 128.0f);
                    float f6 = ((i * 37) % 80) + 10.0f;
                    float f7 = ((i % 3) * 0.9f) + 1.6f;
                    float f8 = f6 - f7;
                    godVar5.e(fB, f8);
                    godVar5.h(fB, f6, fB + f7, f6);
                    godVar5.h(fB, f6, fB, f6 + f7);
                    godVar5.h(fB, f6, fB - f7, f6);
                    godVar5.h(fB, f6, fB, f8);
                    godVar5.m();
                    i++;
                }
                break;
            case 6:
                god godVar6 = (god) obj;
                godVar6.getClass();
                float fC = k2g.C(f3, 0, 6);
                while (i < 9) {
                    float f9 = ((i + fC) * 13.0f) - 24.0f;
                    godVar6.e(-6.0f, f9);
                    godVar6.d(106.0f, 20.0f + f9);
                    godVar6.d(106.0f, 25.0f + f9);
                    godVar6.d(-6.0f, f9 + 5.0f);
                    godVar6.m();
                    i++;
                }
                break;
            case 7:
                god godVar7 = (god) obj;
                godVar7.getClass();
                godVar7.a(17.0f, this.t, 11.0f, 180.0f, 180.0f);
                break;
            case 8:
                god godVar8 = (god) obj;
                godVar8.getClass();
                int[] iArr = {-1, 1};
                while (i < 2) {
                    float f10 = iArr[i];
                    float f11 = f10 * 1.0f;
                    godVar8.e(f11, -0.6f);
                    godVar8.h(4.0f * f10, (-3.5f) - (2.5f * f3), 9.0f * f10, (-2.6f) - (f3 * 3.4f));
                    godVar8.h(7.6f * f10, -0.6f, 7.8f * f10, 1.6f);
                    godVar8.h(6.4f * f10, 0.4f, f10 * 5.0f, 1.8f);
                    godVar8.h(f10 * 3.6f, 0.6f, f11, 1.6f);
                    godVar8.m();
                    i++;
                }
                break;
            case 9:
                god godVar9 = (god) obj;
                godVar9.getClass();
                godVar9.a(17.0f, this.t, 11.0f, 0.0f, 180.0f);
                break;
            case 10:
                god godVar10 = (god) obj;
                godVar10.getClass();
                int[] iArr2 = {-1, 1};
                while (i < 2) {
                    float f12 = (iArr2[i] * 1.5f) + f3;
                    godVar10.e(f12 - 0.7f, 68.25f);
                    godVar10.d(0.7f + f12, 68.25f);
                    godVar10.d(f12, 69.9f);
                    godVar10.m();
                    i++;
                }
                break;
            case 11:
                god godVar11 = (god) obj;
                godVar11.getClass();
                int[] iArr3 = {-1, 1};
                while (i < 2) {
                    float f13 = (iArr3[i] * 2.2f) + f3;
                    godVar11.e(f13 - 0.8f, 67.9f);
                    godVar11.d(f13 + 0.8f, 67.9f);
                    godVar11.d(f13, 69.9f);
                    godVar11.m();
                    i++;
                }
                break;
            case 12:
                god godVar12 = (god) obj;
                godVar12.getClass();
                float f14 = f3 - 1.2f;
                godVar12.e(f14 - 0.7f, 69.2f);
                godVar12.d(0.7f + f14, 69.4f);
                godVar12.d(f14 - 0.1f, 71.1f);
                godVar12.m();
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                god godVar13 = (god) obj;
                godVar13.getClass();
                godVar13.a(30.0f, 56.0f, (f3 * 12.0f) + 10.0f, 238.0f, 64.0f);
                break;
            case 14:
                god godVar14 = (god) obj;
                godVar14.getClass();
                godVar14.a(50.0f, 47.0f, 28.6f, (f3 * 26.0f) - 38.0f, 22.0f);
                break;
            case 15:
                god godVar15 = (god) obj;
                godVar15.getClass();
                godVar15.a(50.0f, 47.0f, 24.4f, (f3 * 26.0f) - 30.0f, 12.0f);
                break;
            case 16:
                god godVar16 = (god) obj;
                godVar16.getClass();
                while (i < 4) {
                    float fSin = (((((float) Math.sin((i * 1.7f) + k2g.L(f3, 2, 4))) * 0.5f) + 0.5f) * 2.8f) + 1.0f;
                    float f15 = new float[]{13.0f, 87.0f, 18.0f, 84.0f}[i];
                    float f16 = new float[]{40.0f, 32.0f, 72.0f, 68.0f}[i];
                    float f17 = f16 - fSin;
                    godVar16.e(f15, f17);
                    godVar16.h(f15, f16, f15 + fSin, f16);
                    godVar16.h(f15, f16, f15, f16 + fSin);
                    godVar16.h(f15, f16, f15 - fSin, f16);
                    godVar16.h(f15, f16, f15, f17);
                    godVar16.m();
                    i++;
                }
                break;
            case 17:
                god godVar17 = (god) obj;
                godVar17.getClass();
                godVar17.e(32.4f, f3 + 3.0f);
                godVar17.d(32.4f, f3 - 3.0f);
                break;
            case 18:
                god godVar18 = (god) obj;
                godVar18.getClass();
                godVar18.a(50.0f, 53.0f, 23.5f, (f3 * 130.0f) + 200.0f, 22.0f);
                break;
            case 19:
                god godVar19 = (god) obj;
                godVar19.getClass();
                while (i < 11) {
                    float f18 = i % 2;
                    float f19 = (((f18 * 6.0f) + ((i * 22.0f) - 58.0f)) * 3.1415927f) / 180.0f;
                    float f20 = ((i % 3) * 2.0f) + 15.0f;
                    float f21 = (f18 * 4.0f) + (14.0f * f3) + 8.0f + f20;
                    double d2 = f19;
                    godVar19.e((((float) Math.cos(d2)) * f21) + 73.0f, (f21 * ((float) Math.sin(d2))) + 84.0f);
                    double d3 = f19 - 0.07f;
                    godVar19.d((((float) Math.cos(d3)) * f20) + 73.0f, (((float) Math.sin(d3)) * f20) + 84.0f);
                    double d4 = f19 + 0.07f;
                    godVar19.d((((float) Math.cos(d4)) * f20) + 73.0f, (f20 * ((float) Math.sin(d4))) + 84.0f);
                    godVar19.m();
                    i++;
                }
                break;
            case 20:
                god godVar20 = (god) obj;
                godVar20.getClass();
                while (i < 8) {
                    float fB2 = k2g.B(f3, i / 8.0f, 1);
                    float fSin2 = (((i % 3) * 0.55f) + 0.9f) * ((float) Math.sin(fB2 * 3.1415927f));
                    godVar20.f((((9.0f * fB2) + ((i * 7) % 9) + 31.0f) * (i % 2 == 0 ? -1.0f : 1.0f)) + 50.0f, 98.0f - (58.0f * fB2), fSin2, fSin2);
                    i++;
                }
                break;
            case 21:
                god godVar21 = (god) obj;
                godVar21.getClass();
                while (i < 2) {
                    float fU = (((k2g.U(f3, i * 0.5f, 2) * 0.5f) + 0.5f) * 3.4f) + 1.0f;
                    if (i == 0) {
                        f2 = 14.0f;
                        f = 36.0f;
                    } else {
                        f = 24.0f;
                        f2 = 86.0f;
                    }
                    float f22 = f - fU;
                    godVar21.e(f2, f22);
                    godVar21.h(f2, f, f2 + fU, f);
                    godVar21.h(f2, f, f2, f + fU);
                    godVar21.h(f2, f, f2 - fU, f);
                    godVar21.h(f2, f, f2, f22);
                    godVar21.m();
                    i++;
                }
                break;
            case 22:
                god godVar22 = (god) obj;
                godVar22.getClass();
                godVar22.f(36.5f, f3 + 81.6f, 3.4f, 1.6f);
                godVar22.f(63.5f, 81.6f - f3, 3.4f, 1.6f);
                break;
            case 23:
                god godVar23 = (god) obj;
                godVar23.getClass();
                godVar23.e(f3 - 5.28f, 58.98f);
                godVar23.h(f3, 51.06f, 5.28f + f3, 58.98f);
                break;
            case 24:
                god godVar24 = (god) obj;
                godVar24.getClass();
                godVar24.f(36.5f, f3 + 85.0f, 5.2f, 4.6f);
                godVar24.f(63.5f, 85.0f - f3, 5.2f, 4.6f);
                break;
            case 25:
                god godVar25 = (god) obj;
                godVar25.getClass();
                float[] fArr2 = {38.5f, 61.5f};
                while (i < 2) {
                    float f23 = fArr2[i];
                    float f24 = 1.1f + f3;
                    godVar25.e(f23 - 2.6f, f24);
                    godVar25.h(f23, 1.7f + f3, 2.6f + f23, f24);
                    i++;
                }
                break;
            case 26:
                god godVar26 = (god) obj;
                godVar26.getClass();
                godVar26.e(f3 - 6.3640003f, 72.7f);
                godVar26.h(f3, 75.3f, 6.3640003f + f3, 72.7f);
                godVar26.d(f3 + 5.328f, 74.8f);
                godVar26.h(f3, 77.2f, f3 - 5.328f, 74.8f);
                godVar26.m();
                break;
            case 27:
                god godVar27 = (god) obj;
                godVar27.getClass();
                while (i < 6) {
                    float f25 = i;
                    float fB3 = k2g.B(f3, f25 / 6.0f, 2);
                    float f26 = 20.0f - (12.0f * fB3);
                    float fSin3 = ((float) Math.sin(fB3 * 3.1415927f)) * 1.2f;
                    double d5 = (((f25 * 60.0f) + 20.0f) * 3.1415927f) / 180.0f;
                    godVar27.f((((float) Math.cos(d5)) * f26) + 50.0f, b3.b((float) Math.sin(d5), f26, 0.8f, 85.0f), fSin3, fSin3);
                    i++;
                }
                break;
            case 28:
                god godVar28 = (god) obj;
                godVar28.getClass();
                godVar28.a(80.0f, 74.0f, f3 + 3.6f, 0.0f, 250.0f);
                break;
            default:
                god godVar29 = (god) obj;
                godVar29.getClass();
                godVar29.e(79.0f, 73.0f);
                godVar29.h(86.0f, 61.0f - (f3 * 5.0f), 94.0f, 61.0f - (7.0f * f3));
                godVar29.h(89.0f, 68.0f, 89.0f, 73.0f - (f3 * 2.0f));
                godVar29.h(84.0f, 71.0f, 79.0f, 73.0f);
                godVar29.m();
                break;
        }
        return woiVar;
    }
}
