package defpackage;

import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes2.dex */
public final class i0j implements ViewTreeObserver.OnPreDrawListener {
    public boolean q;
    public final /* synthetic */ j0j t;
    public final /* synthetic */ ViewTreeObserver u;
    public final /* synthetic */ fy1 v;

    public i0j(j0j j0jVar, ViewTreeObserver viewTreeObserver, fy1 fy1Var) {
        this.t = j0jVar;
        this.u = viewTreeObserver;
        this.v = fy1Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        j0j j0jVar = this.t;
        wsf size = j0jVar.getSize();
        if (size != null) {
            ViewTreeObserver viewTreeObserver = this.u;
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this);
            } else {
                ((nzc) j0jVar).a().getViewTreeObserver().removeOnPreDrawListener(this);
            }
            if (!this.q) {
                this.q = true;
                this.v.f(size);
            }
        }
        return true;
    }
}
