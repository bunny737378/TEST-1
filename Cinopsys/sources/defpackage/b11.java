package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b11 implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ sr9 t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ int w;
    public final /* synthetic */ byte x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ b11(ev1 ev1Var, ut5 ut5Var, gt5 gt5Var, gt5 gt5Var2, sr9 sr9Var, boolean z, boolean z2, int i, int i2) {
        this.y = ev1Var;
        this.z = ut5Var;
        this.A = gt5Var;
        this.B = gt5Var2;
        this.t = sr9Var;
        this.u = z;
        this.v = z2;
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
                rpe.z((String) obj6, (x5) obj3, (String) obj5, this.u, this.v, this.t, (String) obj4, (uu5) obj, iK, this.x);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                f4c.a((ev1) obj6, (ut5) obj5, (gt5) obj4, (gt5) obj3, this.t, this.u, this.v, (uu5) obj, iK2, this.x);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ b11(String str, x5 x5Var, String str2, boolean z, boolean z2, sr9 sr9Var, String str3, int i, int i2) {
        this.y = str;
        this.B = x5Var;
        this.z = str2;
        this.u = z;
        this.v = z2;
        this.t = sr9Var;
        this.A = str3;
        this.w = i;
        this.x = i2;
    }
}
