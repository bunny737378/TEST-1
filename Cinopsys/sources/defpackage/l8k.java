package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l8k implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ c8k t;
    public final /* synthetic */ l7k u;
    public final /* synthetic */ k8k v;
    public final /* synthetic */ boolean w;

    public /* synthetic */ l8k(c8k c8kVar, l7k l7kVar, k8k k8kVar, boolean z, byte b) {
        this.q = b;
        this.t = c8kVar;
        this.u = l7kVar;
        this.v = k8kVar;
        this.w = z;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                zhd zhdVar = (zhd) obj;
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                zhdVar.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= (iIntValue & 8) == 0 ? uu5Var.g(zhdVar) : uu5Var.i(zhdVar) ? 4 : 2;
                }
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                    uu5Var.b0();
                } else {
                    cz1.g(zhd.a(), ul8.N(1387061554, new l8k(this.t, this.u, this.v, this.w, (byte) 1), uu5Var), uu5Var, 3072);
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((co2) obj).getClass();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var2.b0();
                } else {
                    tx5 tx5Var = tx5.a;
                    vx5 vx5VarL0 = a7e.L0(tx5Var);
                    c8k c8kVar = this.t;
                    k8k k8kVar = this.v;
                    boolean z = this.w;
                    vbb.L(vx5VarL0, 1, ul8.N(-1071397738, new t31((Object) c8kVar, (Object) k8kVar, z, (byte) 9), uu5Var2), uu5Var2, 3072, 2);
                    vx5 vx5VarA0 = wj7.a0(a7e.L0(tx5Var), 4.0f);
                    l7k l7kVar = this.u;
                    vbb.L(vx5VarA0, 1, ul8.N(-302829171, new t31((Object) c8kVar, (Object) l7kVar, z, (byte) 10), uu5Var2), uu5Var2, 3072, 2);
                    int i = c8kVar.i;
                    uh7.j(i > 0 ? zsk.t(c8kVar.h / i, 0.0f, 1.0f) : 0.0f, a7e.V0(wj7.a0(a7e.L0(tx5Var), 5.0f), 8.0f), l7kVar.e, new mf5(-59341548789170176L), uu5Var2, 0);
                    a7e.p0(c8kVar.j, wj7.a0(tx5Var, 2.0f), xuh.A(k8kVar.b(), 10, false), 1, uu5Var2, 3072, 0);
                }
                break;
        }
        return woiVar;
    }
}
