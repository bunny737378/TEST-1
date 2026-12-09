package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fw7 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ yz t;
    public final /* synthetic */ float u;

    public /* synthetic */ fw7(yz yzVar, float f, byte b) {
        this.q = b;
        this.t = yzVar;
        this.u = f;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        float f = this.u;
        yz yzVar = this.t;
        xcd xcdVar = (xcd) obj;
        switch (b) {
            case 0:
                xcdVar.getClass();
                xcdVar.D(xcdVar.K.b() * f * (-((Number) yzVar.d()).floatValue()));
                break;
            default:
                xcdVar.getClass();
                xcdVar.c(((Number) yzVar.d()).floatValue());
                xcdVar.w(xcdVar.K.b() * ki9.c * (1.0f - ((Number) yzVar.d()).floatValue()) * f);
                break;
        }
        return woiVar;
    }
}
