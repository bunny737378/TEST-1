package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class me1 implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ cz2 t;

    public /* synthetic */ me1(cz2 cz2Var, byte b) {
        this.q = b;
        this.t = cz2Var;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.q;
        woi woiVar = woi.a;
        cz2 cz2Var = this.t;
        switch (b) {
            case 0:
                di0 di0Var = (di0) obj2;
                uu5 uu5Var = (uu5) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                ((ued) obj).getClass();
                di0Var.getClass();
                if ((iIntValue & 48) == 0) {
                    iIntValue |= uu5Var.g(di0Var) ? 32 : 16;
                }
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 145) != 144)) {
                    uu5Var.b0();
                } else if (di0Var.b.b != null) {
                    uu5Var.i0(248921837);
                    cz2Var.g(di0Var, uu5Var, Integer.valueOf((iIntValue >> 3) & 14));
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(248876794);
                    leg.I("", null, null, null, 0, false, 0, 0, null, uu5Var, 6, 1022);
                    uu5Var.r(false);
                }
                break;
            case 1:
                di0 di0Var2 = (di0) obj2;
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((ued) obj).getClass();
                di0Var2.getClass();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= uu5Var2.g(di0Var2) ? 32 : 16;
                }
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                    uu5Var2.b0();
                } else if (di0Var2.b.b != null) {
                    uu5Var2.i0(-791370002);
                    cz2Var.g(di0Var2, uu5Var2, Integer.valueOf((iIntValue2 >> 3) & 14));
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(-791415045);
                    leg.I("", null, null, null, 0, false, 0, 0, null, uu5Var2, 6, 1022);
                    uu5Var2.r(false);
                }
                break;
            case 2:
                Integer num = (Integer) obj;
                int iIntValue3 = num.intValue();
                uu5 uu5Var3 = (uu5) obj3;
                int iIntValue4 = ((Integer) obj4).intValue();
                ((v3g) obj2).getClass();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= uu5Var3.e(iIntValue3) ? 4 : 2;
                }
                if (!uu5Var3.Y(iIntValue4 & 1, (iIntValue4 & 131) != 130)) {
                    uu5Var3.b0();
                } else {
                    cz2Var.g(num, uu5Var3, Integer.valueOf(iIntValue4 & 14));
                }
                break;
            case 3:
                qo7 qo7Var = (qo7) obj;
                ((Integer) obj2).getClass();
                uu5 uu5Var4 = (uu5) obj3;
                int iIntValue5 = ((Integer) obj4).intValue();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= uu5Var4.g(qo7Var) ? 4 : 2;
                }
                if (!uu5Var4.Y(iIntValue5 & 1, (iIntValue5 & 131) != 130)) {
                    uu5Var4.b0();
                } else {
                    cz2Var.g(qo7Var, uu5Var4, Integer.valueOf(iIntValue5 & 14));
                }
                break;
            default:
                int iIntValue6 = ((Integer) obj).intValue();
                v3g v3gVar = (v3g) obj2;
                uu5 uu5Var5 = (uu5) obj3;
                int iIntValue7 = ((Integer) obj4).intValue();
                v3gVar.getClass();
                int i = (iIntValue7 & 6) == 0 ? (uu5Var5.e(iIntValue6) ? 4 : 2) | iIntValue7 : iIntValue7;
                if ((iIntValue7 & 48) == 0) {
                    i |= (iIntValue7 & 64) == 0 ? uu5Var5.g(v3gVar) : uu5Var5.i(v3gVar) ? 32 : 16;
                }
                if (!uu5Var5.Y(i & 1, (i & 147) != 146)) {
                    uu5Var5.b0();
                } else {
                    cz2Var.n(g9h.a.get(iIntValue6), v3gVar, uu5Var5, Integer.valueOf(i & 112));
                }
                break;
        }
        return woiVar;
    }
}
