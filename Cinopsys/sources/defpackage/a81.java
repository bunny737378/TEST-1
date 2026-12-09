package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a81 implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ long u;
    public final /* synthetic */ et5 v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    public /* synthetic */ a81(c30 c30Var, boolean z, ea6 ea6Var, long j, et5 et5Var, c3a c3aVar) {
        this.w = c30Var;
        this.t = z;
        this.x = ea6Var;
        this.u = j;
        this.v = et5Var;
        this.y = c3aVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.y;
        Object obj4 = this.x;
        Object obj5 = this.w;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                d81.d((nba) obj5, (sbk) obj4, this.u, this.t, (sr9) obj3, this.v, (uu5) obj, nal.K(1));
                break;
            case 1:
                c30 c30Var = (c30) obj5;
                ea6 ea6Var = (ea6) obj4;
                c3a c3aVar = (c3a) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    boolean zG = uu5Var.g(c30Var);
                    Object objT = uu5Var.T();
                    if (zG || objT == a13.a) {
                        objT = new b24(c30Var, (byte) 2);
                        uu5Var.t0(objT);
                    }
                    sr9 sr9VarN = pr9.q;
                    sr9 sr9VarZ = ick.Z(sr9VarN, (gt5) objT);
                    boolean z = this.t;
                    if (z) {
                        uu5Var.i0(888545761);
                        sr9VarN = n86.n(dtk.g(sr9VarN, khd.a), ea6Var, uu5Var, 0, 2);
                    } else {
                        uu5Var.i0(888546860);
                    }
                    uu5Var.r(false);
                    rpe.u(this.v, sr9VarZ.K(sr9VarN), false, null, qr1.j(this.u, -4294967296L, 0L, 0L, uu5Var, 12), z ? null : h8e.c(1.0f, wl2.c(0.6f, -4294967296L)), null, c3aVar, dok.I, uu5Var, 905969664, 172);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                a18.E(this.t, this.v, (et5) obj5, this.u, (ea6) obj4, (sr9) obj3, (uu5) obj, nal.K(196609));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ a81(nba nbaVar, sbk sbkVar, long j, boolean z, sr9 sr9Var, et5 et5Var, int i) {
        this.w = nbaVar;
        this.x = sbkVar;
        this.u = j;
        this.t = z;
        this.y = sr9Var;
        this.v = et5Var;
    }

    public /* synthetic */ a81(boolean z, et5 et5Var, et5 et5Var2, long j, ea6 ea6Var, sr9 sr9Var, int i) {
        this.t = z;
        this.v = et5Var;
        this.w = et5Var2;
        this.u = j;
        this.x = ea6Var;
        this.y = sr9Var;
    }
}
