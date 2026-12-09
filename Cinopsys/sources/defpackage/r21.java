package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r21 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ome t;
    public final /* synthetic */ tme u;
    public final /* synthetic */ et5 v;

    public /* synthetic */ r21(ome omeVar, tme tmeVar, et5 et5Var, int i, byte b) {
        this.q = b;
        this.t = omeVar;
        this.u = tmeVar;
        this.v = et5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        et5 et5Var = this.v;
        tme tmeVar = this.u;
        ome omeVar = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                o7g.i(omeVar, tmeVar, et5Var, uu5Var, nal.K(1));
                break;
            default:
                a7e.r0(omeVar, tmeVar, et5Var, uu5Var, nal.K(1));
                break;
        }
        return woiVar;
    }
}
