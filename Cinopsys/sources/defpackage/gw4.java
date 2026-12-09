package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gw4 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ mxc t;
    public final /* synthetic */ v2 u;
    public final /* synthetic */ tdb v;
    public final /* synthetic */ k3b w;
    public final /* synthetic */ gt5 x;
    public final /* synthetic */ d5g y;
    public final /* synthetic */ ut5 z;

    public /* synthetic */ gw4(mxc mxcVar, v2 v2Var, tdb tdbVar, k3b k3bVar, gt5 gt5Var, d5g d5gVar, ut5 ut5Var, int i, byte b) {
        this.q = b;
        this.t = mxcVar;
        this.u = v2Var;
        this.v = tdbVar;
        this.w = k3bVar;
        this.x = gt5Var;
        this.y = d5gVar;
        this.z = ut5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(196609);
                qw4.n(this.t, this.u, this.v, this.w, this.x, this.y, this.z, (uu5) obj, iK);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(196609);
                qw4.j(this.t, this.u, this.v, this.w, this.x, this.y, this.z, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }
}
