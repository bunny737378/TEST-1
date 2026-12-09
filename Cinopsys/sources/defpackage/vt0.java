package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vt0 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;

    public /* synthetic */ vt0(int i, byte b) {
        this.q = b;
        this.t = i;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.t;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((qk7) obj).getClass();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var.b0();
                } else {
                    au0.f(i, 48, 0, uu5Var, leg.J0(pr9.q, 0.0f, 6.0f, 0.0f, 0.0f, 13));
                }
                break;
            case 1:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var2.b0();
                } else {
                    String strD0 = ual.d0(i, uu5Var2);
                    zk4 zk4Var = sl8.a;
                    r4h.b(strD0, leg.I0(16.0f, 12.0f, 16.0f, 4.0f, pr9.q), ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.i, uu5Var2, 1572864, 0, 131000);
                }
                break;
            default:
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((qk7) obj).getClass();
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    uu5Var3.b0();
                } else {
                    String strValueOf = String.valueOf(i);
                    zk4 zk4Var2 = sl8.a;
                    r4h.b(strValueOf, leg.J0(pr9.q, 0.0f, 8.0f, 0.0f, 4.0f, 5), ((pl8) uu5Var3.k(zk4Var2)).a.s, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var3.k(zk4Var2)).b.m, uu5Var3, 1572912, 0, 131000);
                }
                break;
        }
        return woiVar;
    }
}
