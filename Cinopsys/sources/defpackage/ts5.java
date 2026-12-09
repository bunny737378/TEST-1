package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ts5 implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ int t;
    public final /* synthetic */ int u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ ts5(eg egVar, int i, et5 et5Var, et5 et5Var2, int i2) {
        this.v = egVar;
        this.t = i;
        this.w = et5Var;
        this.x = et5Var2;
        this.u = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.u;
        Object obj3 = this.x;
        Object obj4 = this.w;
        Object obj5 = this.v;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i | 1);
                gq4.E((eg) obj5, this.t, (et5) obj4, (et5) obj3, (uu5) obj, iK);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                oah.k((rah) obj5, (sr9) obj4, (aah) obj3, this.t, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ ts5(rah rahVar, sr9 sr9Var, aah aahVar, int i, int i2) {
        this.v = rahVar;
        this.w = sr9Var;
        this.x = aahVar;
        this.t = i;
        this.u = i2;
    }
}
