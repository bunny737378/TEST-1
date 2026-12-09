package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o8k implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ z7k t;
    public final /* synthetic */ l7k u;
    public final /* synthetic */ boolean v;

    public /* synthetic */ o8k(z7k z7kVar, l7k l7kVar, boolean z) {
        this.t = z7kVar;
        this.u = l7kVar;
        this.v = z;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        z7k z7kVar = this.t;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    xuh.f(z7kVar.f, this.u, this.v, a7e.L0(tx5.a), uu5Var, 64);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                xuh.d(z7kVar, this.u, this.v, (uu5) obj, nal.K(65));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ o8k(z7k z7kVar, l7k l7kVar, boolean z, int i) {
        this.t = z7kVar;
        this.u = l7kVar;
        this.v = z;
    }
}
