package defpackage;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;

/* JADX INFO: loaded from: classes2.dex */
public class agg extends t64 {
    public AlertDialog A0;
    public AlertDialog y0;
    public DialogInterface.OnCancelListener z0;

    public static agg a0(AlertDialog alertDialog, DialogInterface.OnCancelListener onCancelListener) {
        agg aggVar = new agg();
        ual.q("Cannot display null dialog", alertDialog);
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        aggVar.y0 = alertDialog;
        aggVar.z0 = onCancelListener;
        return aggVar;
    }

    @Override // defpackage.t64
    public final Dialog Z() {
        AlertDialog alertDialog = this.y0;
        if (alertDialog != null) {
            return alertDialog;
        }
        this.p0 = false;
        AlertDialog alertDialog2 = this.A0;
        if (alertDialog2 != null) {
            return alertDialog2;
        }
        kq5 kq5Var = this.K;
        Context context = kq5Var == null ? null : kq5Var.v;
        ual.p(context);
        AlertDialog alertDialogCreate = new AlertDialog.Builder(context).create();
        this.A0 = alertDialogCreate;
        return alertDialogCreate;
    }

    public final void b0(wq5 wq5Var, String str) {
        this.v0 = false;
        this.w0 = true;
        wq5Var.getClass();
        iv0 iv0Var = new iv0(wq5Var);
        iv0Var.o = true;
        iv0Var.g(0, this, str);
        iv0Var.e(false);
    }

    @Override // defpackage.t64, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.z0;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }
}
