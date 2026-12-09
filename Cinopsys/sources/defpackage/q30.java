package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q30 implements gt5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ float[] t;
    public final /* synthetic */ int u;
    public final /* synthetic */ float v;

    public /* synthetic */ q30(int i, float[] fArr, float f) {
        this.u = i;
        this.t = fArr;
        this.v = f;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = 0;
        int i2 = 1;
        float f = this.v;
        int i3 = this.u;
        float[] fArr = this.t;
        switch (b) {
            case 0:
                god godVar = (god) obj;
                godVar.getClass();
                while (i < i3) {
                    int i4 = i + 1;
                    int i5 = i << 1;
                    float f2 = fArr[i5];
                    float f3 = fArr[i5 + i2];
                    int i6 = (((i + i3) - i2) % i3) << i2;
                    float f4 = f2 - fArr[i6];
                    float f5 = f3 - fArr[i6 + i2];
                    int i7 = (i4 % i3) << i2;
                    float f6 = fArr[i7] - f2;
                    float f7 = fArr[i7 + i2] - f3;
                    float fSqrt = (float) Math.sqrt((f5 * f5) + (f4 * f4));
                    if (fSqrt < 0.001f) {
                        fSqrt = 0.001f;
                    }
                    int i8 = i;
                    float fSqrt2 = (float) Math.sqrt((f7 * f7) + (f6 * f6));
                    float f8 = fSqrt2 >= 0.001f ? fSqrt2 : 0.001f;
                    float fMin = Math.min(f, fSqrt / 2.0f);
                    float fMin2 = Math.min(f, f8 / 2.0f);
                    float fB = b3.B(f4, fSqrt, fMin, f2);
                    float fB2 = b3.B(f5, fSqrt, fMin, f3);
                    if (i8 == 0) {
                        godVar.e(fB, fB2);
                    } else {
                        godVar.d(fB, fB2);
                    }
                    godVar.h(f2, f3, ((f6 / f8) * fMin2) + f2, ((f7 / f8) * fMin2) + f3);
                    i = i4;
                    i2 = 1;
                }
                godVar.m();
                break;
            default:
                god godVar2 = (god) obj;
                godVar2.getClass();
                while (i < 4) {
                    int i9 = i * 3;
                    float f9 = fArr[i9];
                    int i10 = f9 < 50.0f ? -1 : 1;
                    float f10 = i3;
                    float f11 = i;
                    float fD = lra.D((float) Math.sin((f11 * 1.7f) + k2g.L(f, 3, 4)), 0.16f, 0.84f, cg5.a(f10, 0.42f, 1.0f, fArr[i9 + 1]));
                    float fA = cg5.a(f10, 0.45f, 1.0f, fArr[i9 + 2]);
                    float fU = ((k2g.U(f, f11 * 0.17f, 2) * 3.0f) + 2.0f) * (-i10);
                    godVar2.e(f9 - fA, 106.0f);
                    float f12 = fA * 1.15f;
                    float f13 = fA * 0.25f;
                    godVar2.b(f9 - f12, 106.0f - (0.45f * fD), (f9 - f13) + fU, 106.0f - (0.62f * fD), (1.7f * fU) + f9, 106.0f - fD);
                    godVar2.b(f9 + f13 + fU, 106.0f - (0.66f * fD), f9 + f12, 106.0f - (fD * 0.4f), f9 + fA, 106.0f);
                    godVar2.m();
                    i++;
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ q30(float[] fArr, int i, float f) {
        this.t = fArr;
        this.u = i;
        this.v = f;
    }
}
