package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ne1 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ di0 t;

    public /* synthetic */ ne1(di0 di0Var, byte b) {
        this.q = b;
        this.t = di0Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ued uedVar = (ued) obj;
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                uedVar.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= uu5Var.g(uedVar) ? 4 : 2;
                }
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                    uu5Var.b0();
                } else {
                    Object objT = uu5Var.T();
                    if (objT == a13.a) {
                        objT = new ta1((byte) 2);
                        uu5Var.t0(objT);
                    }
                    ck7.f(uedVar, this.t, a8e.b(pr9.q, false, (gt5) objT), uu5Var, iIntValue & 14, 0);
                }
                break;
            case 1:
                ued uedVar2 = (ued) obj;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                uedVar2.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= uu5Var2.g(uedVar2) ? 4 : 2;
                }
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    uu5Var2.b0();
                } else {
                    ck7.f(uedVar2, this.t, null, uu5Var2, iIntValue2 & 14, 2);
                }
                break;
            default:
                ued uedVar3 = (ued) obj;
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                uedVar3.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= uu5Var3.g(uedVar3) ? 4 : 2;
                }
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    uu5Var3.b0();
                } else {
                    ck7.f(uedVar3, this.t, null, uu5Var3, iIntValue3 & 14, 2);
                }
                break;
        }
        return woiVar;
    }
}
