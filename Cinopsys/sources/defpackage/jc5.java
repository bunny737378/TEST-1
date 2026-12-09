package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jc5 implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ et5 u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ int w;
    public final /* synthetic */ byte x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ jc5(mx6 mx6Var, mx6 mx6Var2, boolean z, gt5 gt5Var, et5 et5Var, boolean z2, int i, int i2) {
        this.y = mx6Var;
        this.z = mx6Var2;
        this.t = z;
        this.A = gt5Var;
        this.u = et5Var;
        this.v = z2;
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
                ick.f((mx6) obj5, (mx6) obj4, this.t, (gt5) obj3, this.u, this.v, (uu5) obj, iK, this.x);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                as4.e((String) obj5, this.t, this.u, (sr9) obj4, this.v, (jw6) obj3, (uu5) obj, iK2, this.x);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ jc5(String str, boolean z, et5 et5Var, sr9 sr9Var, boolean z2, jw6 jw6Var, int i, int i2) {
        this.y = str;
        this.t = z;
        this.u = et5Var;
        this.z = sr9Var;
        this.v = z2;
        this.A = jw6Var;
        this.w = i;
        this.x = i2;
    }
}
