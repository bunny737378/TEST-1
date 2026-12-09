package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yu6 implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ dm2 B;
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ h3b t;
    public final /* synthetic */ String u;
    public final /* synthetic */ float v;
    public final /* synthetic */ int w;
    public final /* synthetic */ byte x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ yu6(h3b h3bVar, String str, sr9 sr9Var, rg1 rg1Var, u73 u73Var, float f, dm2 dm2Var, int i, int i2) {
        this.t = h3bVar;
        this.u = str;
        this.y = sr9Var;
        this.z = rg1Var;
        this.A = u73Var;
        this.v = f;
        this.B = dm2Var;
        this.w = i;
        this.x = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.w;
        Object obj3 = this.A;
        Object obj4 = this.z;
        Object obj5 = this.y;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i | 1);
                dq4.d(this.t, this.u, (sr9) obj5, (rg1) obj4, (u73) obj3, this.v, this.B, (uu5) obj, iK, this.x);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                h6e.e((gce) obj5, this.t, this.u, (gce) obj4, (et5) obj3, this.v, (yi1) this.B, (uu5) obj, iK2, this.x);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ yu6(gce gceVar, h3b h3bVar, String str, gce gceVar2, et5 et5Var, float f, yi1 yi1Var, int i, int i2) {
        this.y = gceVar;
        this.t = h3bVar;
        this.u = str;
        this.z = gceVar2;
        this.A = et5Var;
        this.v = f;
        this.B = yi1Var;
        this.w = i;
        this.x = i2;
    }
}
