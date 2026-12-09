package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yxf implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ wxf t;

    public /* synthetic */ yxf(wxf wxfVar, byte b) {
        this.q = b;
        this.t = wxfVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        wxf wxfVar = this.t;
        switch (b) {
            case 0:
                ((zxf) wxfVar).a();
                return Boolean.TRUE;
            default:
                fy1 fy1Var = ((zxf) wxfVar).b;
                if (fy1Var.v() instanceof yca) {
                    fy1Var.f(hyf.t);
                }
                return woi.a;
        }
    }
}
