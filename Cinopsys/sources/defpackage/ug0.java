package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ug0 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ome t;
    public final /* synthetic */ gt5 u;

    public /* synthetic */ ug0(ome omeVar, gt5 gt5Var, int i, byte b) {
        this.q = b;
        this.t = omeVar;
        this.u = gt5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        gt5 gt5Var = this.u;
        ome omeVar = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                o7g.d(omeVar, gt5Var, uu5Var, nal.K(49));
                break;
            default:
                a7e.d(omeVar, gt5Var, uu5Var, nal.K(1));
                break;
        }
        return woiVar;
    }
}
