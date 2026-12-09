package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class acg implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ dcg t;
    public final /* synthetic */ qgc u;
    public final /* synthetic */ e4a v;

    public /* synthetic */ acg(dcg dcgVar, qgc qgcVar, e4a e4aVar, byte b) {
        this.q = b;
        this.t = dcgVar;
        this.u = qgcVar;
        this.v = e4aVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        qgc qgcVar = this.u;
        dcg dcgVar = this.t;
        e4a e4aVar = this.v;
        switch (b) {
            case 0:
                e4aVar.setValue(Boolean.TRUE);
                i53.A(e9e.r(dcgVar), null, null, new lm3(dcgVar, qgcVar.a, null), 3);
                break;
            default:
                e4aVar.setValue(Boolean.TRUE);
                i53.A(e9e.r(dcgVar), null, null, new lm3(dcgVar, qgcVar.a, null), 3);
                break;
        }
        return woiVar;
    }
}
