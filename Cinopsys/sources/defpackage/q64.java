package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;

/* JADX INFO: loaded from: classes2.dex */
public final class q64 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ t64 q;

    public q64(t64 t64Var) {
        this.q = t64Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        t64 t64Var = this.q;
        Dialog dialog = t64Var.t0;
        if (dialog != null) {
            t64Var.onCancel(dialog);
        }
    }
}
