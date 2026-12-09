package defpackage;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.DialogInterface;
import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public class ay4 extends DialogFragment {
    public AlertDialog q;
    public DialogInterface.OnCancelListener t;
    public AlertDialog u;

    public static ay4 a(AlertDialog alertDialog, DialogInterface.OnCancelListener onCancelListener) {
        ay4 ay4Var = new ay4();
        ual.q("Cannot display null dialog", alertDialog);
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        ay4Var.q = alertDialog;
        ay4Var.t = onCancelListener;
        return ay4Var;
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.t;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        AlertDialog alertDialog = this.q;
        if (alertDialog != null) {
            return alertDialog;
        }
        setShowsDialog(false);
        AlertDialog alertDialog2 = this.u;
        if (alertDialog2 != null) {
            return alertDialog2;
        }
        Activity activity = getActivity();
        ual.p(activity);
        AlertDialog alertDialogCreate = new AlertDialog.Builder(activity).create();
        this.u = alertDialogCreate;
        return alertDialogCreate;
    }
}
