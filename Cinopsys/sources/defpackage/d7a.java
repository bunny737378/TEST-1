package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d7a implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ et5 u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ d7a(ti2 ti2Var, gt5 gt5Var, sr9 sr9Var, boolean z, ti2 ti2Var2, et5 et5Var, guf gufVar, int i) {
        this.w = ti2Var;
        this.y = gt5Var;
        this.z = sr9Var;
        this.t = z;
        this.A = ti2Var2;
        this.u = et5Var;
        this.v = gufVar;
        this.x = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        int i = this.x;
        woi woiVar = woi.a;
        Object obj3 = this.v;
        Object obj4 = this.A;
        Object obj5 = this.z;
        Object obj6 = this.y;
        Object obj7 = this.w;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i | 1);
                k2a.f((cz2) obj7, (cz2) obj6, (cz2) obj5, (cz2) obj4, this.t, this.u, (et5) obj3, (uu5) obj, iK);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                vbb.E(this.t, (ue6) obj6, (d5d) obj5, this.u, (et5) obj3, (sr9) obj4, (cz2) obj7, (uu5) obj, iK2);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iK3 = nal.K(1);
                syd.b((nx4) obj7, this.t, this.x, (Double) obj6, this.u, (et5) obj3, (et5) obj5, (et5) obj4, (uu5) obj, iK3);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK4 = nal.K(i | 1);
                uuf.a((ti2) obj7, (gt5) obj6, (sr9) obj5, this.t, (ti2) obj4, this.u, (guf) obj3, (uu5) obj, iK4);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ d7a(cz2 cz2Var, cz2 cz2Var2, cz2 cz2Var3, cz2 cz2Var4, boolean z, et5 et5Var, et5 et5Var2, int i) {
        this.w = cz2Var;
        this.y = cz2Var2;
        this.z = cz2Var3;
        this.A = cz2Var4;
        this.t = z;
        this.u = et5Var;
        this.v = et5Var2;
        this.x = i;
    }

    public /* synthetic */ d7a(nx4 nx4Var, boolean z, int i, Double d, et5 et5Var, et5 et5Var2, et5 et5Var3, et5 et5Var4, int i2) {
        this.w = nx4Var;
        this.t = z;
        this.x = i;
        this.y = d;
        this.u = et5Var;
        this.v = et5Var2;
        this.z = et5Var3;
        this.A = et5Var4;
    }

    public /* synthetic */ d7a(boolean z, ue6 ue6Var, d5d d5dVar, et5 et5Var, et5 et5Var2, sr9 sr9Var, cz2 cz2Var, int i) {
        this.t = z;
        this.y = ue6Var;
        this.z = d5dVar;
        this.u = et5Var;
        this.v = et5Var2;
        this.A = sr9Var;
        this.w = cz2Var;
        this.x = i;
    }
}
