package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kz7 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ boolean u;

    public /* synthetic */ kz7(int i, boolean z) {
        this.q = (byte) 5;
        this.u = z;
        this.t = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        long jE;
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.t;
        boolean z = this.u;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                uh7.w(i, nal.K(1), (uu5) obj, z);
                break;
            case 1:
                ((Integer) obj2).getClass();
                uh7.w(i, nal.K(1), (uu5) obj, z);
                break;
            case 2:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    wa9 wa9VarC = tn1.c(xe8.y, false);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    pr9 pr9Var = pr9.q;
                    sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, wa9VarC);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    h3b h3bVarO = ck7.O(i, 0, uu5Var);
                    if (z) {
                        uu5Var.i0(1451477859);
                        jE = ((pl8) uu5Var.k(sl8.a)).a.s;
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(1451478750);
                        uu5Var.r(false);
                        jE = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
                    }
                    rs6.b(h3bVarO, null, ttf.p(pr9Var, 20.0f), jE, uu5Var, 440);
                    uu5Var.r(true);
                }
                break;
            case 3:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    o2e.g(aid.a, i, z, uu5Var2, 0);
                }
                break;
            case 4:
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    uu5Var3.b0();
                } else {
                    r4h.a(((pl8) uu5Var3.k(sl8.a)).b.m, ul8.N(1299692398, new kz7((byte) 3, i, z), uu5Var3), uu5Var3, 48);
                }
                break;
            default:
                ((Integer) obj2).intValue();
                a7e.t(nal.K(i | 1), (uu5) obj, z);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ kz7(byte b, int i, boolean z) {
        this.q = b;
        this.t = i;
        this.u = z;
    }

    public /* synthetic */ kz7(int i, boolean z, int i2, byte b) {
        this.q = b;
        this.t = i;
        this.u = z;
    }
}
