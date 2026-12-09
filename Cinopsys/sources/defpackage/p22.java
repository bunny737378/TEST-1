package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p22 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ hod t;

    public /* synthetic */ p22(hod hodVar, byte b) {
        this.q = b;
        this.t = hodVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        hod hodVar = this.t;
        switch (b) {
            case 0:
                god godVar = (god) obj;
                godVar.getClass();
                hodVar.r();
                hodVar.n(-32.0f, 37.0f, 37.0f);
                godVar.f(37.0f, 37.0f, 7.5f, 3.2f);
                hodVar.m();
                godVar.f(45.5f, 30.6f, 1.3f, 1.3f);
                break;
            default:
                god godVar2 = (god) obj;
                godVar2.getClass();
                float[] fArr = {-42.0f, 42.0f};
                for (int i = 0; i < 2; i++) {
                    float f = fArr[i];
                    hodVar.r();
                    hodVar.n(f, 50.0f, 26.0f);
                    hod.o(godVar2, 42.6f, 24.2f, 14.8f, 3.6f, 1.4f);
                    hodVar.m();
                }
                break;
        }
        return woiVar;
    }
}
