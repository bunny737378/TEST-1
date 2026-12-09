package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes2.dex */
public final class m2g implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ y9e q;
    public final /* synthetic */ View t;

    public m2g(y9e y9eVar, View view) {
        this.q = y9eVar;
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
