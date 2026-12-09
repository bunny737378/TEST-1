package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class iz7 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ long u;
    public final /* synthetic */ String v;

    public /* synthetic */ iz7(String str, long j, String str2, byte b) {
        this.q = b;
        this.t = str;
        this.u = j;
        this.v = str2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        pr9 pr9Var = pr9.q;
        switch (b) {
            case 0:
                String str = this.v;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z30 z30Var = new z30();
                    String str2 = this.t;
                    if (str2.length() > 0) {
                        z30Var.d(str2.concat(": "));
                    }
                    int i = z30Var.i(new f2g(this.u, 0L, po5.z, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65530));
                    try {
                        z30Var.d(str);
                        z30Var.g(i);
                        b40 b40VarJ = z30Var.j();
                        zk4 zk4Var = sl8.a;
                        r4h.c(b40VarJ, leg.G0(pr9Var, 12.0f, 6.0f), ((pl8) uu5Var.k(zk4Var)).a.s, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, ((pl8) uu5Var.k(zk4Var)).b.n, uu5Var, 48, 0, 262136);
                    } catch (Throwable th) {
                        z30Var.g(i);
                        throw th;
                    }
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            default:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    sr9 sr9VarG0 = leg.G0(pr9Var, 14.0f, 8.0f);
                    xhd xhdVarA = uhd.a(new ee0(6.0f, true, new ds()), xe8.E, uu5Var2, 54);
                    int iHashCode = Long.hashCode(uu5Var2.U);
                    scb scbVarM = uu5Var2.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarG0);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(ci7.l0);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(akd.y, uu5Var2, xhdVarA);
                    tl8.P(akd.x, uu5Var2, scbVarM);
                    tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var2);
                    tl8.P(akd.w, uu5Var2, sr9VarF0);
                    zk4 zk4Var2 = sl8.a;
                    t5h t5hVar = ((pl8) uu5Var2.k(zk4Var2)).b.m;
                    po5 po5Var = po5.z;
                    String str3 = this.t;
                    long j = this.u;
                    r4h.b(str3, null, j, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var2, 1572864, 0, 131002);
                    r4h.b(this.v, null, wl2.c(0.7f, j), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var2)).b.n, uu5Var2, 0, 0, 131066);
                    uu5Var2.r(true);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
        }
    }
}
