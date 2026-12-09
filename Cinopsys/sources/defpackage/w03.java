package defpackage;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;

/* JADX INFO: loaded from: classes2.dex */
public final class w03 implements Runnable, ComponentCallbacks2, ViewTreeObserver.OnWindowFocusChangeListener, ViewTreeObserver.OnGlobalLayoutListener, AccessibilityManager.AccessibilityStateChangeListener, AccessibilityManager.TouchExplorationStateChangeListener {
    public final /* synthetic */ x03 q;

    public w03(x03 x03Var) {
        this.q = x03Var;
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z) {
        x03 x03Var = this.q;
        x03Var.m = z;
        if (z) {
            x03Var.o = null;
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.q.f(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        x03 x03Var = this.q;
        if (x03Var.A) {
            x03Var.A = false;
            lp7 lp7Var = x03Var.x;
            bf0 bf0Var = x03Var.B;
            f4b f4bVar = lp7Var.b;
            if (f4bVar != null) {
                f4bVar.setValue(bf0Var.b());
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        x03 x03Var = this.q;
        x03Var.g.a.clear();
        fbd fbdVar = x03Var.h;
        synchronized (fbdVar) {
            fbdVar.a.c();
        }
        p56 p56Var = x03Var.i;
        if (p56Var != null) {
            synchronized (p56Var.a) {
                p56Var.b.a();
            }
        }
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        x03 x03Var = this.q;
        x03Var.n = z;
        if (z && x03Var.m) {
            x03Var.o = null;
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        x03 x03Var = this.q;
        x03Var.g.a.clear();
        fbd fbdVar = x03Var.h;
        synchronized (fbdVar) {
            fbdVar.a.c();
        }
        p56 p56Var = x03Var.i;
        if (p56Var != null) {
            synchronized (p56Var.a) {
                p56Var.b.a();
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        this.q.x.c.setValue(Boolean.valueOf(z));
    }

    @Override // java.lang.Runnable
    public final void run() {
        x03 x03Var = this.q;
        AccessibilityManager accessibilityManager = x03Var.l.a;
        boolean z = false;
        if (x03Var.z <= 0) {
            x03Var.D = false;
            accessibilityManager.removeAccessibilityStateChangeListener(this);
            accessibilityManager.removeTouchExplorationStateChangeListener(this);
            return;
        }
        x03Var.D = true;
        boolean zIsEnabled = accessibilityManager.isEnabled();
        x03Var.m = zIsEnabled;
        if (zIsEnabled && accessibilityManager.isTouchExplorationEnabled()) {
            z = true;
        }
        x03Var.n = z;
        if (x03Var.m) {
            x03Var.o = null;
        }
        accessibilityManager.addAccessibilityStateChangeListener(this);
        accessibilityManager.addTouchExplorationStateChangeListener(this);
    }
}
