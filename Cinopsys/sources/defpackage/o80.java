package defpackage;

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* JADX INFO: loaded from: classes2.dex */
public final class o80 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ k80 q;
    public final /* synthetic */ p80 t;

    public o80(p80 p80Var, k80 k80Var) {
        this.t = p80Var;
        this.q = k80Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        ViewTreeObserver viewTreeObserver = this.t.X.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.q);
        }
    }
}
