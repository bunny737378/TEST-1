package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kvf implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ iwf t;
    public final /* synthetic */ et5 u;
    public final /* synthetic */ et5 v;
    public final /* synthetic */ sr9 w;

    public /* synthetic */ kvf(iwf iwfVar, et5 et5Var, et5 et5Var2, sr9 sr9Var, int i, byte b) {
        this.q = b;
        this.t = iwfVar;
        this.u = et5Var;
        this.v = et5Var2;
        this.w = sr9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(1);
                h7e.u(this.t, this.u, this.v, this.w, (uu5) obj, iK);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(1);
                h7e.t(this.t, this.u, this.v, this.w, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }
}
