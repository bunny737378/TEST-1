package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lxd implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ gt5 u;
    public final /* synthetic */ sr9 v;

    public /* synthetic */ lxd(sr9 sr9Var, boolean z, gt5 gt5Var, int i) {
        this.v = sr9Var;
        this.t = z;
        this.u = gt5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        sr9 sr9Var = this.v;
        gt5 gt5Var = this.u;
        boolean z = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                syd.p(nal.K(1), gt5Var, uu5Var, sr9Var, z);
                break;
            default:
                a7e.R(nal.K(1), gt5Var, uu5Var, sr9Var, z);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ lxd(boolean z, gt5 gt5Var, sr9 sr9Var, int i) {
        this.t = z;
        this.u = gt5Var;
        this.v = sr9Var;
    }
}
