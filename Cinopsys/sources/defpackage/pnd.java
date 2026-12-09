package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pnd implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ byte t;
    public final /* synthetic */ cz2 u;
    public final /* synthetic */ cz2 v;
    public final /* synthetic */ cz2 w;
    public final /* synthetic */ cz2 x;
    public final /* synthetic */ cz2 y;
    public final /* synthetic */ e9k z;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ pnd(int i, cz2 cz2Var, cz2 cz2Var2, cz2 cz2Var3, cz2 cz2Var4, j4a j4aVar, cz2 cz2Var5) {
        this.t = i;
        this.u = cz2Var;
        this.v = cz2Var2;
        this.w = cz2Var3;
        this.x = cz2Var4;
        this.z = j4aVar;
        this.y = cz2Var5;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                j4a j4aVar = (j4a) this.z;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    p7b.t(this.t, this.u, this.v, this.w, this.x, j4aVar, this.y, uu5Var, 0);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                p7b.t(this.t, this.u, this.v, this.w, this.x, this.z, this.y, (uu5) obj, nal.K(1));
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ pnd(int i, cz2 cz2Var, cz2 cz2Var2, cz2 cz2Var3, cz2 cz2Var4, e9k e9kVar, cz2 cz2Var5, int i2) {
        this.t = i;
        this.u = cz2Var;
        this.v = cz2Var2;
        this.w = cz2Var3;
        this.x = cz2Var4;
        this.z = e9kVar;
        this.y = cz2Var5;
    }
}
