package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wr1 implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ et5 t;
    public final /* synthetic */ sr9 u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ int w;
    public final /* synthetic */ short x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ wr1(et5 et5Var, sr9 sr9Var, boolean z, fje fjeVar, jq1 jq1Var, s1b s1bVar, vt5 vt5Var, int i, int i2) {
        this.t = et5Var;
        this.u = sr9Var;
        this.v = z;
        this.y = fjeVar;
        this.z = jq1Var;
        this.A = s1bVar;
        this.B = vt5Var;
        this.w = i;
        this.x = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.w;
        Object obj3 = this.B;
        Object obj4 = this.A;
        Object obj5 = this.z;
        Object obj6 = this.y;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i | 1);
                rpe.y(this.t, this.u, this.v, (fje) obj6, (jq1) obj5, (s1b) obj4, (vt5) obj3, (uu5) obj, iK, this.x);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                dr4.c((yd9) obj6, this.t, this.u, (et5) obj5, this.v, (String) obj4, (jw6) obj3, (uu5) obj, iK2, this.x);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ wr1(yd9 yd9Var, et5 et5Var, sr9 sr9Var, et5 et5Var2, boolean z, String str, jw6 jw6Var, int i, int i2) {
        this.y = yd9Var;
        this.t = et5Var;
        this.u = sr9Var;
        this.z = et5Var2;
        this.v = z;
        this.A = str;
        this.B = jw6Var;
        this.w = i;
        this.x = i2;
    }
}
