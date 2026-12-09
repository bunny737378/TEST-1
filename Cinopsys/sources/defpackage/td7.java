package defpackage;

import android.view.KeyEvent;

/* JADX INFO: loaded from: classes2.dex */
public final class td7 extends rr9 implements sd7 {
    public gt5 G;
    public gt5 H;

    @Override // defpackage.sd7
    public final boolean S(KeyEvent keyEvent) {
        gt5 gt5Var = this.G;
        if (gt5Var != null) {
            return ((Boolean) gt5Var.j(new od7(keyEvent))).booleanValue();
        }
        return false;
    }

    @Override // defpackage.sd7
    public final boolean p(KeyEvent keyEvent) {
        gt5 gt5Var = this.H;
        if (gt5Var != null) {
            return ((Boolean) gt5Var.j(new od7(keyEvent))).booleanValue();
        }
        return false;
    }
}
