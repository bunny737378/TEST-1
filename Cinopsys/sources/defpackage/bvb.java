package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bvb implements vt5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ et5 u;
    public final /* synthetic */ et5 v;
    public final /* synthetic */ e4a w;

    public /* synthetic */ bvb(et5 et5Var, boolean z, et5 et5Var2, e4a e4aVar) {
        this.u = et5Var;
        this.t = z;
        this.v = et5Var2;
        this.w = e4aVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        jy1 jy1Var = a13.a;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var.b0();
                } else {
                    boolean z = this.t;
                    cz2 cz2VarN = ul8.N(-1278941071, new x10((byte) 12, z), uu5Var);
                    boolean zH = uu5Var.h(z);
                    et5 et5Var = this.u;
                    boolean zG = zH | uu5Var.g(et5Var);
                    et5 et5Var2 = this.v;
                    boolean zG2 = zG | uu5Var.g(et5Var2);
                    Object objT = uu5Var.T();
                    if (zG2 || objT == jy1Var) {
                        e72 e72Var = new e72(z, et5Var, et5Var2, this.w, (byte) 1);
                        uu5Var.t0(e72Var);
                        objT = e72Var;
                    }
                    o7g.o(cz2VarN, (et5) objT, null, d77.W, null, false, null, null, uu5Var, 3078, 500);
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var2.b0();
                } else {
                    boolean z2 = this.t;
                    e4a e4aVar = this.w;
                    if (z2) {
                        uu5Var2.i0(1434734675);
                        cz2 cz2Var = pyk.W;
                        et5 et5Var3 = this.u;
                        boolean zG3 = uu5Var2.g(et5Var3);
                        Object objT2 = uu5Var2.T();
                        if (zG3 || objT2 == jy1Var) {
                            objT2 = new pa0(et5Var3, e4aVar, (byte) 21);
                            uu5Var2.t0(objT2);
                        }
                        o7g.o(cz2Var, (et5) objT2, null, pyk.X, null, false, null, null, uu5Var2, 3078, 500);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(1435152710);
                        uu5Var2.r(false);
                    }
                    cz2 cz2Var2 = pyk.Y;
                    et5 et5Var4 = this.v;
                    boolean zG4 = uu5Var2.g(et5Var4);
                    Object objT3 = uu5Var2.T();
                    if (zG4 || objT3 == jy1Var) {
                        objT3 = new pa0(et5Var4, e4aVar, (byte) 22);
                        uu5Var2.t0(objT3);
                    }
                    o7g.o(cz2Var2, (et5) objT3, null, pyk.Z, null, false, null, null, uu5Var2, 3078, 500);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ bvb(boolean z, et5 et5Var, et5 et5Var2, e4a e4aVar) {
        this.t = z;
        this.u = et5Var;
        this.v = et5Var2;
        this.w = e4aVar;
    }
}
