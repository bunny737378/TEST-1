package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m8k implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ z7k t;
    public final /* synthetic */ k8k u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ l7k w;

    public /* synthetic */ m8k(z7k z7kVar, k8k k8kVar, boolean z, l7k l7kVar, byte b) {
        this.q = b;
        this.t = z7kVar;
        this.u = k8kVar;
        this.v = z;
        this.w = l7kVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((co2) obj).getClass();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var.b0();
                } else {
                    tx5 tx5Var = tx5.a;
                    vx5 vx5VarL0 = a7e.L0(tx5Var);
                    z7k z7kVar = this.t;
                    k8k k8kVar = this.u;
                    boolean z = this.v;
                    l7k l7kVar = this.w;
                    vbb.L(vx5VarL0, 1, ul8.N(-696855380, new m8k(z7kVar, k8kVar, z, l7kVar, (byte) 1), uu5Var), uu5Var, 3072, 2);
                    k2g.k(wj7.a0(a7e.L0(tx5Var), 4.0f), null, ul8.N(1985574822, new o8k(z7kVar, l7kVar, z), uu5Var), uu5Var, 384, 2);
                    a7e.p0(z7kVar.e, wj7.a0(tx5Var, 4.0f), xuh.A(k8kVar.b(), 11, false), 1, uu5Var, 3072, 0);
                }
                break;
            case 1:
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
                    z7k z7kVar2 = this.t;
                    a7e.p0(z7kVar2.b, zhd.a(), xuh.A(this.u.c(), 14, true), 1, uu5Var2, 3072, 0);
                    if (this.v) {
                        uu5Var2.i0(1853452918);
                    } else {
                        uu5Var2.i0(336882755);
                        xuh.k(z7kVar2.d, this.w, uu5Var2, 64);
                    }
                    uu5Var2.r(false);
                }
                break;
            default:
                zhd zhdVar2 = (zhd) obj;
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                zhdVar2.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= (iIntValue3 & 8) == 0 ? uu5Var3.g(zhdVar2) : uu5Var3.i(zhdVar2) ? 4 : 2;
                }
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    uu5Var3.b0();
                } else {
                    cz1.g(zhd.a(), ul8.N(-2037141432, new m8k(this.t, this.u, this.v, this.w, (byte) 0), uu5Var3), uu5Var3, 3072);
                }
                break;
        }
        return woiVar;
    }
}
