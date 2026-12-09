package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i26 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ t5h u;

    public /* synthetic */ i26(String str, t5h t5hVar, byte b) {
        this.q = b;
        this.t = str;
        this.u = t5hVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    r4h.b(this.t, null, 0L, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, this.u, uu5Var, 0, 24960, 110590);
                }
                break;
            case 1:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    boolean zBooleanValue = ((Boolean) uu5Var2.k(n86.a)).booleanValue();
                    String str = this.t;
                    t5h t5hVar = this.u;
                    if (!zBooleanValue) {
                        uu5Var2.i0(1306164847);
                        r4h.b(str, null, ((pl8) uu5Var2.k(sl8.a)).a.o, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var2, 0, 0, 131066);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(1305796412);
                        m26.d(str, leg.J0(pr9.q, m26.e, 0.0f, 0.0f, 0.0f, 14), t5h.a(t5hVar, ((pl8) uu5Var2.k(sl8.a)).a.o, 0L, null, null, 0L, null, 0L, null, null, 0, 16777214), null, uu5Var2, 0, 8);
                        uu5Var2.r(false);
                    }
                }
                break;
            case 2:
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    uu5Var3.b0();
                } else {
                    leg.I(this.t, null, this.u, null, 2, false, 1, 0, null, uu5Var3, 1597440, 938);
                }
                break;
            default:
                uu5 uu5Var4 = (uu5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    uu5Var4.b0();
                } else {
                    r4h.c(op2.b(this.t, uu5Var4), ttf.f(pr9.q, 1.0f), ((pl8) uu5Var4.k(sl8.a)).a.s, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, this.u, uu5Var4, 48, 0, 262136);
                }
                break;
        }
        return woiVar;
    }
}
