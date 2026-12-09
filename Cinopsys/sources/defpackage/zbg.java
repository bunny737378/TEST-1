package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zbg implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ dcg t;

    public /* synthetic */ zbg(dcg dcgVar, byte b) {
        this.q = b;
        this.t = dcgVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        dcg dcgVar = this.t;
        switch (b) {
            case 0:
                dcgVar.f(false);
                break;
            case 1:
                dcgVar.e("");
                break;
            default:
                dcgVar.f(true);
                break;
        }
        return woiVar;
    }
}
