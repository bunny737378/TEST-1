package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class op5 implements vt5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ int t;
    public final /* synthetic */ int u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ op5(jw6 jw6Var, int i, int i2, gt5 gt5Var, ut5 ut5Var) {
        this.v = jw6Var;
        this.t = i;
        this.u = i2;
        this.w = gt5Var;
        this.x = ut5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        boolean z = false;
        Object obj4 = this.x;
        Object obj5 = this.w;
        int i = this.u;
        int i2 = this.t;
        Object obj6 = this.v;
        switch (b) {
            case 0:
                y68 y68Var = (y68) obj6;
                u58 u58Var = (u58) obj5;
                ued uedVar = (ued) obj4;
                int iIntValue = ((Integer) obj).intValue();
                uu5 uu5Var = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= uu5Var.e(iIntValue) ? 4 : 2;
                }
                if (uu5Var.Y(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    int iOrdinal = y68Var.ordinal();
                    if (iOrdinal == 0) {
                        uu5Var.i0(1855158734);
                        fw4 fw4Var = u58Var.d;
                        fw4Var.getClass();
                        uu5Var.i0(1794592430);
                        ((cz2) ((z8a) fw4Var.j(uedVar)).t).n(Integer.valueOf(i2), Integer.valueOf(i + iIntValue), uu5Var, 0);
                        uu5Var.r(false);
                        uu5Var.r(false);
                    } else {
                        if (iOrdinal != 1) {
                            throw q8k.g(1855156773, uu5Var, false);
                        }
                        uu5Var.i0(1855161818);
                        fw4 fw4Var2 = u58Var.e;
                        fw4Var2.getClass();
                        vmb vmbVar = (vmb) fw4Var2.j(uedVar);
                        uu5Var.i0(-1198094772);
                        ((cz2) vmbVar.t).g(Integer.valueOf(i2), uu5Var, 0);
                        uu5Var.r(false);
                        uu5Var.r(false);
                    }
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            default:
                jw6 jw6Var = (jw6) obj6;
                gt5 gt5Var = (gt5) obj5;
                ut5 ut5Var = (ut5) obj4;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= (iIntValue3 & 8) == 0 ? uu5Var2.g(obj) : uu5Var2.i(obj) ? 4 : 2;
                }
                if (uu5Var2.Y(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    String strD0 = ual.d0(i2, uu5Var2);
                    String strD1 = ual.d0(i, uu5Var2);
                    boolean zBooleanValue = ((Boolean) gt5Var.j(obj)).booleanValue();
                    boolean zG = uu5Var2.g(ut5Var);
                    if ((iIntValue3 & 14) == 4 || ((iIntValue3 & 8) != 0 && uu5Var2.i(obj))) {
                        z = true;
                    }
                    boolean z2 = zG | z;
                    Object objT = uu5Var2.T();
                    if (z2 || objT == a13.a) {
                        objT = new hyd(ut5Var, obj, (byte) 1);
                        uu5Var2.t0(objT);
                    }
                    s6e.r(jw6Var, strD0, strD1, zBooleanValue, (gt5) objT, false, uu5Var2, 0);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
        }
    }

    public /* synthetic */ op5(y68 y68Var, u58 u58Var, ued uedVar, int i, int i2) {
        this.v = y68Var;
        this.w = u58Var;
        this.x = uedVar;
        this.t = i;
        this.u = i2;
    }
}
