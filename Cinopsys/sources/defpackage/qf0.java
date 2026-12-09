package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qf0 implements vt5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ float t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ qf0(float f, String str, mg0 mg0Var, dw6 dw6Var, e4a e4aVar) {
        this.t = f;
        this.u = str;
        this.v = mg0Var;
        this.w = dw6Var;
        this.x = e4aVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        pr9 pr9Var = pr9.q;
        woi woiVar = woi.a;
        Object obj4 = this.x;
        Object obj5 = this.w;
        Object obj6 = this.v;
        Object obj7 = this.u;
        switch (b) {
            case 0:
                String str = (String) obj7;
                mg0 mg0Var = (mg0) obj6;
                dw6 dw6Var = (dw6) obj5;
                e4a e4aVar = (e4a) obj4;
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var.b0();
                } else {
                    m26.f(leg.J0(pr9.q, 0.0f, 0.0f, this.t, 0.0f, 11), ul8.N(-689082705, new vh((Object) str, (Object) mg0Var, (Object) dw6Var, e4aVar, (byte) 3), uu5Var), uu5Var, 48, 0);
                }
                break;
            case 1:
                vke vkeVar = (vke) obj7;
                dz1 dz1Var = (dz1) obj6;
                ut5 ut5Var = (ut5) obj5;
                gt5 gt5Var = (gt5) obj4;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= uu5Var2.h(zBooleanValue) ? 4 : 2;
                }
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    uu5Var2.b0();
                } else if (!zBooleanValue) {
                    uu5Var2.i0(-1135814597);
                    q6e.c(vkeVar, dz1Var, this.t, ut5Var, gt5Var, uu5Var2, 0);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(-1135946192);
                    sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
                    wa9 wa9VarC = tn1.c(xe8.y, false);
                    int iHashCode = Long.hashCode(uu5Var2.U);
                    scb scbVarM = uu5Var2.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarD);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(ci7.l0);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(akd.y, uu5Var2, wa9VarC);
                    tl8.P(akd.x, uu5Var2, scbVarM);
                    tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var2);
                    tl8.P(akd.w, uu5Var2, sr9VarF0);
                    r4c.a(null, 0L, 0.0f, 0L, 0, 0.0f, uu5Var2, 0, 63);
                    uu5Var2.r(true);
                    uu5Var2.r(false);
                }
                break;
            default:
                m9 m9Var = (m9) obj7;
                kpi kpiVar = (kpi) obj6;
                nb1 nb1Var = (nb1) obj5;
                mpi mpiVar = (mpi) obj4;
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    uu5Var3.b0();
                } else {
                    boolean z = kpiVar.b.a0() && ((Boolean) kpiVar.b.t.getValue()).booleanValue();
                    boolean zI = uu5Var3.i(mpiVar);
                    Object objT = uu5Var3.T();
                    if (zI || objT == a13.a) {
                        ogb ogbVar = new ogb(0, mpiVar, mpi.class, "close", "close()V", 0, (byte) 25);
                        uu5Var3.t0(ogbVar);
                        objT = ogbVar;
                    }
                    jpi.b(m9Var, z, nb1Var, (et5) ((fu5) objT), leg.J0(leg.H0(pr9Var, this.t, 0.0f, 2), 0.0f, 16.0f, 0.0f, 10.0f, 5), uu5Var3, 0);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ qf0(m9 m9Var, kpi kpiVar, nb1 nb1Var, mpi mpiVar, float f) {
        this.u = m9Var;
        this.v = kpiVar;
        this.w = nb1Var;
        this.x = mpiVar;
        this.t = f;
    }

    public /* synthetic */ qf0(vke vkeVar, dz1 dz1Var, float f, ut5 ut5Var, gt5 gt5Var) {
        this.u = vkeVar;
        this.v = dz1Var;
        this.t = f;
        this.w = ut5Var;
        this.x = gt5Var;
    }
}
