package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g7a implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ cz2 t;
    public final /* synthetic */ long u;
    public final /* synthetic */ long v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ g7a(cz2 cz2Var, cz2 cz2Var2, cz2 cz2Var3, long j, long j2) {
        this.t = cz2Var;
        this.w = cz2Var2;
        this.x = cz2Var3;
        this.u = j;
        this.v = j2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.x;
        Object obj4 = this.w;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                k2a.d((sr9) obj4, this.u, this.v, (du7) obj3, this.t, (uu5) obj, nal.K(196609));
                break;
            default:
                cz2 cz2Var = (cz2) obj4;
                cz2 cz2Var2 = (cz2) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    ick.c(r4h.a.a(wki.a(1, uu5Var)), ul8.N(969655473, new dyf(this.t, cz2Var, cz2Var2, wki.a(9, uu5Var), this.u, this.v), uu5Var), uu5Var, 56);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ g7a(sr9 sr9Var, long j, long j2, du7 du7Var, cz2 cz2Var, int i) {
        this.w = sr9Var;
        this.u = j;
        this.v = j2;
        this.x = du7Var;
        this.t = cz2Var;
    }
}
