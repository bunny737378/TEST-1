package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mm5 implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ gt5 t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ int w;
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ mm5(um5 um5Var, boolean z, boolean z2, int i, int i2, gt5 gt5Var, et5 et5Var, et5 et5Var2, int i3) {
        this.y = um5Var;
        this.u = z;
        this.v = z2;
        this.w = i;
        this.x = i2;
        this.t = gt5Var;
        this.z = et5Var;
        this.A = et5Var2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.A;
        Object obj4 = this.z;
        Object obj5 = this.y;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(12582913);
                gq4.m((um5) obj5, this.u, this.v, this.w, this.x, this.t, (et5) obj4, (et5) obj3, (uu5) obj, iK);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(this.x | 1);
                gt5 gt5Var = this.t;
                boolean z = this.u;
                boolean z2 = this.v;
                int i = this.w;
                ted.b((ued) obj5, (String) obj4, (sr9) obj3, gt5Var, z ? 1 : 0, z2, i, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ mm5(ued uedVar, String str, sr9 sr9Var, gt5 gt5Var, int i, boolean z, int i2, int i3) {
        this.y = uedVar;
        this.z = str;
        this.A = sr9Var;
        this.t = gt5Var;
        this.u = i;
        this.v = z;
        this.w = i2;
        this.x = i3;
    }
}
