package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q6d implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ k24 t;
    public final /* synthetic */ int u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ gt5 w;
    public final /* synthetic */ sr9 x;

    public /* synthetic */ q6d(k24 k24Var, int i, boolean z, gt5 gt5Var, sr9 sr9Var) {
        this.t = k24Var;
        this.u = i;
        this.v = z;
        this.w = gt5Var;
        this.x = sr9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                aab.h(this.t, this.u, this.v, this.w, this.x, (uu5) obj, nal.K(1));
                break;
            default:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    aab.h(this.t, this.u, this.v, this.w, this.x, uu5Var, 0);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ q6d(k24 k24Var, int i, boolean z, gt5 gt5Var, sr9 sr9Var, int i2) {
        this.t = k24Var;
        this.u = i;
        this.v = z;
        this.w = gt5Var;
        this.x = sr9Var;
    }
}
