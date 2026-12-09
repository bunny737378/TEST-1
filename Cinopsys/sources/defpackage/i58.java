package defpackage;

import android.widget.AbsListView;

/* JADX INFO: loaded from: classes2.dex */
public final class i58 implements AbsListView.OnScrollListener {
    public final /* synthetic */ k58 a;

    public i58(k58 k58Var) {
        this.a = k58Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        k58 k58Var = this.a;
        g58 g58Var = k58Var.I;
        e80 e80Var = k58Var.Q;
        if (i != 1 || e80Var.getInputMethodMode() == 2 || e80Var.getContentView() == null) {
            return;
        }
        k58Var.M.removeCallbacks(g58Var);
        g58Var.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
