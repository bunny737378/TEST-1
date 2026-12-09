package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o30 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ float t;
    public final /* synthetic */ int u;
    public final /* synthetic */ float v;
    public final /* synthetic */ float w;

    public /* synthetic */ o30(float f, float f2, float f3, int i) {
        this.q = (byte) 5;
        this.u = i;
        this.t = f;
        this.v = f2;
        this.w = f3;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        float f = this.t;
        woi woiVar = woi.a;
        float f2 = this.w;
        float f3 = this.v;
        int i = this.u;
        switch (b) {
            case 0:
                god godVar = (god) obj;
                godVar.getClass();
                float f4 = i;
                float f5 = f - ((f4 * 5.6f) * f3);
                float f6 = f2 - (3.0f * f3);
                godVar.e(f5, f6);
                float f7 = 6.0f * f4 * f3;
                godVar.h(f, f2 - (f3 * 7.2f), f + f7, f2 - (3.4f * f3));
                float f8 = (5.6f * f3) + f2;
                godVar.h((f4 * 6.2f * f3) + f, f8, f, (f3 * 6.4f) + f2);
                godVar.h(f - f7, f8, f5, f6);
                godVar.m();
                break;
            case 1:
                god godVar2 = (god) obj;
                godVar2.getClass();
                float f9 = i;
                float f10 = f - ((6.2f * f9) * f3);
                float f11 = f2 - (2.2f * f3);
                godVar2.e(f10, f11);
                godVar2.h(f - (0.4f * f9), f2 - (8.8f * f3), b3.b(f9, 6.4f, f3, f), f2 - (4.2f * f3));
                godVar2.d((8.2f * f9 * f3) + f, f2 - (5.6f * f3));
                godVar2.d((6.8f * f9 * f3) + f, f2 - (2.4f * f3));
                godVar2.h((f9 * 0.2f) + f, f2 - (f3 * 7.2f), f10, f11);
                godVar2.m();
                break;
            case 2:
                god godVar3 = (god) obj;
                godVar3.getClass();
                float f12 = i;
                godVar3.e((2.4f * f12) + f, (6.4f * f2) + f3);
                godVar3.h((4.8f * f12) + f, (5.6f * f2) + f3, (f12 * 5.8f) + f, (f2 * 3.6f) + f3);
                break;
            case 3:
                god godVar4 = (god) obj;
                godVar4.getClass();
                float f13 = i * 7.1f;
                float f14 = this.t;
                float f15 = f14 - (0.86f * f13);
                float f16 = f3 - (1.278f * f2);
                godVar4.e(f15, f16);
                godVar4.h(b3.e(godVar4, b3.e(godVar4, f14 - (0.2f * f13), f3 - (10.65f * f2), (0.98f * f13) + f14, f3 - (3.55f * f2), f13, 1.12f, f14), f3 - (4.402f * f2), (1.2f * f13) + f14, f3 - (5.9639997f * f2), f13, 1.08f, f14), f3 - (2.9819999f * f2), (0.84f * f13) + f14, f3 - (1.846f * f2));
                godVar4.h(f14 - (f13 * 0.1f), f3 - (8.236f * f2), f15, f16);
                godVar4.m();
                break;
            case 4:
                god godVar5 = (god) obj;
                godVar5.getClass();
                float f17 = i * 7.1f;
                godVar5.e(f - (0.3f * f17), (6.958f * f2) + f3);
                godVar5.h((0.2f * f17) + f, (7.384f * f2) + f3, (f17 * 0.6f) + f, (5.9639997f * f2) + f3);
                break;
            default:
                god godVar6 = (god) obj;
                godVar6.getClass();
                float[] fArr = i == 0 ? new float[]{88.0f, 54.0f, 78.0f, 50.0f, 91.0f, 72.0f} : new float[]{83.0f, 47.0f, 93.0f, 62.0f, 74.0f, 56.0f};
                for (int i2 = 0; i2 < 3; i2++) {
                    int i3 = i2 << 1;
                    float f18 = fArr[i3] + f;
                    float f19 = fArr[i3 + 1] + f3;
                    float f20 = ((f2 * 0.6f) + 0.6f) * ((i2 * 0.4f) + 1.4f) * 1.8f;
                    float f21 = f19 - f20;
                    godVar6.e(f18, f21);
                    godVar6.h(f18, f19, f18 + f20, f19);
                    godVar6.h(f18, f19, f18, f19 + f20);
                    godVar6.h(f18, f19, f18 - f20, f19);
                    godVar6.h(f18, f19, f18, f21);
                    godVar6.m();
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ o30(float f, int i, float f2, float f3, byte b) {
        this.q = b;
        this.t = f;
        this.u = i;
        this.v = f2;
        this.w = f3;
    }
}
