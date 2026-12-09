package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jt0 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ float t;
    public final /* synthetic */ float u;
    public final /* synthetic */ float v;
    public final /* synthetic */ float w;
    public final /* synthetic */ float x;
    public final /* synthetic */ float y;

    public /* synthetic */ jt0(float f, float f2, float f3, float f4, float f5, float f6, byte b) {
        this.q = b;
        this.t = f;
        this.u = f2;
        this.v = f3;
        this.w = f4;
        this.x = f5;
        this.y = f6;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        float f = this.x;
        float f2 = this.w;
        float f3 = this.v;
        woi woiVar = woi.a;
        float f4 = this.y;
        float f5 = this.u;
        float f6 = this.t;
        switch (b) {
            case 0:
                god godVar = (god) obj;
                godVar.getClass();
                float f7 = ((f5 * f3) + f6) - ((((2.0f * f5) * f3) * f2) * f);
                float f8 = f5 * 0.95f;
                godVar.e(f4 - f8, f7);
                godVar.d(f4 + f8, f7);
                break;
            case 1:
                god godVar2 = (god) obj;
                godVar2.getClass();
                float f9 = (f6 * 4.2f) + 1.2f;
                godVar2.e(f5, f3);
                float f10 = f2 * f;
                float f11 = (f10 * 0.45f) + f5;
                float f12 = f4 * f9;
                float f13 = f4 * f;
                float f14 = (0.45f * f13) + f3;
                float f15 = f2 * f9;
                godVar2.h(f11 - f12, f14 + f15, f10 + f5, f13 + f3);
                godVar2.h(f11 + f12, f14 - f15, f5, f3);
                godVar2.m();
                break;
            default:
                god godVar3 = (god) obj;
                godVar3.getClass();
                float f16 = f5 * 0.1f;
                float f17 = (0.56f + f16) * f6;
                float f18 = (0.62f - f16) * f6;
                float f19 = this.v;
                float f20 = this.w;
                float f21 = f19 - f20;
                float f22 = this.x;
                godVar3.e(f21, f22);
                godVar3.a(f19, f22, f20, 180.0f, -180.0f);
                float f23 = f22 - (f20 * 0.9f);
                float f24 = f22 - (f18 * 0.7f);
                godVar3.b((f20 * 1.2f) + f19, f23, (f20 * 1.05f) + f19, f24, (f4 * 0.4f) + (f20 * 0.8f) + f19, f22 - f18);
                godVar3.h((0.6f * f4) + b3.e(godVar3, (f20 * 0.45f) + f19, f24, (f20 * 0.25f) + f19, f22 - (0.48f * f6), f20, 0.4f, f19), f22 - (0.8f * f6), f19 + f4, f22 - f6);
                float f25 = f19 - (f20 * 0.5f);
                godVar3.h((0.5f * f4) + f25, f22 - (0.7f * f6), f19 - (f20 * 0.3f), f22 - (f6 * 0.42f));
                godVar3.h(f25, f22 - (0.75f * f17), (f4 * 0.3f) + (f19 - (0.85f * f20)), f22 - f17);
                godVar3.b(f19 - (1.1f * f20), f22 - (f17 * 0.65f), f19 - (f20 * 1.25f), f23, f21, f22);
                godVar3.m();
                break;
        }
        return woiVar;
    }
}
