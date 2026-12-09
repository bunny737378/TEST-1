package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ew2 implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ pw2 t;

    public /* synthetic */ ew2(pw2 pw2Var, byte b) {
        this.q = b;
        this.t = pw2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.q;
        pw2 pw2Var = this.t;
        switch (b) {
            case 0:
                pw2Var.invalidateOptionsMenu();
                break;
            default:
                pw2.l(pw2Var);
                break;
        }
    }
}
