package defpackage;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class nk5 extends rr9 implements zj5 {
    @Override // defpackage.zj5
    public final void Q(vj5 vj5Var) {
        View viewF = dr4.F(this);
        vj5Var.e(this.q.F && dr4.F(this).hasFocusable());
        View viewFindFocus = viewF.findFocus();
        if (viewFindFocus != null) {
            vj5Var.f(pj5.a(viewFindFocus, viewF));
        }
    }
}
