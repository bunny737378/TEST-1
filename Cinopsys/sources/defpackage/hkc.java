package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hkc implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ vkc t;
    public final /* synthetic */ xzc u;

    public /* synthetic */ hkc(vkc vkcVar, xzc xzcVar, byte b) {
        this.q = b;
        this.t = vkcVar;
        this.u = xzcVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        xzc xzcVar = this.u;
        vkc vkcVar = this.t;
        switch (b) {
            case 0:
                ujc ujcVar = (ujc) obj;
                ujcVar.getClass();
                vkcVar.c(new ikc(xzcVar, ujcVar, (byte) 0));
                break;
            default:
                ((Boolean) obj).getClass();
                vkcVar.T.e(new zi9(vkcVar, vkcVar.w.f(), xzcVar, (byte) 25));
                break;
        }
        return woiVar;
    }
}
