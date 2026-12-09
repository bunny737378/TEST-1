package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z12 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ float[] t;
    public final /* synthetic */ float u;

    public /* synthetic */ z12(float f, float[] fArr, byte b) {
        this.q = b;
        this.u = f;
        this.t = fArr;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        int i = 0;
        float f = this.u;
        woi woiVar = woi.a;
        int i2 = 1;
        float[] fArr = this.t;
        switch (b) {
            case 0:
                god godVar = (god) obj;
                godVar.getClass();
                while (i < 2) {
                    float f2 = fArr[i];
                    godVar.e(f2 - 6.4f, f + 0.6f);
                    godVar.d(f2 - 0.6f, f - 5.6f);
                    i++;
                }
                break;
            case 1:
                god godVar2 = (god) obj;
                godVar2.getClass();
                while (i < 2) {
                    float f3 = fArr[i];
                    float f4 = f + 2.0f;
                    godVar2.e(f3 - 3.6f, f4);
                    godVar2.h(f3, f - 2.2f, f3 + 3.6f, f4);
                    i++;
                }
                break;
            case 2:
                god godVar3 = (god) obj;
                godVar3.getClass();
                float f5 = 2.0f + f;
                godVar3.e(fArr[1] - 3.6f, f5);
                float f6 = fArr[1];
                godVar3.h(f6, f - 2.2f, 3.6f + f6, f5);
                break;
            case 3:
                god godVar4 = (god) obj;
                godVar4.getClass();
                while (i < 2) {
                    godVar4.f(fArr[i] + 0.6f, f + 1.0f, 1.7f, 2.1f);
                    i++;
                }
                break;
            case 4:
                god godVar5 = (god) obj;
                godVar5.getClass();
                while (i < 2) {
                    float f7 = fArr[i];
                    float f8 = 2.4f + f;
                    godVar5.e(f7 - 3.4f, f8);
                    godVar5.h(f7, f + 3.6f, f7 + 3.4f, f8);
                    i++;
                }
                break;
            case 5:
                god godVar6 = (god) obj;
                godVar6.getClass();
                while (i < 2) {
                    godVar6.f(fArr[i], f, 9.6f, 9.6f);
                    i++;
                }
                float f9 = f - 1.4f;
                godVar6.e(48.0f, f9);
                godVar6.h(50.0f, f - 3.0f, 52.0f, f9);
                float f10 = f - 1.6f;
                godVar6.e(28.8f, f10);
                float f11 = f - 3.4f;
                godVar6.d(22.0f, f11);
                godVar6.e(71.2f, f10);
                godVar6.d(78.0f, f11);
                break;
            case 6:
                god godVar7 = (god) obj;
                godVar7.getClass();
                godVar7.e(fArr[0], fArr[1]);
                godVar7.a(53.0f, 52.0f, 44.5f, this.u, 16.0f);
                break;
            case 7:
                god godVar8 = (god) obj;
                godVar8.getClass();
                for (int i3 = 0; i3 < 16; i3++) {
                    float fB = k2g.B(f, i3 / 16.0f, 1);
                    int[] iArr = {-1, 1};
                    for (int i4 = 0; i4 < 2; i4++) {
                        float f12 = iArr[i4] * 6.0f * 0.68f;
                        float f13 = f12 - 0.8f;
                        ry1.A(f, fB, f13, -1.0f, fArr);
                        godVar8.e(fArr[0], fArr[1]);
                        ry1.A(f, fB, f13, 1.0f, fArr);
                        godVar8.d(fArr[0], fArr[1]);
                        float f14 = f12 + 0.8f;
                        ry1.A(f, fB, f14, 1.0f, fArr);
                        godVar8.d(fArr[0], fArr[1]);
                        ry1.A(f, fB, f14, -1.0f, fArr);
                        godVar8.d(fArr[0], fArr[1]);
                        godVar8.m();
                    }
                }
                break;
            case 8:
                god godVar9 = (god) obj;
                godVar9.getClass();
                for (int i5 = 0; i5 < 8; i5++) {
                    float fB2 = k2g.B(f, (i5 + 0.25f) / 8.0f, 1);
                    ry1.A(f, fB2, -2.28f, -2.6f, fArr);
                    godVar9.e(fArr[0], fArr[1]);
                    ry1.A(f, fB2, -2.28f, 2.6f, fArr);
                    godVar9.d(fArr[0], fArr[1]);
                    ry1.A(f, fB2, 2.28f, 2.6f, fArr);
                    godVar9.d(fArr[0], fArr[1]);
                    ry1.A(f, fB2, 2.28f, -2.6f, fArr);
                    godVar9.d(fArr[0], fArr[1]);
                    godVar9.m();
                }
                break;
            default:
                god godVar10 = (god) obj;
                godVar10.getClass();
                int length = fArr.length / 2;
                while (i < length) {
                    int i6 = i + 1;
                    int i7 = i << 1;
                    float f15 = fArr[i7];
                    float f16 = fArr[i7 + i2];
                    int i8 = (((i + length) - i2) % length) << i2;
                    float f17 = f15 - fArr[i8];
                    float f18 = f16 - fArr[i8 + i2];
                    int i9 = (i6 % length) << i2;
                    float f19 = fArr[i9] - f15;
                    float f20 = fArr[i9 + i2] - f16;
                    float[] fArr2 = fArr;
                    float fSqrt = (float) Math.sqrt((f18 * f18) + (f17 * f17));
                    if (fSqrt < 0.001f) {
                        fSqrt = 0.001f;
                    }
                    float fSqrt2 = (float) Math.sqrt((f20 * f20) + (f19 * f19));
                    if (fSqrt2 < 0.001f) {
                        fSqrt2 = 0.001f;
                    }
                    float fMin = Math.min(f, fSqrt / 2.0f);
                    float fMin2 = Math.min(f, fSqrt2 / 2.0f);
                    float fB3 = b3.B(f17, fSqrt, fMin, f15);
                    float fB4 = b3.B(f18, fSqrt, fMin, f16);
                    if (i == 0) {
                        godVar10.e(fB3, fB4);
                    } else {
                        godVar10.d(fB3, fB4);
                    }
                    godVar10.h(f15, f16, ((f19 / fSqrt2) * fMin2) + f15, ((f20 / fSqrt2) * fMin2) + f16);
                    i = i6;
                    fArr = fArr2;
                    i2 = 1;
                }
                godVar10.m();
                break;
        }
        return woiVar;
    }

    public /* synthetic */ z12(float[] fArr, float f, byte b) {
        this.q = b;
        this.t = fArr;
        this.u = f;
    }
}
