package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m30 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ float t;
    public final /* synthetic */ hod u;

    public /* synthetic */ m30(float f, hod hodVar, byte b) {
        this.q = b;
        this.t = f;
        this.u = hodVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        float f;
        float f2;
        byte b = this.q;
        float f3 = 2.0f;
        float f4 = 6.2831855f;
        float f5 = 6.0f;
        int i = 2;
        woi woiVar = woi.a;
        hod hodVar = this.u;
        float f6 = this.t;
        int i2 = 3;
        switch (b) {
            case 0:
                god godVar = (god) obj;
                godVar.getClass();
                hodVar.getClass();
                hod.o(godVar, 43.5f, f6 + 14.0f, 13.0f, 17.0f, 3.0f);
                break;
            case 1:
                god godVar2 = (god) obj;
                godVar2.getClass();
                for (int i3 = 0; i3 < 4; i3++) {
                    float f7 = i3;
                    float fB = k2g.B(f6, f7 / 4.0f, 1);
                    float fSin = (((float) Math.sin((fB * 6.2831855f) + f7)) * 2.0f) + new float[]{14.0f, 86.0f, 19.0f, 82.0f}[i3];
                    float f8 = 74.0f - (52.0f * fB);
                    float fSin2 = ((float) Math.sin(3.1415927f * fB)) * 2.8f;
                    hodVar.r();
                    hodVar.n((f7 * 25.0f) + (fB * 120.0f), fSin, f8);
                    float f9 = fSin - fSin2;
                    float f10 = f8 - fSin2;
                    godVar2.e(f9, f10);
                    float f11 = fSin + fSin2;
                    godVar2.d(f11, f10);
                    float f12 = f8 + fSin2;
                    godVar2.d(f11, f12);
                    godVar2.d(f9, f12);
                    godVar2.m();
                    hodVar.m();
                }
                break;
            case 2:
                god godVar3 = (god) obj;
                godVar3.getClass();
                for (int i4 = 0; i4 < 4; i4++) {
                    hodVar.r();
                    hodVar.n(i4 * 90.0f, 21.0f, f6);
                    float f13 = f6 - 2.5f;
                    godVar3.e(18.0f, f13);
                    godVar3.h(20.0f, f6 - 9.0f, 22.5f, f6 - 11.5f);
                    godVar3.h(23.5f, f6 - 6.0f, 24.0f, f13);
                    godVar3.m();
                    hodVar.m();
                }
                break;
            case 3:
                god godVar4 = (god) obj;
                godVar4.getClass();
                for (int i5 = 0; i5 < 3; i5++) {
                    float f14 = i5;
                    float fB2 = k2g.B(f6, f14 / 3.0f, (i5 % 2) + 1);
                    float f15 = (128.0f * fB2) - 14.0f;
                    float fSin3 = (((float) Math.sin(fB2 * 6.2831855f * 1.5f)) * 4.0f) + new float[]{18.0f, 78.0f, 92.0f}[i5];
                    hodVar.r();
                    hodVar.n((f14 * 60.0f) + (fB2 * 540.0f), f15, fSin3);
                    float f16 = f15 - 4.6f;
                    godVar4.e(f16, fSin3);
                    godVar4.h(f15, fSin3 - 3.4f, 4.6f + f15, fSin3);
                    godVar4.h(f15, 3.4f + fSin3, f16, fSin3);
                    godVar4.m();
                    hodVar.m();
                }
                break;
            case 4:
                float f17 = 2.0f;
                god godVar5 = (god) obj;
                godVar5.getClass();
                int i6 = 0;
                while (i6 < 3) {
                    float f18 = i6;
                    float fB3 = k2g.B(f6, f18 / 3.0f, 1);
                    if (i6 == 2) {
                        f = 42.0f * fB3;
                        f2 = 72.0f;
                    } else {
                        f = 124.0f * fB3;
                        f2 = -12.0f;
                    }
                    float f19 = f + f2;
                    float fSin4 = (((float) Math.sin(b3.b(fB3, 6.2831855f, f17, f18))) * 3.0f) + (new float[]{28.0f, 20.0f, 112.0f}[i6] * fB3) + new float[]{4.0f, 78.0f, -8.0f}[i6];
                    hodVar.r();
                    hodVar.n((f18 * 70.0f) + (fB3 * 420.0f), f19, fSin4);
                    float f20 = fSin4 - 4.4f;
                    godVar5.e(f19, f20);
                    float f21 = fSin4 - 1.3f;
                    float f22 = 4.4f + fSin4;
                    godVar5.h(f19 + 4.7f, f21, f19 + 0.8f, f22);
                    godVar5.d(f19, fSin4 + 3.1f);
                    godVar5.d(f19 - 0.8f, f22);
                    godVar5.h(f19 - 4.7f, f21, f19, f20);
                    godVar5.m();
                    hodVar.m();
                    i6++;
                    f17 = 2.0f;
                }
                break;
            case 5:
                god godVar6 = (god) obj;
                godVar6.getClass();
                hodVar.getClass();
                hod.o(godVar6, 42.5f, f6 + 14.0f, 15.0f, 16.0f, 4.0f);
                break;
            case 6:
                god godVar7 = (god) obj;
                godVar7.getClass();
                int[] iArr = {-1, 1};
                int i7 = 0;
                while (i7 < 2) {
                    float f23 = iArr[i7];
                    hodVar.r();
                    float f24 = (f23 * 24.0f) + 50.0f;
                    hodVar.n(k2g.U(f6, 0.5f, 3) * f23 * 6.0f, f24, 50.0f);
                    godVar7.e(f24, 46.0f);
                    god godVar8 = godVar7;
                    godVar8.h(b3.e(godVar8, (33.0f * f23) + 50.0f, 39.5f, (f23 * 39.5f) + 50.0f, 43.0f, f23, 34.0f, 50.0f), 51.5f, (f23 * 23.5f) + 50.0f, 53.0f);
                    godVar8.m();
                    hodVar.m();
                    i7++;
                    godVar7 = godVar8;
                }
                break;
            case 7:
                god godVar9 = (god) obj;
                godVar9.getClass();
                for (int i8 = 0; i8 < 3; i8++) {
                    float f25 = new float[]{77.6f, 78.4f, 77.6f}[i8];
                    float f26 = new float[]{55.0f, 57.8f, 60.4f}[i8];
                    hodVar.r();
                    hodVar.n((k2g.U(f6, i8 * 0.15f, 2) * 12.0f) - 6.0f, f25, f26);
                    godVar9.e(f25, f26);
                    float f27 = f25 + 1.5f;
                    float f28 = f26 + 1.4f;
                    float f29 = f26 + 3.8f;
                    godVar9.b(f27, f28, f27, f29, f25, f26 + 4.0f);
                    float f30 = f25 - 1.5f;
                    godVar9.b(f30, f29, f30, f28, f25, f26);
                    godVar9.m();
                    hodVar.m();
                }
                break;
            case 8:
                god godVar10 = (god) obj;
                godVar10.getClass();
                int[] iArr2 = {-1, 1};
                for (int i9 = 0; i9 < 2; i9++) {
                    float f31 = iArr2[i9];
                    hodVar.r();
                    hodVar.n(k2g.U(f6, 0.5f, 3) * f31 * 6.0f, (f31 * 24.0f) + 50.0f, 50.0f);
                    float f32 = (25.0f * f31) + 50.0f;
                    godVar10.e(f32, 47.5f);
                    float f33 = (32.0f * f31) + 50.0f;
                    godVar10.h(f33, 43.4f, (f31 * 36.5f) + 50.0f, 44.2f);
                    godVar10.h(f33, 49.6f, f32, 50.6f);
                    godVar10.m();
                    hodVar.m();
                }
                break;
            case 9:
                god godVar11 = (god) obj;
                godVar11.getClass();
                int[] iArr3 = {-1, 1};
                int i10 = 0;
                while (i10 < i) {
                    int i11 = iArr3[i10];
                    float f34 = i11;
                    hodVar.r();
                    hodVar.n(((k2g.U(f6, i11 == 1 ? 0.3f : 0.0f, i2) * f5) - 2.0f) * f34, (f34 * 9.0f) + 50.0f, 31.0f);
                    godVar11.e(yy1.x0(f34, 9.0f), 31.0f);
                    godVar11.h(yy1.x0(f34, 21.0f), 31.0f, yy1.x0(f34, 27.0f), 23.0f);
                    godVar11.h(yy1.x0(f34, 30.0f), 18.0f, yy1.x0(f34, 29.5f), 12.0f);
                    godVar11.e(yy1.x0(f34, 19.5f), 29.5f);
                    godVar11.h(yy1.x0(f34, 18.0f), 24.0f, yy1.x0(f34, 21.0f), 19.0f);
                    godVar11.e(yy1.x0(f34, 27.5f), 23.5f);
                    godVar11.h(yy1.x0(f34, 33.0f), 22.5f, yy1.x0(f34, 36.0f), 18.5f);
                    hodVar.m();
                    i10++;
                    f5 = f5;
                    i = 2;
                    i2 = 3;
                }
                break;
            default:
                god godVar12 = (god) obj;
                godVar12.getClass();
                int i12 = 0;
                while (i12 < 3) {
                    float f35 = i12;
                    float fB4 = k2g.B(f6, f35 / 3.0f, 1);
                    float f36 = f3;
                    float fSin5 = (((float) Math.sin(b3.b(fB4, f4, f3, f35))) * 3.0f) + (fB4 * 36.0f) + (new float[]{14.0f, 62.0f, 86.0f}[i12] - 20.0f);
                    float f37 = (122.0f * fB4) - 10.0f;
                    hodVar.r();
                    hodVar.n((f35 * 70.0f) + (fB4 * 400.0f), fSin5, f37);
                    float f38 = f37 - 3.4f;
                    godVar12.e(fSin5, f38);
                    float f39 = f37 - 1.2f;
                    float f40 = f37 + 3.0f;
                    godVar12.h(fSin5 + 3.2f, f39, fSin5 + 0.6f, f40);
                    godVar12.d(fSin5, f37 + 2.2f);
                    godVar12.d(fSin5 - 0.6f, f40);
                    godVar12.h(fSin5 - 3.2f, f39, fSin5, f38);
                    godVar12.m();
                    hodVar.m();
                    i12++;
                    f3 = f36;
                    f4 = 6.2831855f;
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ m30(hod hodVar, float f, byte b) {
        this.q = b;
        this.u = hodVar;
        this.t = f;
    }
}
