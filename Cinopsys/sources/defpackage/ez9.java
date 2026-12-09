package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ez9 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ v2 t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ gt5 v;
    public final /* synthetic */ gt5 w;

    public /* synthetic */ ez9(v2 v2Var, boolean z, gt5 gt5Var, gt5 gt5Var2, int i, byte b) {
        this.q = b;
        this.t = v2Var;
        this.u = z;
        this.v = gt5Var;
        this.w = gt5Var2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(1);
                xg7.v(this.t, this.u, this.v, this.w, (uu5) obj, iK);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(1);
                xg7.v(this.t, this.u, this.v, this.w, (uu5) obj, iK2);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iK3 = nal.K(1);
                c6e.e(this.t, this.u, this.v, this.w, (uu5) obj, iK3);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK4 = nal.K(1);
                c6e.e(this.t, this.u, this.v, this.w, (uu5) obj, iK4);
                break;
        }
        return woiVar;
    }
}
