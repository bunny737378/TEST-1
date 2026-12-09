package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ysa implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ut5 t;
    public final /* synthetic */ String u;

    public /* synthetic */ ysa(ut5 ut5Var, String str, byte b) {
        this.q = b;
        this.t = ut5Var;
        this.u = str;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        String str = this.u;
        ut5 ut5Var = this.t;
        switch (b) {
            case 0:
                ut5Var.p(c1e.z, str);
                break;
            case 1:
                ut5Var.p(c1e.y, str);
                break;
            default:
                ut5Var.p(c1e.x, str);
                break;
        }
        return woiVar;
    }
}
