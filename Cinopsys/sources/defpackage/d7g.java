package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d7g implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ t8g t;

    public /* synthetic */ d7g(t8g t8gVar, int i, byte b) {
        this.q = b;
        this.t = t8gVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        t8g t8gVar = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                h6e.S(t8gVar, uu5Var, nal.K(7));
                break;
            default:
                d8g.e(t8gVar, uu5Var, nal.K(1));
                break;
        }
        return woiVar;
    }
}
