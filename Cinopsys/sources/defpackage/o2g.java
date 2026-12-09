package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public final class o2g implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ p2g q;
    public final /* synthetic */ View t;

    public o2g(p2g p2gVar, View view) {
        this.q = p2gVar;
        this.t = view;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        if (((q2g) this.q.u).a()) {
            return false;
        }
        this.t.getViewTreeObserver().removeOnPreDrawListener(this);
        return true;
    }
}
