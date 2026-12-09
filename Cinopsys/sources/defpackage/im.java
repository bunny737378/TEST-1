package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class im implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ float t;
    public final /* synthetic */ Object u;

    public /* synthetic */ im(float f, cz2 cz2Var, int i) {
        this.t = f;
        this.u = cz2Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        float f = this.t;
        woi woiVar = woi.a;
        Object obj3 = this.u;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                pm.b(f, (cz2) obj3, (uu5) obj, nal.K(385));
                break;
            case 1:
                et5 et5Var = (et5) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    m26.f(leg.J0(pr9.q, this.t, 0.0f, 0.0f, 0.0f, 14), ul8.N(-214388006, new k21(et5Var, (byte) 11), uu5Var), uu5Var, 48, 0);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                g9h.f((mke) obj3, f, (uu5) obj, nal.K(49));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ im(float f, et5 et5Var) {
        this.t = f;
        this.u = et5Var;
    }

    public /* synthetic */ im(mke mkeVar, float f, int i) {
        this.u = mkeVar;
        this.t = f;
    }
}
