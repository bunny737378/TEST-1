package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes2.dex */
public final class kpa implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
    public final View q;
    public ViewTreeObserver t;
    public final Runnable u;

    public kpa(View view, Runnable runnable) {
        this.q = view;
        this.t = view.getViewTreeObserver();
        this.u = runnable;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean zIsAlive = this.t.isAlive();
        View view = this.q;
        if (zIsAlive) {
            this.t.removeOnPreDrawListener(this);
        } else {
            view.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view.removeOnAttachStateChangeListener(this);
        this.u.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.t = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean zIsAlive = this.t.isAlive();
        View view2 = this.q;
        if (zIsAlive) {
            this.t.removeOnPreDrawListener(this);
        } else {
            view2.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view2.removeOnAttachStateChangeListener(this);
    }
}
