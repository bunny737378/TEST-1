package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cah implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ go t;
    public final /* synthetic */ aah u;
    public final /* synthetic */ int v;

    public /* synthetic */ cah(go goVar, aah aahVar, int i, byte b) {
        this.q = b;
        this.t = goVar;
        this.u = aahVar;
        this.v = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.v;
        aah aahVar = this.u;
        go goVar = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        int i2 = i | 1;
        switch (b) {
            case 0:
                oah.f(goVar, aahVar, uu5Var, nal.K(i2));
                break;
            case 1:
                oah.b(goVar, aahVar, uu5Var, nal.K(i2));
                break;
            default:
                oah.n(goVar, aahVar, uu5Var, nal.K(i2));
                break;
        }
        return woiVar;
    }
}
