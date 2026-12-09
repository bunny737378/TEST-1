package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public abstract class xyi {
    public static hak a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        hak hakVarC = hak.c(rootWindowInsets, null);
        eak eakVar = hakVarC.a;
        eakVar.y(hakVarC);
        View rootView = view.getRootView();
        eakVar.d(rootView);
        eakVar.p(rootView);
        eakVar.q();
        return hakVarC;
    }
}
