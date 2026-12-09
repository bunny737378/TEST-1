package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hpi implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ et5 u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ hpi(m9 m9Var, boolean z, nb1 nb1Var, et5 et5Var, sr9 sr9Var, int i) {
        this.v = m9Var;
        this.t = z;
        this.w = nb1Var;
        this.u = et5Var;
        this.x = sr9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.x;
        Object obj4 = this.w;
        Object obj5 = this.v;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(1);
                jpi.b((m9) obj5, this.t, (nb1) obj4, this.u, (sr9) obj3, (uu5) obj, iK);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(1);
                lri.b((gri) obj5, (s40) obj4, this.t, this.u, (et5) obj3, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ hpi(gri griVar, s40 s40Var, boolean z, et5 et5Var, et5 et5Var2, int i) {
        this.v = griVar;
        this.w = s40Var;
        this.t = z;
        this.u = et5Var;
        this.x = et5Var2;
    }
}
