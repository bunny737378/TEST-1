package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes2.dex */
public final class m02 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ m02(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.q) {
            case 1:
                view.getViewTreeObserver().addOnDrawListener((ef5) this.t);
                view.removeOnAttachStateChangeListener(this);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 0:
                p02 p02Var = (p02) obj;
                ViewTreeObserver viewTreeObserver = p02Var.P;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        p02Var.P = view.getViewTreeObserver();
                    }
                    p02Var.P.removeGlobalOnLayoutListener(p02Var.A);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 1:
                view.removeOnAttachStateChangeListener(this);
                break;
            default:
                r4g r4gVar = (r4g) obj;
                ViewTreeObserver viewTreeObserver2 = r4gVar.G;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        r4gVar.G = view.getViewTreeObserver();
                    }
                    r4gVar.G.removeGlobalOnLayoutListener(r4gVar.A);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }
}
