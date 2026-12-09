package defpackage;

import android.view.KeyEvent;

/* JADX INFO: loaded from: classes2.dex */
public final class ir3 implements gt5 {
    public final /* synthetic */ sj5 q;
    public final /* synthetic */ cz2 t;
    public final /* synthetic */ boolean u;

    public ir3(sj5 sj5Var, cz2 cz2Var, boolean z) {
        this.q = sj5Var;
        this.t = cz2Var;
        this.u = z;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        KeyEvent keyEvent = ((od7) obj).a;
        boolean zO = dr4.O(keyEvent);
        cz2 cz2Var = this.t;
        sj5 sj5Var = this.q;
        if (zO) {
            uj5 uj5Var = (uj5) sj5Var;
            uj5Var.h(1, true);
            if (cz2Var != null) {
                uj5Var.h(1, true);
            }
            return Boolean.TRUE;
        }
        if (!dr4.M(keyEvent) || cz2Var == null) {
            return Boolean.FALSE;
        }
        ((uj5) sj5Var).h(this.u ? 4 : 3, true);
        return Boolean.TRUE;
    }
}
