package defpackage;

import android.widget.PopupWindow;

/* JADX INFO: loaded from: classes2.dex */
public final class kk9 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ lk9 q;

    public kk9(lk9 lk9Var) {
        this.q = lk9Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.q.c();
    }
}
