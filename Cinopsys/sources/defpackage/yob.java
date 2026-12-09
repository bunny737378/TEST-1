package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class yob implements ViewTreeObserver.OnPreDrawListener {
    public final Handler q = new Handler(Looper.getMainLooper());
    public final AtomicReference t;
    public final yb0 u;
    public final yb0 v;

    public yob(View view, yb0 yb0Var, yb0 yb0Var2) {
        this.t = new AtomicReference(view);
        this.u = yb0Var;
        this.v = yb0Var2;
    }

    public static void a(View view, yb0 yb0Var, yb0 yb0Var2) {
        view.getViewTreeObserver().addOnPreDrawListener(new yob(view, yb0Var, yb0Var2));
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        View view = (View) this.t.getAndSet(null);
        if (view == null) {
            return true;
        }
        view.getViewTreeObserver().removeOnPreDrawListener(this);
        yb0 yb0Var = this.u;
        Handler handler = this.q;
        handler.post(yb0Var);
        handler.postAtFrontOfQueue(this.v);
        return true;
    }
}
