package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y02 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ float[] t;

    public /* synthetic */ y02(float[] fArr, byte b) {
        this.q = b;
        this.t = fArr;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        int i = 0;
        woi woiVar = woi.a;
        float[] fArr = this.t;
        switch (b) {
            case 0:
                god godVar = (god) obj;
                godVar.getClass();
                god.j(godVar, fArr, 0.0f, 6);
                break;
            case 1:
                god godVar2 = (god) obj;
                godVar2.getClass();
                while (i < 3) {
                    int i2 = i << 1;
                    yy1.D0(godVar2, fArr[i2], fArr[i2 + 1]);
                    i++;
                }
                break;
            case 2:
                god godVar3 = (god) obj;
                godVar3.getClass();
                while (i < 3) {
                    int i3 = i << 1;
                    int i4 = i3 + 1;
                    hod.o(godVar3, fArr[i3], fArr[i4], 7.0f, 6.0f, 0.8f);
                    yy1.E0(godVar3, fArr[i3], fArr[i4]);
                    yy1.D0(godVar3, fArr[i3], fArr[i4]);
                    i++;
                }
                break;
            case 3:
                god godVar4 = (god) obj;
                godVar4.getClass();
                for (int i5 = 0; i5 < 3; i5++) {
                    int i6 = i5 << 1;
                    float f = fArr[i6];
                    float f2 = fArr[i6 + 1];
                    for (int i7 = 0; i7 < 16; i7++) {
                        float f3 = i7 % 2 == 0 ? 5.0f : 3.8f;
                        double d = (i7 * 6.2831855f) / 16.0f;
                        float fCos = (((float) Math.cos(d)) * f3) + f;
                        float fSin = (f3 * ((float) Math.sin(d))) + f2;
                        if (i7 == 0) {
                            godVar4.e(fCos, fSin);
                        } else {
                            godVar4.d(fCos, fSin);
                        }
                    }
                    godVar4.m();
                }
                break;
            case 4:
                god godVar5 = (god) obj;
                godVar5.getClass();
                while (i < 3) {
                    int i8 = i << 1;
                    int i9 = i8 + 1;
                    godVar5.f(fArr[i8] - 1.5f, fArr[i9] - 0.4f, 1.3f, 1.5f);
                    godVar5.f(fArr[i8] + 1.5f, fArr[i9] - 0.4f, 1.3f, 1.5f);
                    i++;
                }
                break;
            case 5:
                god godVar6 = (god) obj;
                godVar6.getClass();
                while (i < 3) {
                    int i10 = i << 1;
                    int i11 = i10 + 1;
                    godVar6.f(fArr[i10] - 1.3f, fArr[i11] - 0.2f, 0.6f, 0.7f);
                    godVar6.f(fArr[i10] + 1.7f, fArr[i11] - 0.2f, 0.6f, 0.7f);
                    i++;
                }
                break;
            case 6:
                god godVar7 = (god) obj;
                godVar7.getClass();
                while (i < 37) {
                    int i12 = i + 1;
                    int i13 = i << 1;
                    float f4 = fArr[i13];
                    float f5 = fArr[i13 + 1];
                    int i14 = ((i + 36) % 37) << 1;
                    float f6 = f4 - fArr[i14];
                    float f7 = f5 - fArr[i14 + 1];
                    int i15 = (i12 % 37) << 1;
                    float f8 = fArr[i15] - f4;
                    float f9 = fArr[i15 + 1] - f5;
                    float fSqrt = (float) Math.sqrt((f7 * f7) + (f6 * f6));
                    if (fSqrt < 0.001f) {
                        fSqrt = 0.001f;
                    }
                    float fSqrt2 = (float) Math.sqrt((f9 * f9) + (f8 * f8));
                    float f10 = fSqrt2 >= 0.001f ? fSqrt2 : 0.001f;
                    float fMin = Math.min(1.6f, fSqrt / 2.0f);
                    float fMin2 = Math.min(1.6f, f10 / 2.0f);
                    float fB = b3.B(f6, fSqrt, fMin, f4);
                    float fB2 = b3.B(f7, fSqrt, fMin, f5);
                    if (i == 0) {
                        godVar7.e(fB, fB2);
                    } else {
                        godVar7.d(fB, fB2);
                    }
                    godVar7.h(f4, f5, ((f8 / f10) * fMin2) + f4, ((f9 / f10) * fMin2) + f5);
                    i = i12;
                }
                godVar7.m();
                break;
            case 7:
                god godVar8 = (god) obj;
                godVar8.getClass();
                god.j(godVar8, fArr, 0.0f, 6);
                break;
            case 8:
                god godVar9 = (god) obj;
                godVar9.getClass();
                god.j(godVar9, fArr, 0.0f, 6);
                break;
            case 9:
                god godVar10 = (god) obj;
                godVar10.getClass();
                god.j(godVar10, fArr, 0.0f, 6);
                break;
            case 10:
                god godVar11 = (god) obj;
                godVar11.getClass();
                god.j(godVar11, new float[]{fArr[24], fArr[25], fArr[22], fArr[23], fArr[20], fArr[21], fArr[18], fArr[19]}, 0.0f, 4);
                break;
            case 11:
                god godVar12 = (god) obj;
                godVar12.getClass();
                while (i < 3) {
                    int i16 = i << 1;
                    int i17 = i16 + 1;
                    hod.o(godVar12, fArr[i16], fArr[i17], 7.0f, 6.0f, 0.8f);
                    yy1.E0(godVar12, fArr[i16], fArr[i17]);
                    i++;
                }
                break;
            case 12:
                god godVar13 = (god) obj;
                godVar13.getClass();
                godVar13.e(fArr[0], fArr[1]);
                for (int i18 = 1; i18 < 13; i18++) {
                    int i19 = i18 << 1;
                    godVar13.d(fArr[i19], fArr[i19 + 1]);
                }
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                god godVar14 = (god) obj;
                godVar14.getClass();
                hz1.u0(godVar14, fArr, 1.5f);
                break;
            case 14:
                god godVar15 = (god) obj;
                godVar15.getClass();
                godVar15.i(fArr, true, 0.85f);
                break;
            case 15:
                god godVar16 = (god) obj;
                godVar16.getClass();
                god.j(godVar16, fArr, 0.0f, 4);
                break;
            case 16:
                god godVar17 = (god) obj;
                godVar17.getClass();
                god.j(godVar17, fArr, 0.0f, 4);
                break;
            case 17:
                god godVar18 = (god) obj;
                godVar18.getClass();
                godVar18.e(40.0f, 24.0f);
                godVar18.h(34.0f, 17.0f, fArr[0], fArr[1]);
                godVar18.e(60.0f, 24.0f);
                godVar18.h(66.0f, 17.0f, fArr[2], fArr[3]);
                break;
            case 18:
                god godVar19 = (god) obj;
                godVar19.getClass();
                god.j(godVar19, fArr, 0.8f, 2);
                break;
            case 19:
                god godVar20 = (god) obj;
                godVar20.getClass();
                god.j(godVar20, fArr, 0.9f, 2);
                break;
            case 20:
                god godVar21 = (god) obj;
                godVar21.getClass();
                float f11 = fArr[0] + 3.0f;
                float f12 = fArr[1] + 2.6f;
                godVar21.a(f11, f12, 5.2f, 160.0f, 250.0f);
                godVar21.a(f11 + 0.6f, f12 + 0.4f, 2.4f, 410.0f, -230.0f);
                godVar21.m();
                godVar21.f(fArr[0] + 6.0f, fArr[1] - 1.0f, 1.3f, 1.3f);
                godVar21.f(fArr[0] + 9.0f, fArr[1] + 2.0f, 0.9f, 0.9f);
                godVar21.f(fArr[0] - 2.0f, fArr[1] - 3.0f, 1.0f, 1.0f);
                break;
            case 21:
                god godVar22 = (god) obj;
                godVar22.getClass();
                hz1.Q(godVar22, fArr, 1.2f);
                break;
            case 22:
                god godVar23 = (god) obj;
                godVar23.getClass();
                hz1.Q(godVar23, fArr, 1.0f);
                break;
            case 23:
                god godVar24 = (god) obj;
                godVar24.getClass();
                hz1.Q(godVar24, fArr, 1.2f);
                break;
            case 24:
                god godVar25 = (god) obj;
                godVar25.getClass();
                god.j(godVar25, fArr, 0.6f, 2);
                break;
            default:
                god godVar26 = (god) obj;
                godVar26.getClass();
                god.j(godVar26, fArr, 0.0f, 6);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ y02(float[] fArr, hod hodVar, byte b) {
        this.q = b;
        this.t = fArr;
    }
}
