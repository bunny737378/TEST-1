package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yg2 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rke t;
    public final /* synthetic */ fz1 u;
    public final /* synthetic */ d17 v;
    public final /* synthetic */ hf5 w;
    public final /* synthetic */ lie x;

    public /* synthetic */ yg2(rke rkeVar, fz1 fz1Var, d17 d17Var, hf5 hf5Var, lie lieVar, int i, byte b) {
        this.q = b;
        this.t = rkeVar;
        this.u = fz1Var;
        this.v = d17Var;
        this.w = hf5Var;
        this.x = lieVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(1);
                ch2.j(this.t, this.u, this.v, this.w, this.x, (uu5) obj, iK);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(1);
                ch2.k(this.t, this.u, this.v, this.w, this.x, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }
}
