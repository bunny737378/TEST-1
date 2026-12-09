package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gac implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ lcc t;
    public final /* synthetic */ ut5 u;
    public final /* synthetic */ gt5 v;

    public /* synthetic */ gac(lcc lccVar, ut5 ut5Var, gt5 gt5Var, byte b) {
        this.q = b;
        this.t = lccVar;
        this.u = ut5Var;
        this.v = gt5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        mp4 mp4Var = mp4.q;
        lcc lccVar = this.t;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var.b0();
                } else {
                    mx6 mx6Var = lccVar.e;
                    dri.a(mx6Var == null ? mp4Var : mx6Var, this.u, this.v, leg.J0(pr9.q, 0.0f, 0.0f, 0.0f, 8.0f, 7), uu5Var, 3072);
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((qk7) obj).getClass();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var2.b0();
                } else {
                    mx6 mx6Var2 = lccVar.e;
                    dri.a(mx6Var2 == null ? mp4Var : mx6Var2, this.u, this.v, leg.J0(pr9.q, 0.0f, 0.0f, 0.0f, 8.0f, 7), uu5Var2, 3072);
                }
                break;
        }
        return woiVar;
    }
}
