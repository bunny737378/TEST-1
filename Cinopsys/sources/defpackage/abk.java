package defpackage;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class abk implements View.OnAttachStateChangeListener {
    public final /* synthetic */ View q;
    public final /* synthetic */ p0d t;

    public abk(View view, p0d p0dVar) {
        this.q = view;
        this.t = p0dVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.q.removeOnAttachStateChangeListener(this);
        this.t.B();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
