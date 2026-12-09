package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dkd implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ekd t;

    public /* synthetic */ dkd(ekd ekdVar, byte b) {
        this.q = b;
        this.t = ekdVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        ekd ekdVar = this.t;
        switch (b) {
            case 0:
                hkd hkdVar = ekdVar.u;
                return Boolean.valueOf(hkdVar != null ? hkdVar.c(obj) : true);
            default:
                ekdVar.a(obj);
                return woi.a;
        }
    }
}
