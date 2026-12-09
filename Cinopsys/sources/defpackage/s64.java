package defpackage;

import android.app.Dialog;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class s64 extends ayc {
    public final /* synthetic */ byte u = 1;
    public final /* synthetic */ iq5 v;

    public s64(t64 t64Var, s64 s64Var) {
        this.v = t64Var;
    }

    @Override // defpackage.ayc
    public final View R(int i) {
        byte b = this.u;
        iq5 iq5Var = this.v;
        switch (b) {
            case 0:
                Dialog dialog = ((t64) iq5Var).t0;
                if (dialog != null) {
                    return dialog.findViewById(i);
                }
                return null;
            default:
                throw new IllegalStateException("Fragment " + iq5Var + " does not have a view");
        }
    }

    @Override // defpackage.ayc
    public final boolean T() {
        switch (this.u) {
            case 0:
                return ((t64) this.v).x0;
            default:
                return false;
        }
    }

    public s64(iq5 iq5Var) {
        this.v = iq5Var;
    }
}
