package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class la1 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ qb1 t;
    public final /* synthetic */ nb1 u;
    public final /* synthetic */ e81 v;
    public final /* synthetic */ float w;
    public final /* synthetic */ float x;
    public final /* synthetic */ c37 y;

    public /* synthetic */ la1(nb1 nb1Var, qb1 qb1Var, e81 e81Var, float f, float f2, c37 c37Var, int i) {
        this.q = (byte) 0;
        this.u = nb1Var;
        this.t = qb1Var;
        this.v = e81Var;
        this.w = f;
        this.x = f2;
        this.y = c37Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                hb1.e(this.u, this.t, this.v, this.w, this.x, this.y, (uu5) obj, nal.K(513));
                break;
            case 1:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    ick.c(qf2.b.a(uu5Var.k(n86.a)), ul8.N(-831387255, new la1(this.t, this.u, this.v, this.w, this.x, this.y, (byte) 2), uu5Var), uu5Var, 56);
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    qb1 qb1Var = this.t;
                    uu5Var2.f0(-99234463, qb1Var.a);
                    hb1.e(this.u, qb1Var, this.v, this.w, this.x, this.y, uu5Var2, 512);
                    uu5Var2.r(false);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ la1(qb1 qb1Var, nb1 nb1Var, e81 e81Var, float f, float f2, c37 c37Var, byte b) {
        this.q = b;
        this.t = qb1Var;
        this.u = nb1Var;
        this.v = e81Var;
        this.w = f;
        this.x = f2;
        this.y = c37Var;
    }
}
