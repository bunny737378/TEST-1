package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n8k implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ b8k t;
    public final /* synthetic */ k8k u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ l7k w;

    public /* synthetic */ n8k(b8k b8kVar, k8k k8kVar, boolean z, l7k l7kVar, byte b) {
        this.q = b;
        this.t = b8kVar;
        this.u = k8kVar;
        this.v = z;
        this.w = l7kVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        String str;
        byte b = this.q;
        woi woiVar = woi.a;
        byte b2 = 11;
        tx5 tx5Var = tx5.a;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((co2) obj).getClass();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var.b0();
                } else {
                    vx5 vx5VarL0 = a7e.L0(tx5Var);
                    b8k b8kVar = this.t;
                    k8k k8kVar = this.u;
                    vbb.L(vx5VarL0, 1, ul8.N(-196845812, new dne(b8kVar, k8kVar, this.w, (byte) 14), uu5Var), uu5Var, 3072, 2);
                    a7e.p0(b8kVar.b, wj7.a0(tx5Var, 2.0f), xuh.A(k8kVar.c(), 14, true), 1, uu5Var, 3072, 0);
                    if (this.v || (str = b8kVar.f) == null || xcg.X0(str)) {
                        uu5Var.i0(1183497274);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(1183376188);
                        a7e.p0(b8kVar.f, wj7.a0(tx5Var, 2.0f), xuh.A(k8kVar.b(), 11, false), 2, uu5Var, 3072, 0);
                        uu5Var.r(false);
                    }
                }
                break;
            default:
                zhd zhdVar = (zhd) obj;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                zhdVar.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= (iIntValue2 & 8) == 0 ? uu5Var2.g(zhdVar) : uu5Var2.i(zhdVar) ? 4 : 2;
                }
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    uu5Var2.b0();
                } else {
                    vx5 vx5VarA0 = wj7.a0(zhd.a(), 2.0f);
                    b8k b8kVar2 = this.t;
                    k8k k8kVar2 = this.u;
                    boolean z = this.v;
                    l7k l7kVar = this.w;
                    cz1.g(vx5VarA0, ul8.N(-124378968, new n8k(b8kVar2, k8kVar2, z, l7kVar, (byte) 0), uu5Var2), uu5Var2, 3072);
                    if (!b8kVar2.g) {
                        uu5Var2.i0(-1310818320);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(-1311214252);
                        k2g.k(a7e.V0(tx5Var, 84.0f), tm.e, ul8.N(161705451, new d9h(l7kVar, b8kVar2, b2), uu5Var2), uu5Var2, 384, 0);
                        uu5Var2.r(false);
                    }
                }
                break;
        }
        return woiVar;
    }
}
