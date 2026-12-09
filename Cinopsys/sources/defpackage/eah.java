package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class eah implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ go t;

    public /* synthetic */ eah(go goVar, byte b) {
        this.q = b;
        this.t = goVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        go goVar = this.t;
        switch (b) {
            case 0:
                if (goVar != null) {
                    goVar.o(true);
                }
                break;
            case 1:
                if (oah.s(goVar) && oah.t(goVar, goVar.k())) {
                    goVar.c(goVar.b() - 12);
                }
                break;
            default:
                if (!oah.s(goVar) && oah.t(goVar, goVar.k())) {
                    goVar.c(goVar.b() + 12);
                }
                break;
        }
        return woiVar;
    }
}
