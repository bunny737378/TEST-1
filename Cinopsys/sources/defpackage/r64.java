package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;

/* JADX INFO: loaded from: classes2.dex */
public final class r64 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ t64 q;

    public r64(t64 t64Var) {
        this.q = t64Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        t64 t64Var = this.q;
        Dialog dialog = t64Var.t0;
        if (dialog != null) {
            t64Var.onDismiss(dialog);
        }
    }
}
