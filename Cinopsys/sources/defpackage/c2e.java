package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c2e implements vt5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ et5 v;

    public /* synthetic */ c2e(et5 et5Var, boolean z, boolean z2) {
        this.v = et5Var;
        this.t = z;
        this.u = z2;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        boolean z = this.u;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var.b0();
                } else {
                    ick.g(this.v, null, this.t, null, null, null, ul8.N(1275042765, new x10((byte) 20, z), uu5Var), uu5Var, 1572864, 58);
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var2.b0();
                } else if (!this.t) {
                    uu5Var2.i0(934420396);
                    m26.f(leg.J0(pr9.q, 0.0f, 0.0f, z ? m26.e : 0.0f, 0.0f, 11), ul8.N(1885842446, new k21(this.v, (byte) 9), uu5Var2), uu5Var2, 48, 0);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(934901857);
                    uu5Var2.r(false);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ c2e(boolean z, boolean z2, et5 et5Var) {
        this.t = z;
        this.u = z2;
        this.v = et5Var;
    }
}
