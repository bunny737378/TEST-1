package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a9e implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ long u;
    public final /* synthetic */ int v;

    public /* synthetic */ a9e(int i, long j, String str) {
        this.q = (byte) 2;
        this.v = i;
        this.t = str;
        this.u = j;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.t;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                a7e.U((mx6) obj3, this.u, this.v, (uu5) obj, nal.K(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                a7e.U((mx6) obj3, this.u, this.v, (uu5) obj, nal.K(1));
                break;
            default:
                String str = (String) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    rg1 rg1Var = xe8.y;
                    pr9 pr9Var = pr9.q;
                    sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
                    wa9 wa9VarC = tn1.c(rg1Var, false);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarD);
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
                    rs6.b(ck7.O(this.v, 0, uu5Var), str, ttf.p(pr9Var, 16.0f), this.u, uu5Var, 392);
                    uu5Var.r(true);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ a9e(mx6 mx6Var, long j, int i, int i2, byte b) {
        this.q = b;
        this.t = mx6Var;
        this.u = j;
        this.v = i;
    }
}
