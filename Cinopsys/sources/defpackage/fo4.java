package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fo4 implements Runnable {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ go4 t;

    public /* synthetic */ fo4(go4 go4Var) {
        this.t = go4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.q;
        go4 go4Var = this.t;
        switch (b) {
            case 0:
                go4Var.a.y();
                break;
            default:
                go4Var.a.x();
                break;
        }
    }

    public /* synthetic */ fo4(go4 go4Var, Throwable th) {
        this.t = go4Var;
    }
}
