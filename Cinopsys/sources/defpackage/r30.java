package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r30 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ float u;

    public /* synthetic */ r30(float f, int i, byte b) {
        this.q = b;
        this.u = f;
        this.t = i;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        float f = this.u;
        woi woiVar = woi.a;
        int i = this.t;
        switch (b) {
            case 0:
                god godVar = (god) obj;
                godVar.getClass();
                godVar.f((i * 24.5f) + 50.0f, f + 4.0f, 4.0f, 5.6f);
                return woiVar;
            case 1:
                god godVar2 = (god) obj;
                godVar2.getClass();
                godVar2.f((i * 24.8f) + 50.0f, f + 4.6f, 1.8f, 3.0f);
                return woiVar;
            case 2:
                w04 w04Var = (w04) obj;
                w04Var.getClass();
                return Float.valueOf(w04Var.y0(f) / i);
            case 3:
                god godVar3 = (god) obj;
                godVar3.getClass();
                float[] fArr = new float[6];
                if (i == 0) {
                    fArr[0] = 12.0f;
                    fArr[1] = 40.0f;
                    fArr[2] = 88.0f;
                    fArr[3] = 34.0f;
                    fArr[4] = 80.0f;
                    fArr[5] = 14.0f;
                } else {
                    fArr[0] = 20.0f;
                    fArr[1] = 22.0f;
                    fArr[2] = 90.0f;
                    fArr[3] = 50.0f;
                    fArr[4] = 8.0f;
                    fArr[5] = 56.0f;
                }
                for (int i2 = 0; i2 < 3; i2++) {
                    int i3 = i2 << 1;
                    godVar3.f(fArr[i3], fArr[i3 + 1] - (k2g.U(f, (i * 0.5f) + (i2 * 0.3f), 1) * 2.0f), 1.2f, 1.2f);
                }
                return woiVar;
            case 4:
                god godVar4 = (god) obj;
                godVar4.getClass();
                float f2 = i;
                float f3 = f - (12.0f * f2);
                godVar4.e(f3, 80.0f);
                float f4 = f - (6.0f * f2);
                godVar4.b(f4, 72.0f, (10.0f * f2) + f, 74.0f, (15.0f * f2) + f, 90.0f);
                godVar4.d((f2 * 16.0f) + f, 100.0f);
                godVar4.d(f4, 96.0f);
                godVar4.h(f3, 88.0f, f3, 80.0f);
                godVar4.m();
                return woiVar;
            case 5:
                god godVar5 = (god) obj;
                godVar5.getClass();
                float f5 = i;
                godVar5.e(f - (7.0f * f5), 77.0f);
                float f6 = 1.0f * f5;
                godVar5.h(f - f6, 84.0f, f - (3.0f * f5), 95.0f);
                godVar5.e(f6 + f, 74.5f);
                godVar5.d((f5 * 12.0f) + f, 82.0f);
                return woiVar;
            case 6:
                god godVar6 = (god) obj;
                godVar6.getClass();
                float f7 = i;
                float f8 = (3.0f * f7) + f;
                godVar6.e(f8, 87.0f);
                float f9 = (f7 * 9.0f) + f;
                godVar6.d(f9, 89.5f);
                godVar6.e(f8, 91.0f);
                godVar6.d(f9, 93.5f);
                return woiVar;
            case 7:
                god godVar7 = (god) obj;
                godVar7.getClass();
                godVar7.e(f, 41.0f);
                godVar7.d((i * 2.0f) + f, 47.5f);
                return woiVar;
            case 8:
                god godVar8 = (god) obj;
                godVar8.getClass();
                godVar8.f((i * 25.0f) + 50.0f, f + 3.0f, 4.2f, 5.6f);
                return woiVar;
            case 9:
                god godVar9 = (god) obj;
                godVar9.getClass();
                godVar9.f((i * 25.3f) + 50.0f, f + 3.4f, 1.8f, 3.0f);
                return woiVar;
            default:
                god godVar10 = (god) obj;
                godVar10.getClass();
                float f10 = this.u;
                float f11 = f10 - 5.6f;
                godVar10.e(f11, 27.0f);
                float f12 = i;
                godVar10.h(b3.e(godVar10, (2.4f * f12) + (f10 - 5.0f), 12.0f, (9.0f * f12) + f10, 4.0f, f12, 4.5f, f10), 14.0f, f10 + 5.6f, 25.5f);
                godVar10.h(f10, 23.5f, f11, 27.0f);
                godVar10.m();
                return woiVar;
        }
    }

    public /* synthetic */ r30(int i, float f, byte b) {
        this.q = b;
        this.t = i;
        this.u = f;
    }
}
