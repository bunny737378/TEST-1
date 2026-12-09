package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ysd implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ xtd t;

    public /* synthetic */ ysd(xtd xtdVar, byte b) {
        this.q = b;
        this.t = xtdVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        xtd xtdVar = this.t;
        switch (b) {
            case 0:
                xtdVar.f(zrd.a);
                break;
            case 1:
                xtdVar.f(yrd.a);
                break;
            case 2:
                xtdVar.f(esd.a);
                break;
            default:
                xtdVar.f(asd.a);
                break;
        }
        return woiVar;
    }
}
