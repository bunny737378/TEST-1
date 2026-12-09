package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class j9l implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ vel t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ eal v;
    public final /* synthetic */ k3 w;

    public /* synthetic */ j9l(eal ealVar, vel velVar, boolean z, k3 k3Var, byte b) {
        this.q = b;
        this.t = velVar;
        this.u = z;
        this.w = k3Var;
        this.v = ealVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        byte b = this.q;
        k3 k3Var = this.w;
        boolean z = this.u;
        vel velVar = this.t;
        eal ealVar = this.v;
        switch (b) {
            case 0:
                f1l f1lVar = ealVar.v;
                if (f1lVar != null) {
                    ealVar.t0(f1lVar, z ? null : (acl) k3Var, velVar);
                    ealVar.n0();
                } else {
                    k2l k2lVar = ((f4l) ealVar.q).x;
                    f4l.m(k2lVar);
                    k2lVar.x.a("Discarding data. Failed to set user property");
                }
                break;
            default:
                f1l f1lVar2 = ealVar.v;
                if (f1lVar2 != null) {
                    ealVar.t0(f1lVar2, z ? null : (itk) k3Var, velVar);
                    ealVar.n0();
                } else {
                    k2l k2lVar2 = ((f4l) ealVar.q).x;
                    f4l.m(k2lVar2);
                    k2lVar2.x.a("Discarding data. Failed to send event to service");
                }
                break;
        }
    }
}
