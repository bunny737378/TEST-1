package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fqe implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ cz2 t;

    public /* synthetic */ fqe(cz2 cz2Var, byte b) {
        this.q = b;
        this.t = cz2Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        cz2 cz2Var = this.t;
        switch (b) {
            case 0:
                vg8 vg8Var = (vg8) obj;
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= (iIntValue & 8) == 0 ? uu5Var.g(vg8Var) : uu5Var.i(vg8Var) ? 4 : 2;
                }
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                    uu5Var.b0();
                } else {
                    Object objT = uu5Var.T();
                    jy1 jy1Var = a13.a;
                    if (objT == jy1Var) {
                        objT = jn4.B(uu5Var);
                        uu5Var.t0(objT);
                    }
                    hc3 hc3Var = (hc3) objT;
                    Object objT2 = uu5Var.T();
                    if (objT2 == jy1Var) {
                        objT2 = new eqe(vg8Var, hc3Var);
                        uu5Var.t0(objT2);
                    }
                    eqe eqeVar = (eqe) objT2;
                    cz2Var.n(eqeVar, new iqe(eqeVar), uu5Var, 6);
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var2.b0();
                } else {
                    cz2Var.p(uu5Var2, 0);
                }
                break;
        }
        return woiVar;
    }
}
