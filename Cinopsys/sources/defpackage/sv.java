package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sv implements ut5 {
    public final /* synthetic */ cz2 A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ sr9 t;
    public final /* synthetic */ f4a u;
    public final /* synthetic */ lqd v;
    public final /* synthetic */ fje w;
    public final /* synthetic */ long x;
    public final /* synthetic */ float y;
    public final /* synthetic */ float z;

    public /* synthetic */ sv(sr9 sr9Var, f4a f4aVar, hk4 hk4Var, lqd lqdVar, fje fjeVar, long j, float f, float f2, cz2 cz2Var) {
        this.t = sr9Var;
        this.u = f4aVar;
        this.B = hk4Var;
        this.v = lqdVar;
        this.w = fjeVar;
        this.x = j;
        this.y = f;
        this.z = f2;
        this.A = cz2Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.B;
        switch (b) {
            case 0:
                hk4 hk4Var = (hk4) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    boolean zG = uu5Var.g(hk4Var);
                    Object objT = uu5Var.T();
                    if (zG || objT == a13.a) {
                        objT = new qi(hk4Var, (byte) 2);
                        uu5Var.t0(objT);
                    }
                    ik9.a(this.t, this.u, (et5) objT, this.v, this.w, this.x, this.y, this.z, this.A, uu5Var, 0);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                ik9.a(this.t, this.u, (et5) obj3, this.v, this.w, this.x, this.y, this.z, this.A, (uu5) obj, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ sv(sr9 sr9Var, f4a f4aVar, et5 et5Var, lqd lqdVar, fje fjeVar, long j, float f, float f2, cz2 cz2Var, int i) {
        this.t = sr9Var;
        this.u = f4aVar;
        this.B = et5Var;
        this.v = lqdVar;
        this.w = fjeVar;
        this.x = j;
        this.y = f;
        this.z = f2;
        this.A = cz2Var;
    }
}
