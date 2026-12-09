package defpackage;

import android.view.ActionProvider;

/* JADX INFO: loaded from: classes2.dex */
public final class ak9 implements ActionProvider.VisibilityListener {
    public ztk a;
    public final ActionProvider b;

    public ak9(dk9 dk9Var, ActionProvider actionProvider) {
        this.b = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        ztk ztkVar = this.a;
        if (ztkVar != null) {
            uj9 uj9Var = ((zj9) ztkVar.t).n;
            uj9Var.h = true;
            uj9Var.q(true);
        }
    }
}
