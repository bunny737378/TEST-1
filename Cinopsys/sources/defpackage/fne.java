package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fne implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ome t;
    public final /* synthetic */ tme u;

    public /* synthetic */ fne(ome omeVar, tme tmeVar, int i, byte b) {
        this.q = b;
        this.t = omeVar;
        this.u = tmeVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        tme tmeVar = this.u;
        ome omeVar = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                a7e.N(omeVar, tmeVar, uu5Var, nal.K(1));
                break;
            default:
                a7e.l0(omeVar, tmeVar, uu5Var, nal.K(1));
                break;
        }
        return woiVar;
    }
}
