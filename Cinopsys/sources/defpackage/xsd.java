package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xsd implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ xtd t;

    public /* synthetic */ xsd(xtd xtdVar, byte b) {
        this.q = b;
        this.t = xtdVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        xtd xtdVar = this.t;
        String str = (String) obj;
        switch (b) {
            case 0:
                str.getClass();
                xtdVar.f(new hsd(str));
                break;
            case 1:
                str.getClass();
                xtdVar.f(new gsd(str));
                break;
            default:
                str.getClass();
                xtdVar.f(new dsd(str));
                break;
        }
        return woiVar;
    }
}
