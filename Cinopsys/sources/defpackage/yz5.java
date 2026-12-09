package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yz5 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ et5 w;

    public /* synthetic */ yz5(et5 et5Var, boolean z, boolean z2, String str) {
        this.q = (byte) 0;
        this.w = et5Var;
        this.u = z;
        this.v = z2;
        this.t = str;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        uu5 uu5Var;
        jq1 jq1VarA;
        long jG;
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    jhd jhdVar = khd.a;
                    if (this.u) {
                        uu5Var2.i0(-549821956);
                        s1b s1bVar = qr1.a;
                        zk4 zk4Var = sl8.a;
                        long j = ((pl8) uu5Var2.k(zk4Var)).a.a;
                        boolean z = this.v;
                        long jC = wl2.c(z ? 0.22f : 0.14f, j);
                        if (z) {
                            uu5Var2.i0(-1957387338);
                            jG = ((pl8) uu5Var2.k(zk4Var)).a.a;
                        } else {
                            uu5Var2.i0(-1957386871);
                            jG = rn3.G(((pl8) uu5Var2.k(zk4Var)).a.a, -72057594037927936L, 0.3f);
                        }
                        uu5Var2.r(false);
                        jq1VarA = qr1.b(jC, jG, 0L, 0L, uu5Var2, 12);
                        uu5Var = uu5Var2;
                        uu5Var.r(false);
                    } else {
                        uu5Var = uu5Var2;
                        uu5Var.i0(-549329986);
                        jq1VarA = qr1.a(uu5Var);
                        uu5Var.r(false);
                    }
                    jq1 jq1Var = jq1VarA;
                    yk6 yk6Var = x57.a;
                    rpe.j(this.w, lm9.q, false, jhdVar, jq1Var, null, null, null, null, ul8.N(-307805697, new df2(this.t, (byte) 7), uu5Var), uu5Var, 805306416, 484);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                lt4.m(this.t, this.u, this.v, this.w, (uu5) obj, nal.K(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                lt4.m(this.t, this.u, this.v, this.w, (uu5) obj, nal.K(1));
                break;
            default:
                ((Integer) obj2).getClass();
                lt4.f(this.t, this.u, this.v, this.w, (uu5) obj, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ yz5(String str, boolean z, boolean z2, et5 et5Var, int i, byte b) {
        this.q = b;
        this.t = str;
        this.u = z;
        this.v = z2;
        this.w = et5Var;
    }
}
