package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m10 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ int u;
    public final /* synthetic */ et5 v;
    public final /* synthetic */ boolean w;

    public /* synthetic */ m10(byte b, int i, et5 et5Var, String str, boolean z) {
        this.q = b;
        this.t = str;
        this.u = i;
        this.v = et5Var;
        this.w = z;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var.b0();
                } else {
                    String str = this.t;
                    if (str != null) {
                        uu5Var.i0(-1278483830);
                        et5 et5Var = this.v;
                        m20.j(str, this.u, et5Var != null, et5Var, this.w, leg.J0(pr9.q, 0.0f, 12.0f, 0.0f, 0.0f, 13), uu5Var, 0, 0);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-1278483831);
                        uu5Var.r(false);
                    }
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var2.b0();
                } else {
                    String str2 = this.t;
                    if (str2 != null) {
                        uu5Var2.i0(677135964);
                        et5 et5Var2 = this.v;
                        m20.j(str2, this.u, et5Var2 != null, et5Var2, this.w, leg.J0(pr9.q, 0.0f, 12.0f, 0.0f, 0.0f, 13), uu5Var2, 0, 0);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(677135963);
                        uu5Var2.r(false);
                    }
                }
                break;
        }
        return woiVar;
    }
}
