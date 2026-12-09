package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class it0 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ float t;
    public final /* synthetic */ float u;
    public final /* synthetic */ float v;
    public final /* synthetic */ float w;

    public /* synthetic */ it0(float f, float f2, float f3, float f4, byte b) {
        this.q = b;
        this.t = f;
        this.u = f2;
        this.v = f3;
        this.w = f4;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        float f = 0.15f;
        float f2 = this.v;
        float f3 = this.t;
        woi woiVar = woi.a;
        float f4 = this.w;
        float f5 = this.u;
        switch (b) {
            case 0:
                god godVar = (god) obj;
                godVar.getClass();
                float fV = k2g.V(f3, 6, 4) * f5 * 0.08f;
                float f6 = 0.8f * f5;
                float f7 = (0.3f * f5) + f4;
                float f8 = f7 + fV;
                godVar.e(f2 - f6, f8);
                float f9 = 0.4f * f5;
                godVar.h(f2 - f9, f4 - (f5 * 0.1f), f2, f7 - fV);
                godVar.h(f9 + f2, (f5 * 0.7f) + f4, f2 + f6, f8);
                break;
            case 1:
                god godVar2 = (god) obj;
                godVar2.getClass();
                godVar2.a(f3 + f5, 0.56799996f + f2, 3.55f * f4, 30.0f, 120.0f);
                break;
            case 2:
                god godVar3 = (god) obj;
                godVar3.getClass();
                float f10 = f3 - f5;
                float f11 = this.v;
                godVar3.e(f10, f11);
                godVar3.h(f3, f11 - (f5 * 0.15f), f3 + f5, f11);
                float f12 = 0.9f * f5;
                float fB = b3.b(f5, 1.25f, f4, f11);
                godVar3.b(f3 + f12, fB, f3 - f12, fB, f10, f11);
                godVar3.m();
                break;
            case 3:
                god godVar4 = (god) obj;
                godVar4.getClass();
                float f13 = f2 * f4;
                godVar4.f(f3, f5, f13, f13);
                break;
            case 4:
                god godVar5 = (god) obj;
                godVar5.getClass();
                float f14 = 50.0f - f3;
                float f15 = 2.0f + f5;
                godVar5.e(f14 + 1.5f, f15);
                float f16 = 50.0f - f2;
                godVar5.d(f16 - 0.5f, f4);
                godVar5.d(f16 + 2.2f, f4);
                float f17 = f5 + 1.0f;
                godVar5.d(f14 + 4.5f, f17);
                godVar5.m();
                float f18 = f3 + 50.0f;
                godVar5.e(f18 - 1.5f, f15);
                float f19 = f2 + 50.0f;
                godVar5.d(0.5f + f19, f4);
                godVar5.d(f19 - 2.2f, f4);
                godVar5.d(f18 - 4.5f, f17);
                godVar5.m();
                break;
            case 5:
                god godVar6 = (god) obj;
                godVar6.getClass();
                float f20 = 0.6f * f2;
                float f21 = this.t;
                godVar6.f(f21, f5, 0.42f * f2, f20);
                int[] iArr = {-1, 1};
                int i = 0;
                while (i < 2) {
                    int i2 = iArr[i];
                    godVar6.e(f21, f5 - (f2 * 0.3f));
                    float f22 = i2 * f2;
                    float f23 = f2 * 0.5f;
                    float f24 = f21;
                    godVar6.h(b3.e(godVar6, b3.e(godVar6, (1.1f * f22) + f21, (f5 - f23) - (f20 * f4), (2.3f * f22) + f21, f5 - ((f2 * 0.9f) * f4), f22, 1.7f, f24), (f2 * f) + f5, (f22 * 1.25f) + f24, (0.55f * f2) + f5, f22, 0.8f, f24), (f2 * 0.1f) + f5, f24, f23 + f5);
                    godVar6.m();
                    i++;
                    f21 = f24;
                    f = f;
                }
                break;
            case 6:
                god godVar7 = (god) obj;
                godVar7.getClass();
                godVar7.e(f3 + 0.8f, f5 + 4.0f);
                godVar7.d(f2, f4);
                break;
            case 7:
                god godVar8 = (god) obj;
                godVar8.getClass();
                godVar8.e(66.0f, 77.0f);
                godVar8.b(74.0f, 70.0f, 82.0f, 48.0f, 88.0f, (f3 * 4.0f) + 38.0f);
                godVar8.h(92.0f, (f5 * 2.0f) + 46.0f, 94.0f, (f5 * 3.0f) + 52.0f);
                godVar8.b(86.0f, 56.0f, 78.0f, 72.0f, 70.0f, 81.0f);
                godVar8.m();
                godVar8.e(98.0f, (f2 * 3.0f) + 81.0f);
                godVar8.h((2.0f * f4) + 93.0f, 72.0f, 100.0f, (f4 * 4.0f) + 63.0f);
                godVar8.h(90.0f, 72.0f, 92.0f, 81.0f);
                godVar8.m();
                break;
            default:
                b3.C((god) obj, f3, f5, f2, f4);
                break;
        }
        return woiVar;
    }
}
