package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kx implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ byte v;
    public final /* synthetic */ Object w;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kx(int i, et5 et5Var, String str, boolean z) {
        this.w = str;
        this.t = z;
        this.u = et5Var;
        this.v = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        byte b2 = this.v;
        boolean z = this.t;
        woi woiVar = woi.a;
        Object obj3 = this.u;
        Object obj4 = this.w;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(b2 | 1);
                k2g.p(iK, (et5) obj3, (uu5) obj, (sr9) obj4, z);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(b2 | 1);
                in4.a(iK2, (et5) obj3, (uu5) obj, (String) obj4, z);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iK3 = nal.K(1);
                lt4.b((String) obj3, (sr9) obj4, this.t, (uu5) obj, iK3, this.v);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK4 = nal.K(3073);
                boolean z2 = this.t;
                byte b3 = this.v;
                vbb.L((vx5) obj4, z2 ? 1 : 0, (cz2) obj3, (uu5) obj, iK4, b3);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kx(et5 et5Var, boolean z, sr9 sr9Var, int i) {
        this.w = sr9Var;
        this.u = et5Var;
        this.t = z;
        this.v = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kx(vx5 vx5Var, int i, cz2 cz2Var, int i2, int i3) {
        this.w = vx5Var;
        this.t = i;
        this.u = cz2Var;
        this.v = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kx(String str, sr9 sr9Var, boolean z, int i, int i2) {
        this.u = str;
        this.w = sr9Var;
        this.t = z;
        this.v = i2;
    }
}
