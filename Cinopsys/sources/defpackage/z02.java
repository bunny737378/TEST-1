package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z02 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ float t;
    public final /* synthetic */ int u;
    public final /* synthetic */ float v;

    public /* synthetic */ z02(float f, int i, float f2, byte b) {
        this.q = b;
        this.t = f;
        this.u = i;
        this.v = f2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        float f = this.v;
        int i = this.u;
        float f2 = this.t;
        switch (b) {
            case 0:
                god godVar = (god) obj;
                godVar.getClass();
                if (i == 5) {
                    godVar.e(43.0f, 0.6f + f2);
                    godVar.h(51.0f, f + f2, 58.0f, f2 - 1.4f);
                } else if (i != 7) {
                    godVar.e(43.0f, f2);
                    godVar.h(50.5f, f + f2, 58.0f, f2);
                } else {
                    godVar.e(43.0f, f2);
                    godVar.h(46.0f, f2 - 1.6f, 49.0f, f2);
                    godVar.h(52.0f, 1.6f + f2, 55.0f, f2);
                    godVar.h(56.5f, f2 - 0.8f, 58.0f, f2);
                }
                break;
            case 1:
                god godVar2 = (god) obj;
                godVar2.getClass();
                float f3 = i;
                float f4 = f2 - ((f3 * 5.6f) * f);
                float f5 = 54.0f - (3.0f * f);
                godVar2.e(f4, f5);
                float f6 = 6.0f * f3 * f;
                godVar2.h(f2, 54.0f - (7.2f * f), f2 + f6, 54.0f - (3.4f * f));
                float f7 = (5.6f * f) + 54.0f;
                godVar2.h((f3 * 6.2f * f) + f2, f7, f2, (f * 6.4f) + 54.0f);
                godVar2.h(f2 - f6, f7, f4, f5);
                godVar2.m();
                break;
            case 2:
                god godVar3 = (god) obj;
                godVar3.getClass();
                float f8 = i;
                float f9 = f2 - ((6.2f * f8) * f);
                float f10 = 54.0f - (2.2f * f);
                godVar3.e(f9, f10);
                godVar3.h(f2 - (0.4f * f8), 54.0f - (8.8f * f), b3.b(f8, 6.4f, f, f2), 54.0f - (4.2f * f));
                godVar3.d((7.6f * f8 * f) + f2, 54.0f - (f * 4.8f));
                godVar3.d((6.8f * f8 * f) + f2, 54.0f - (2.4f * f));
                godVar3.h((f8 * 0.2f) + f2, 54.0f - (f * 7.2f), f9, f10);
                godVar3.m();
                break;
            case 3:
                god godVar4 = (god) obj;
                godVar4.getClass();
                for (int i2 = 0; i2 < 7; i2++) {
                    float fB = (k2g.B(f2, (i2 / 7.0f) + (i * 0.29f), 2) * 132.0f) - 16.0f;
                    godVar4.e(f, fB);
                    godVar4.d(f, ((((i2 * 7) + i) % 3) * 1.6f) + fB + 1.5f);
                }
                break;
            case 4:
                god godVar5 = (god) obj;
                godVar5.getClass();
                float f11 = i;
                float f12 = (18.0f * f11) + 50.0f;
                godVar5.e(f12, 77.0f);
                b3.u(godVar5, b3.e(godVar5, b3.e(godVar5, b3.e(godVar5, (28.0f * f11) + 50.0f, 74.0f - (0.35f * f2), (f11 * 35.0f) + 50.0f, (0.6f * f) + (67.0f - (f2 * 0.6f)), f11, 39.0f, 50.0f), 74.0f - (0.5f * f2), (f11 * 46.0f) + 50.0f, (f * 1.2f) + (63.0f - f2), f11, 50.0f, 50.0f), 71.0f - (0.7f * f2), (f11 * 58.0f) + 50.0f, (f * 1.8f) + (61.0f - (f2 * 1.2f)), f11, 60.0f, 50.0f), 110.0f, f12, 110.0f);
                break;
            case 5:
                god godVar6 = (god) obj;
                godVar6.getClass();
                float f13 = i;
                godVar6.e((f13 * 35.0f) + 50.0f, (f * 0.6f) + (69.0f - (f2 * 0.6f)));
                godVar6.h((33.0f * f13) + 50.0f, 87.0f, (f13 * 36.0f) + 50.0f, 100.0f);
                break;
            case 6:
                god godVar7 = (god) obj;
                godVar7.getClass();
                godVar7.e(f2, 75.0f);
                godVar7.d(lra.c(i, 1.5f, 0.5f, f2), 75.0f + f);
                break;
            case 7:
                god godVar8 = (god) obj;
                godVar8.getClass();
                for (int i3 = 0; i3 < 6; i3++) {
                    float f14 = i3;
                    godVar8.f(b3.b(f, f14, 0.22f, (i * i3 * 0.5f) + f2), (f14 * 6.6f) + 59.0f, 4.8f - (f14 * 0.3f), 4.4f);
                }
                break;
            case 8:
                god godVar9 = (god) obj;
                godVar9.getClass();
                for (int i4 = 0; i4 < 6; i4++) {
                    float f15 = i4;
                    float fB2 = b3.b(f, f15, 0.22f, (i * i4 * 0.5f) + f2);
                    float f16 = (f15 * 6.6f) + 59.0f;
                    float f17 = f16 - 1.6f;
                    godVar9.e(fB2 - 2.4f, f17);
                    godVar9.h(fB2, f16 + 1.4f, fB2 + 2.4f, f17);
                }
                break;
            default:
                god godVar10 = (god) obj;
                godVar10.getClass();
                godVar10.e(f2, 75.0f);
                godVar10.d(lra.c(i, 1.5f, 0.5f, f2), 75.0f + f);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ z02(int i, float f, float f2, byte b) {
        this.q = b;
        this.u = i;
        this.t = f;
        this.v = f2;
    }
}
