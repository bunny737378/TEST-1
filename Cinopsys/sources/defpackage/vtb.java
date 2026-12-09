package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vtb implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ eu0 t;
    public final /* synthetic */ gt5 u;
    public final /* synthetic */ sr9 v;
    public final /* synthetic */ gt5 w;
    public final /* synthetic */ gt5 x;
    public final /* synthetic */ cz2 y;

    public /* synthetic */ vtb(eu0 eu0Var, gt5 gt5Var, sr9 sr9Var, gt5 gt5Var2, gt5 gt5Var3, cz2 cz2Var) {
        this.t = eu0Var;
        this.u = gt5Var;
        this.v = sr9Var;
        this.w = gt5Var2;
        this.x = gt5Var3;
        this.y = cz2Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                pyk.h(this.t, this.u, this.v, this.w, this.x, this.y, (uu5) obj, nal.K(1));
                break;
            default:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    pyk.h(this.t, this.u, this.v, this.w, this.x, this.y, uu5Var, 0);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ vtb(eu0 eu0Var, gt5 gt5Var, sr9 sr9Var, gt5 gt5Var2, gt5 gt5Var3, cz2 cz2Var, int i) {
        this.t = eu0Var;
        this.u = gt5Var;
        this.v = sr9Var;
        this.w = gt5Var2;
        this.x = gt5Var3;
        this.y = cz2Var;
    }
}
