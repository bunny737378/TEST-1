package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class exa implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ pxa t;
    public final /* synthetic */ gt5 u;
    public final /* synthetic */ e4a v;
    public final /* synthetic */ e4a w;

    public /* synthetic */ exa(pxa pxaVar, gt5 gt5Var, e4a e4aVar, e4a e4aVar2, byte b) {
        this.q = b;
        this.t = pxaVar;
        this.u = gt5Var;
        this.v = e4aVar;
        this.w = e4aVar2;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        gt5 gt5Var = null;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var.b0();
                } else {
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    pr9 pr9Var = pr9.q;
                    sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, bo2VarA);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    pxa pxaVar = this.t;
                    pxaVar.getClass();
                    v76.d(Boolean.FALSE, null, ayc.o0(300, 0, null, 6), "historyLoading", ul8.N(1661095165, new exa(pxaVar, this.u, this.v, this.w, (byte) 1), uu5Var), uu5Var, 27648, 2);
                    bvc.s(pr9Var, 20.0f, uu5Var, true);
                }
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= uu5Var2.h(zBooleanValue) ? 4 : 2;
                }
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    uu5Var2.b0();
                } else if (!zBooleanValue) {
                    uu5Var2.i0(-926893944);
                    pxa pxaVar2 = this.t;
                    mx6 mx6Var = pxaVar2.H;
                    v30 v30Var = pxaVar2.a;
                    ut5 ut5Var = (ut5) this.v.getValue();
                    wt5 wt5Var = (wt5) this.w.getValue();
                    if (pxaVar2.L) {
                        uu5Var2.i0(-926462238);
                        gt5 gt5Var2 = this.u;
                        boolean zG = uu5Var2.g(gt5Var2);
                        Object objT = uu5Var2.T();
                        if (zG || objT == a13.a) {
                            objT = new u65(gt5Var2, (byte) 11);
                            uu5Var2.t0(objT);
                        }
                        gt5Var = (gt5) objT;
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(-926327295);
                        uu5Var2.r(false);
                    }
                    n7b.l(mx6Var, ut5Var, wt5Var, gt5Var, v30Var, null, uu5Var2, 0);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(-927059422);
                    n7b.i(0, uu5Var2, null);
                    uu5Var2.r(false);
                }
                break;
        }
        return woiVar;
    }
}
