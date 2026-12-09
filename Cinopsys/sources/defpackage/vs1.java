package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vs1 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ps1 t;

    public /* synthetic */ vs1(ps1 ps1Var, byte b) {
        this.q = b;
        this.t = ps1Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        ps1 ps1Var = this.t;
        Throwable th = (Throwable) obj;
        switch (b) {
            case 0:
                if (th != null) {
                    ps1Var.a(th);
                }
                break;
            default:
                if (th != null && !ps1Var.c()) {
                    ps1Var.a(th);
                }
                break;
        }
        return woiVar;
    }
}
