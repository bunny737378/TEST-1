package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class du6 implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ long u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ du6(c30 c30Var, gt5 gt5Var, et5 et5Var, c3a c3aVar, boolean z, ea6 ea6Var, long j) {
        this.v = c30Var;
        this.w = gt5Var;
        this.x = et5Var;
        this.y = c3aVar;
        this.t = z;
        this.z = ea6Var;
        this.u = j;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.z;
        Object obj4 = this.y;
        Object obj5 = this.x;
        Object obj6 = this.w;
        Object obj7 = this.v;
        switch (b) {
            case 0:
                c30 c30Var = (c30) obj7;
                gt5 gt5Var = (gt5) obj6;
                et5 et5Var = (et5) obj5;
                c3a c3aVar = (c3a) obj4;
                ea6 ea6Var = (ea6) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    sr9 sr9VarA = yn1.a.a(leg.F0(hoe.X(pr9.q), 8.0f), xe8.u);
                    boolean zG = uu5Var.g(c30Var) | uu5Var.g(gt5Var);
                    Object objT = uu5Var.T();
                    if (zG || objT == a13.a) {
                        objT = new zh1(c30Var, gt5Var, (byte) 29);
                        uu5Var.t0(objT);
                    }
                    ick.g(et5Var, ick.Z(sr9VarA, (gt5) objT), false, null, c3aVar, null, ul8.N(948808633, new au2(this.t, ea6Var, this.u), uu5Var), uu5Var, 1597440, 44);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                h7e.E((rke) obj7, (fz1) obj6, (d17) obj5, this.t, this.u, (hf5) obj4, (lie) obj3, (uu5) obj, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ du6(rke rkeVar, fz1 fz1Var, d17 d17Var, boolean z, long j, hf5 hf5Var, lie lieVar, int i) {
        this.v = rkeVar;
        this.w = fz1Var;
        this.x = d17Var;
        this.t = z;
        this.u = j;
        this.y = hf5Var;
        this.z = lieVar;
    }
}
