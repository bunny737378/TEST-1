package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sfb implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ float v;

    public /* synthetic */ sfb(float f, String str, boolean z) {
        this.q = (byte) 2;
        this.t = z;
        this.u = str;
        this.v = f;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        float f = this.v;
        woi woiVar = woi.a;
        Object obj3 = this.u;
        boolean z = this.t;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                vbb.o(z, (et5) obj3, f, (uu5) obj, nal.K(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                vbb.f(z, (et5) obj3, f, (uu5) obj, nal.K(1));
                break;
            default:
                String str = (String) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    t5h t5hVarA = t5h.a(((pl8) uu5Var.k(sl8.a)).b.g, 0L, 0L, null, null, 0L, new wie(wl2.c(0.6f, -72057594037927936L), 1065353216L, 4.0f), 0L, null, null, 0, 16769023);
                    pr9 pr9Var = pr9.q;
                    float f2 = this.v;
                    if (!z) {
                        uu5Var.i0(-1400576703);
                        r4h.b(str, ttf.f(leg.J0(pr9Var, f2, 0.0f, 0.0f, 0.0f, 14), 0.7f), 0L, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, t5hVarA, uu5Var, 0, 24960, 110588);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-1401095829);
                        m26.d(str, ttf.A(ttf.f(leg.J0(pr9Var, f2, 0.0f, 0.0f, 0.0f, 14), 0.7f), 2), t5hVarA, null, uu5Var, 0, 8);
                        uu5Var.r(false);
                    }
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ sfb(boolean z, et5 et5Var, float f, int i, byte b) {
        this.q = b;
        this.t = z;
        this.u = et5Var;
        this.v = f;
    }
}
