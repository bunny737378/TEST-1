package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a22 implements gt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ a22(byte b) {
        this.q = b;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                god godVar = (god) obj;
                b3.C(godVar, 43.0f, 60.0f, 57.0f, 60.0f);
                godVar.d(50.0f, 71.0f);
                godVar.m();
                break;
            case 1:
                god godVar2 = (god) obj;
                godVar2.getClass();
                for (int i = 0; i < 5; i++) {
                    float f = (i * 2.5f) + 45.0f;
                    float fAbs = (((7.0f - Math.abs(f - 50.0f)) * 11.0f) / 7.0f) + 60.0f;
                    godVar2.e(f, 61.0f);
                    godVar2.d(f, fAbs - 1.0f);
                }
                break;
            case 2:
                god godVar3 = (god) obj;
                godVar3.getClass();
                hod.o(godVar3, 40.0f, 82.0f, 20.0f, 11.0f, 1.5f);
                break;
            case 3:
                b3.C((god) obj, 42.5f, 90.5f, 57.5f, 90.5f);
                break;
            case 4:
                god godVar4 = (god) obj;
                godVar4.getClass();
                godVar4.e(50.0f, 15.0f);
                godVar4.b(67.0f, 15.0f, 77.0f, 26.0f, 76.5f, 44.0f);
                godVar4.b(76.5f, 56.0f, 82.0f, 66.0f, 89.0f, 74.0f);
                godVar4.d(11.0f, 74.0f);
                godVar4.b(18.0f, 66.0f, 23.5f, 56.0f, 23.5f, 44.0f);
                godVar4.b(23.0f, 26.0f, 33.0f, 15.0f, 50.0f, 15.0f);
                godVar4.m();
                break;
            case 5:
                god godVar5 = (god) obj;
                godVar5.getClass();
                godVar5.e(33.0f, 24.0f);
                godVar5.h(42.0f, 17.0f, 54.0f, 17.0f);
                break;
            case 6:
                god godVar6 = (god) obj;
                godVar6.getClass();
                godVar6.e(72.5f, 25.0f);
                godVar6.b(76.5f, 34.0f, 76.0f, 52.0f, 80.0f, 62.0f);
                godVar6.d(87.0f, 72.5f);
                break;
            case 7:
                god godVar7 = (god) obj;
                godVar7.getClass();
                hz1.u0(godVar7, new float[]{29.0f, 38.0f, 50.0f, 34.0f, 71.0f, 38.0f, 70.0f, 52.0f, 63.0f, 60.0f, 58.0f, 73.0f, 42.0f, 73.0f, 37.0f, 60.0f, 30.0f, 52.0f}, 2.0f);
                break;
            case 8:
                god godVar8 = (god) obj;
                godVar8.getClass();
                godVar8.e(28.0f, 37.5f);
                godVar8.h(50.0f, 32.5f, 72.0f, 37.5f);
                break;
            case 9:
                god godVar9 = (god) obj;
                b3.C(godVar9, 40.0f, 74.0f, 60.0f, 74.0f);
                godVar9.h(58.0f, 87.0f, 50.0f, 91.0f);
                godVar9.h(42.0f, 87.0f, 40.0f, 74.0f);
                godVar9.m();
                break;
            case 10:
                god godVar10 = (god) obj;
                b3.C(godVar10, 36.0f, 73.0f, 44.0f, 81.0f);
                b3.u(godVar10, 38.0f, 99.0f, 28.0f, 81.0f);
                godVar10.e(64.0f, 73.0f);
                godVar10.d(56.0f, 81.0f);
                b3.u(godVar10, 62.0f, 99.0f, 72.0f, 81.0f);
                break;
            case 11:
                god godVar11 = (god) obj;
                godVar11.getClass();
                godVar11.e(36.0f, 65.0f);
                godVar11.h(50.0f, 77.0f, 64.0f, 65.0f);
                godVar11.h(50.0f, 69.0f, 36.0f, 65.0f);
                godVar11.m();
                break;
            case 12:
                god godVar12 = (god) obj;
                godVar12.getClass();
                godVar12.e(44.0f, 19.0f);
                godVar12.h(34.0f, 24.0f, 30.0f, 38.0f);
                godVar12.e(57.0f, 19.0f);
                godVar12.h(67.0f, 24.0f, 70.0f, 38.0f);
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                god godVar13 = (god) obj;
                godVar13.getClass();
                int i2 = 0;
                while (true) {
                    float f2 = 18.5f;
                    float f3 = 8.0f;
                    if (i2 >= 5) {
                        int i3 = 3;
                        float[] fArr = {14.0f, 24.0f, 34.0f};
                        int i4 = 0;
                        while (i4 < i3) {
                            float f4 = fArr[i4];
                            int i5 = 0;
                            while (i5 < 4) {
                                float fE0 = hz1.E0((i5 * f2) + f3);
                                i5++;
                                float fE1 = hz1.E0((i5 * f2) + f3);
                                double d = fE0;
                                godVar13.e((((float) Math.cos(d)) * f4) + 4.0f, (((float) Math.sin(d)) * f4) + 4.0f);
                                double d2 = (fE0 + fE1) / 2.0f;
                                double d3 = fE1;
                                godVar13.h(b3.b((float) Math.cos(d2), f4, 0.86f, 4.0f), b3.b((float) Math.sin(d2), f4, 0.86f, 4.0f), (((float) Math.cos(d3)) * f4) + 4.0f, (((float) Math.sin(d3)) * f4) + 4.0f);
                                f2 = 18.5f;
                                f3 = 8.0f;
                            }
                            i4++;
                            i3 = 3;
                            f2 = 18.5f;
                            f3 = 8.0f;
                        }
                    } else {
                        float fE2 = hz1.E0((i2 * 18.5f) + 8.0f);
                        godVar13.e(4.0f, 4.0f);
                        double d4 = fE2;
                        godVar13.d((((float) Math.cos(d4)) * 46.0f) + 4.0f, (((float) Math.sin(d4)) * 46.0f) + 4.0f);
                        i2++;
                    }
                    break;
                }
                break;
            case 14:
                god godVar14 = (god) obj;
                b3.C(godVar14, 36.0f, 73.0f, 64.0f, 73.0f);
                godVar14.h(72.0f, 90.0f, 70.0f, 108.0f);
                godVar14.d(30.0f, 108.0f);
                godVar14.h(28.0f, 90.0f, 36.0f, 73.0f);
                godVar14.m();
                break;
            case 15:
                god godVar15 = (god) obj;
                b3.C(godVar15, 50.0f, 74.0f, 50.0f, 106.0f);
                godVar15.e(37.0f, 84.0f);
                godVar15.h(50.0f, 89.0f, 63.0f, 84.0f);
                godVar15.e(33.0f, 96.0f);
                godVar15.h(50.0f, 102.0f, 67.0f, 96.0f);
                break;
            case 16:
                god godVar16 = (god) obj;
                godVar16.getClass();
                hod.o(godVar16, 42.5f, 58.0f, 15.0f, 18.0f, 4.0f);
                break;
            case 17:
                god godVar17 = (god) obj;
                godVar17.getClass();
                int i6 = 0;
                while (true) {
                    float f5 = 45.5f;
                    int i7 = 12;
                    float f6 = 23.0f;
                    float f7 = 15.0f;
                    if (i6 >= 12) {
                        int i8 = 3;
                        float[] fArr2 = {0.34f, 0.62f, 0.88f};
                        int i9 = 0;
                        while (i9 < i8) {
                            float f8 = fArr2[i9];
                            int i10 = 0;
                            while (i10 < i7) {
                                float fE3 = hz1.E0((i10 * 30.0f) + f7);
                                i10++;
                                float fE4 = hz1.E0((i10 * 30.0f) + f7);
                                float f9 = f8;
                                double d5 = fE3;
                                float f10 = f6;
                                float fCos = ((((((float) Math.cos(d5)) * f10) + 50.0f) - 50.0f) * f9) + 50.0f;
                                float fSin = ((((((float) Math.sin(d5)) * 25.0f) + f5) - 49.0f) * f9) + 49.0f;
                                double d6 = fE4;
                                float f11 = f5;
                                float fCos2 = ((((((float) Math.cos(d6)) * f10) + 50.0f) - 50.0f) * f9) + 50.0f;
                                float fSin2 = ((((((float) Math.sin(d6)) * 25.0f) + f11) - 49.0f) * f9) + 49.0f;
                                godVar17.e(fCos, fSin);
                                godVar17.h(((((fCos + fCos2) / 2.0f) - 50.0f) * 0.86f) + 50.0f, ((((fSin + fSin2) / 2.0f) - 49.0f) * 0.86f) + 49.0f, fCos2, fSin2);
                                fArr2 = fArr2;
                                f5 = f11;
                                f8 = f9;
                                f6 = f10;
                                i7 = 12;
                                f7 = 15.0f;
                            }
                            i9++;
                            f6 = f6;
                            i8 = 3;
                            i7 = 12;
                            f7 = 15.0f;
                        }
                    } else {
                        float fE5 = hz1.E0((i6 * 30.0f) + 15.0f);
                        godVar17.e(50.0f, 49.0f);
                        double d7 = fE5;
                        godVar17.d((((float) Math.cos(d7)) * 23.0f) + 50.0f, (((float) Math.sin(d7)) * 25.0f) + 45.5f);
                        i6++;
                    }
                    break;
                }
                break;
            case 18:
                god godVar18 = (god) obj;
                b3.C(godVar18, 42.0f, 73.0f, 58.0f, 73.0f);
                godVar18.d(50.0f, 86.0f);
                godVar18.m();
                break;
            case 19:
                god godVar19 = (god) obj;
                godVar19.getClass();
                godVar19.f(40.5f, 49.0f, 6.6f, 6.6f);
                godVar19.f(59.5f, 49.0f, 6.6f, 6.6f);
                break;
            case 20:
                god godVar20 = (god) obj;
                godVar20.getClass();
                godVar20.f(40.5f, 49.0f, 6.6f, 6.6f);
                godVar20.f(59.5f, 49.0f, 6.6f, 6.6f);
                godVar20.e(47.1f, 48.0f);
                godVar20.h(50.0f, 46.0f, 52.9f, 48.0f);
                godVar20.e(33.9f, 48.0f);
                godVar20.d(26.0f, 46.5f);
                godVar20.e(66.1f, 48.0f);
                godVar20.d(74.0f, 46.5f);
                break;
            case 21:
                god godVar21 = (god) obj;
                godVar21.getClass();
                godVar21.a(40.5f, 49.0f, 4.8f, 200.0f, 50.0f);
                godVar21.a(59.5f, 49.0f, 4.8f, 200.0f, 50.0f);
                break;
            case 22:
                god godVar22 = (god) obj;
                godVar22.getClass();
                hod.o(godVar22, 72.0f, 92.0f, 14.0f, 22.0f, 5.0f);
                break;
            case 23:
                god godVar23 = (god) obj;
                godVar23.getClass();
                godVar23.e(34.0f, 68.0f);
                godVar23.h(50.0f, 76.0f, 66.0f, 68.0f);
                godVar23.d(68.0f, 77.0f);
                godVar23.h(50.0f, 85.0f, 32.0f, 77.0f);
                godVar23.m();
                break;
            case 24:
                god godVar24 = (god) obj;
                b3.C(godVar24, 40.0f, 75.5f, 42.0f, 81.0f);
                godVar24.e(58.0f, 76.5f);
                godVar24.d(56.5f, 82.0f);
                break;
            case 25:
                god godVar25 = (god) obj;
                godVar25.getClass();
                godVar25.e(36.0f, 19.0f);
                godVar25.h(32.0f, 25.0f, 30.0f, 31.0f);
                godVar25.e(44.0f, 17.0f);
                godVar25.h(52.0f, 20.0f, 62.0f, 25.0f);
                godVar25.e(56.0f, 16.0f);
                godVar25.h(66.0f, 19.0f, 71.0f, 27.0f);
                break;
            case 26:
                god godVar26 = (god) obj;
                b3.C(godVar26, 43.5f, 33.0f, 41.5f, 36.4f);
                godVar26.d(44.2f, 36.2f);
                godVar26.d(42.2f, 39.8f);
                break;
            case 27:
                god godVar27 = (god) obj;
                godVar27.getClass();
                godVar27.e(46.0f, 17.5f);
                godVar27.h(56.0f, 16.5f, 64.0f, 20.0f);
                break;
            case 28:
                god godVar28 = (god) obj;
                godVar28.getClass();
                godVar28.e(22.0f, 80.0f);
                godVar28.h(30.0f, 73.0f, 40.0f, 73.0f);
                godVar28.d(42.0f, 78.0f);
                godVar28.h(30.0f, 79.0f, 22.0f, 86.0f);
                godVar28.m();
                break;
            default:
                god godVar29 = (god) obj;
                godVar29.getClass();
                godVar29.e(78.0f, 80.0f);
                godVar29.h(70.0f, 73.0f, 60.0f, 73.0f);
                godVar29.d(58.0f, 78.0f);
                godVar29.h(70.0f, 79.0f, 78.0f, 86.0f);
                godVar29.m();
                break;
        }
        return woiVar;
    }

    public /* synthetic */ a22(hod hodVar, byte b) {
        this.q = b;
    }
}
