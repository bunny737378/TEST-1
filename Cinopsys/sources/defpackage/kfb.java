package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kfb implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ igb t;

    public /* synthetic */ kfb(igb igbVar, byte b) {
        this.q = b;
        this.t = igbVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        igb igbVar = this.t;
        switch (b) {
            case 0:
                igbVar.h(veb.a);
                break;
            case 1:
                igbVar.h(xeb.a);
                break;
            case 2:
                igbVar.h(ueb.a);
                break;
            case 3:
                igbVar.h(zeb.a);
                break;
            case 4:
                igbVar.h(ffb.a);
                break;
            case 5:
                igbVar.h(efb.a);
                break;
            case 6:
                igbVar.h(yeb.a);
                break;
            default:
                igbVar.h(web.a);
                break;
        }
        return woiVar;
    }
}
