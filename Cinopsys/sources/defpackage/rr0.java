package defpackage;

import android.view.View;
import android.view.autofill.AutofillManager;

/* JADX INFO: loaded from: classes2.dex */
public abstract class rr0 {
    public static void a(View view, AutofillManager autofillManager, int i, boolean z) {
        autofillManager.notifyViewVisibilityChanged(view, i, z);
    }
}
