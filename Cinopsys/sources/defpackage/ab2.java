package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ab2 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rke t;
    public final /* synthetic */ fz1 u;
    public final /* synthetic */ gt5 v;

    public /* synthetic */ ab2(rke rkeVar, fz1 fz1Var, gt5 gt5Var, int i, byte b) {
        this.q = b;
        this.t = rkeVar;
        this.u = fz1Var;
        this.v = gt5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        gt5 gt5Var = this.v;
        fz1 fz1Var = this.u;
        rke rkeVar = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                yy1.e(rkeVar, fz1Var, gt5Var, uu5Var, nal.K(1));
                break;
            case 1:
                ch2.b(rkeVar, fz1Var, gt5Var, uu5Var, nal.K(1));
                break;
            case 2:
                kpc.a(rkeVar, fz1Var, gt5Var, uu5Var, nal.K(1));
                break;
            case 3:
                fke.m(rkeVar, fz1Var, gt5Var, uu5Var, nal.K(1));
                break;
            default:
                h7e.F(rkeVar, fz1Var, gt5Var, uu5Var, nal.K(1));
                break;
        }
        return woiVar;
    }
}
