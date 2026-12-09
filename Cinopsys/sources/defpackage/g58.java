package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class g58 implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ k58 t;

    public /* synthetic */ g58(k58 k58Var, byte b) {
        this.q = b;
        this.t = k58Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.q;
        k58 k58Var = this.t;
        switch (b) {
            case 0:
                dk4 dk4Var = k58Var.u;
                if (dk4Var != null) {
                    dk4Var.setListSelectionHidden(true);
                    dk4Var.requestLayout();
                }
                break;
            default:
                dk4 dk4Var2 = k58Var.u;
                if (dk4Var2 != null && dk4Var2.isAttachedToWindow() && k58Var.u.getCount() > k58Var.u.getChildCount() && k58Var.u.getChildCount() <= k58Var.E) {
                    k58Var.Q.setInputMethodMode(2);
                    k58Var.g();
                    break;
                }
                break;
        }
    }
}
