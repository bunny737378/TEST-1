package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hj6 implements yt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt5 t;
    public final /* synthetic */ gt5 u;

    public /* synthetic */ hj6(gt5 gt5Var, gt5 gt5Var2, byte b) {
        this.q = b;
        this.t = gt5Var;
        this.u = gt5Var2;
    }

    @Override // defpackage.yt5
    public final Object o(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        byte b = this.q;
        woi woiVar = woi.a;
        pr9 pr9Var = pr9.q;
        et5 et5Var = null;
        jy1 jy1Var = a13.a;
        gt5 gt5Var = this.u;
        gt5 gt5Var2 = this.t;
        switch (b) {
            case 0:
                qk7 qk7Var = (qk7) obj;
                ((Integer) obj2).getClass();
                qh9 qh9Var = (qh9) obj3;
                ja4 ja4Var = (ja4) obj4;
                uu5 uu5Var = (uu5) obj5;
                int iIntValue = ((Integer) obj6).intValue();
                qk7Var.getClass();
                qh9Var.getClass();
                ja4Var.getClass();
                if (gt5Var2 == null) {
                    uu5Var.i0(-1508624462);
                } else {
                    uu5Var.i0(-1508624461);
                    boolean zG = uu5Var.g(gt5Var2) | uu5Var.i(qh9Var);
                    Object objT = uu5Var.T();
                    if (zG || objT == jy1Var) {
                        objT = new mi6(gt5Var2, qh9Var, (byte) 0);
                        uu5Var.t0(objT);
                    }
                    et5Var = (et5) objT;
                }
                uu5Var.r(false);
                et5 et5Var2 = et5Var;
                sr9 sr9VarK = ttf.f(pr9Var, 1.0f).K(et9.a(qk7Var, true));
                boolean zG2 = uu5Var.g(gt5Var) | uu5Var.i(qh9Var);
                Object objT2 = uu5Var.T();
                if (zG2 || objT2 == jy1Var) {
                    objT2 = new mi6(gt5Var, qh9Var, (byte) 1);
                    uu5Var.t0(objT2);
                }
                hd9.a(qh9Var, true, ja4Var, (et5) objT2, sr9VarK, et5Var2, uu5Var, ((iIntValue >> 6) & 14) | 48 | ((iIntValue >> 3) & 896));
                break;
            default:
                qk7 qk7Var2 = (qk7) obj;
                ((Integer) obj2).getClass();
                qh9 qh9Var2 = (qh9) obj3;
                ja4 ja4Var2 = (ja4) obj4;
                uu5 uu5Var2 = (uu5) obj5;
                int iIntValue2 = ((Integer) obj6).intValue();
                qk7Var2.getClass();
                qh9Var2.getClass();
                ja4Var2.getClass();
                if (gt5Var2 == null) {
                    uu5Var2.i0(-535298889);
                } else {
                    uu5Var2.i0(-535298888);
                    boolean zG3 = uu5Var2.g(gt5Var2) | uu5Var2.i(qh9Var2);
                    Object objT3 = uu5Var2.T();
                    if (zG3 || objT3 == jy1Var) {
                        objT3 = new mi6(gt5Var2, qh9Var2, (byte) 2);
                        uu5Var2.t0(objT3);
                    }
                    et5Var = (et5) objT3;
                }
                uu5Var2.r(false);
                et5 et5Var3 = et5Var;
                sr9 sr9VarK2 = ttf.f(pr9Var, 1.0f).K(et9.a(qk7Var2, true));
                boolean zG4 = uu5Var2.g(gt5Var) | uu5Var2.i(qh9Var2);
                Object objT4 = uu5Var2.T();
                if (zG4 || objT4 == jy1Var) {
                    objT4 = new mi6(gt5Var, qh9Var2, (byte) 3);
                    uu5Var2.t0(objT4);
                }
                hd9.a(qh9Var2, false, ja4Var2, (et5) objT4, sr9VarK2, et5Var3, uu5Var2, ((iIntValue2 >> 6) & 14) | 48 | ((iIntValue2 >> 3) & 896));
                break;
        }
        return woiVar;
    }
}
