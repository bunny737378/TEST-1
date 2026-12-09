package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x17 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ float t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ x17(c30 c30Var, ea6 ea6Var, float f, et5 et5Var, c3a c3aVar) {
        this.q = (byte) 1;
        this.v = c30Var;
        this.w = ea6Var;
        this.t = f;
        this.u = et5Var;
        this.x = c3aVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.x;
        Object obj4 = this.w;
        Object obj5 = this.u;
        Object obj6 = this.v;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                gq4.v((String) obj6, this.t, (et5) obj5, (et5) obj4, (sr9) obj3, (uu5) obj, nal.K(1));
                break;
            case 1:
                c30 c30Var = (c30) obj6;
                ea6 ea6Var = (ea6) obj4;
                et5 et5Var = (et5) obj5;
                c3a c3aVar = (c3a) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    jhd jhdVar = khd.a;
                    sr9 sr9VarP = ttf.p(pr9.q, 48.0f);
                    boolean zG = uu5Var.g(c30Var);
                    Object objT = uu5Var.T();
                    if (zG || objT == a13.a) {
                        objT = new b24(c30Var, (byte) 6);
                        uu5Var.t0(objT);
                    }
                    sr9 sr9VarZ = ick.Z(sr9VarP, (gt5) objT);
                    long j = ((pl8) uu5Var.k(sl8.a)).a.p;
                    float f = this.t;
                    gjg.c(et5Var, n86.i(sr9VarZ, ea6Var, f, j, null, false, uu5Var, 0, 24), false, jhdVar, 0L, 0L, 0.0f, 0.0f, null, c3aVar, ul8.N(1762870001, new pf0(f, (byte) 11), uu5Var), uu5Var, 805330944, 484);
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                q6e.c((vke) obj6, (dz1) obj5, this.t, (ut5) obj4, (gt5) obj3, (uu5) obj, nal.K(1));
                break;
            default:
                ((Integer) obj2).getClass();
                jlg.f((wv0) obj6, this.t, (et5) obj5, (et5) obj4, (sr9) obj3, (uu5) obj, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ x17(vke vkeVar, dz1 dz1Var, float f, ut5 ut5Var, gt5 gt5Var, int i) {
        this.q = (byte) 2;
        this.v = vkeVar;
        this.u = dz1Var;
        this.t = f;
        this.w = ut5Var;
        this.x = gt5Var;
    }

    public /* synthetic */ x17(Object obj, float f, et5 et5Var, et5 et5Var2, sr9 sr9Var, int i, byte b) {
        this.q = b;
        this.v = obj;
        this.t = f;
        this.u = et5Var;
        this.w = et5Var2;
        this.x = sr9Var;
    }
}
