package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y22 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ float t;
    public final /* synthetic */ float u;
    public final /* synthetic */ float v;

    public /* synthetic */ y22(float f, float f2, float f3, byte b) {
        this.q = b;
        this.t = f;
        this.u = f2;
        this.v = f3;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        float f = this.v;
        float f2 = this.u;
        float f3 = this.t;
        god godVar = (god) obj;
        switch (b) {
            case 0:
                godVar.getClass();
                float f4 = f3 - 3.4f;
                godVar.e(f4, 1.8f + f2);
                float f5 = 3.0f * f;
                godVar.h(f3 + 1.0f, (2.4f * f) + 1.2f + f2, 4.8f + f3, 1.0f + f2 + f5);
                godVar.d(4.4f + f3, 2.2f + f2 + f5);
                godVar.h(f3, (f * 2.0f) + 3.4f + f2, f4, f2 + 3.2f);
                godVar.m();
                break;
            default:
                godVar.getClass();
                float f6 = f2 - f;
                godVar.e(f3, f6);
                godVar.h(f3, f2, f3 + f, f2);
                godVar.h(f3, f2, f3, f2 + f);
                godVar.h(f3, f2, f3 - f, f2);
                godVar.h(f3, f2, f3, f6);
                godVar.m();
                break;
        }
        return woiVar;
    }
}
