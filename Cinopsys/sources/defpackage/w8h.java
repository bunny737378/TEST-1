package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w8h implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rke t;
    public final /* synthetic */ d17 u;

    public /* synthetic */ w8h(rke rkeVar, d17 d17Var, int i, byte b) {
        this.q = b;
        this.t = rkeVar;
        this.u = d17Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        d17 d17Var = this.u;
        rke rkeVar = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                h7e.z(rkeVar, d17Var, uu5Var, nal.K(1));
                break;
            default:
                h7e.B(rkeVar, d17Var, uu5Var, nal.K(1));
                break;
        }
        return woiVar;
    }
}
