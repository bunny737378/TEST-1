package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class ef5 implements ViewTreeObserver.OnDrawListener {
    public final Handler q = new Handler(Looper.getMainLooper());
    public final AtomicReference t;
    public final yb0 u;

    public ef5(View view, yb0 yb0Var) {
        this.t = new AtomicReference(view);
        this.u = yb0Var;
    }

    public static void a(View view, yb0 yb0Var) {
        ef5 ef5Var = new ef5(view, yb0Var);
        if (Build.VERSION.SDK_INT >= 26 || (view.getViewTreeObserver().isAlive() && view.isAttachedToWindow())) {
            view.getViewTreeObserver().addOnDrawListener(ef5Var);
        } else {
            view.addOnAttachStateChangeListener(new m02(ef5Var, (byte) 1));
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        final View view = (View) this.t.getAndSet(null);
        if (view == null) {
            return;
        }
        view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: df5
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                view.getViewTreeObserver().removeOnDrawListener(this.q);
            }
        });
        this.q.postAtFrontOfQueue(this.u);
    }
}
