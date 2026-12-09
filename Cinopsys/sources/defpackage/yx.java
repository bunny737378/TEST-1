package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yx implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ et5 t;

    public /* synthetic */ yx(et5 et5Var, byte b) {
        this.q = b;
        this.t = et5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.q;
        et5 et5Var = this.t;
        switch (b) {
            case 0:
                et5Var.b();
                break;
            case 1:
                et5Var.b();
                break;
            default:
                try {
                    et5Var.b();
                } catch (Exception e) {
                    leg.g0(t8k.a.a, "Widget scheduler task failed", e);
                    return;
                }
                break;
        }
    }
}
