package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rt0 implements ut5 {
    public final /* synthetic */ byte q = 3;
    public final /* synthetic */ int t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ rt0(int i, int i2, et5 et5Var, String str, boolean z) {
        this.u = z;
        this.v = str;
        this.t = i;
        this.w = et5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        int i = this.t;
        boolean z = this.u;
        woi woiVar = woi.a;
        Object obj3 = this.v;
        Object obj4 = this.w;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(1);
                au0.b(this.t, this.u, (sr9) obj3, (gt5) obj4, (uu5) obj, iK);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(1);
                au0.e((bu0) obj3, this.t, this.u, (et5) obj4, (uu5) obj, iK2);
                break;
            case 2:
                ((Integer) obj2).getClass();
                cz1.f((ued) obj3, z, (cz2) obj4, (uu5) obj, nal.K(i | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iK3 = nal.K(7);
                int i2 = this.t;
                gq4.F(i2, iK3, (et5) obj4, (uu5) obj, (String) obj3, this.u);
                break;
            case 4:
                ((Integer) obj2).getClass();
                int iK4 = nal.K(1);
                hyc.a((iyc) obj4, this.t, this.u, (sr9) obj3, (uu5) obj, iK4);
                break;
            default:
                ((Integer) obj2).getClass();
                mhg.d((h85) obj4, z, (sr9) obj3, (uu5) obj, nal.K(i | 1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ rt0(int i, boolean z, sr9 sr9Var, gt5 gt5Var, int i2) {
        this.t = i;
        this.u = z;
        this.v = sr9Var;
        this.w = gt5Var;
    }

    public /* synthetic */ rt0(bu0 bu0Var, int i, boolean z, et5 et5Var, int i2) {
        this.v = bu0Var;
        this.t = i;
        this.u = z;
        this.w = et5Var;
    }

    public /* synthetic */ rt0(h85 h85Var, boolean z, sr9 sr9Var, int i) {
        this.w = h85Var;
        this.u = z;
        this.v = sr9Var;
        this.t = i;
    }

    public /* synthetic */ rt0(iyc iycVar, int i, boolean z, sr9 sr9Var, int i2) {
        this.w = iycVar;
        this.t = i;
        this.u = z;
        this.v = sr9Var;
    }

    public /* synthetic */ rt0(ued uedVar, boolean z, cz2 cz2Var, int i) {
        this.v = uedVar;
        this.u = z;
        this.w = cz2Var;
        this.t = i;
    }
}
