package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.PopupWindow;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ViewStubCompat;
import com.cinopsys.movieshows.R;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class o70 implements Window.Callback {
    public final Window.Callback q;
    public boolean t;
    public boolean u;
    public boolean v;
    public final /* synthetic */ t70 w;

    public o70(t70 t70Var, Window.Callback callback) {
        this.w = t70Var;
        if (callback != null) {
            this.q = callback;
        } else {
            ds.i("Window callback may not be null");
            throw null;
        }
    }

    public final void a(Window.Callback callback) {
        try {
            this.t = true;
            callback.onContentChanged();
        } finally {
            this.t = false;
        }
    }

    public final boolean b(int i, Menu menu) {
        return this.q.onMenuOpened(i, menu);
    }

    public final void c(int i, Menu menu) {
        this.q.onPanelClosed(i, menu);
    }

    public final void d(List list, Menu menu, int i) {
        qqh.m(this.q, list, menu, i);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.q.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z = this.u;
        Window.Callback callback = this.q;
        if (z) {
            return callback.dispatchKeyEvent(keyEvent);
        }
        return this.w.y(keyEvent) || callback.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        if (!this.q.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            t70 t70Var = this.w;
            t70Var.D();
            b9k b9kVar = t70Var.F;
            if (b9kVar == null || !b9kVar.h(keyCode, keyEvent)) {
                s70 s70Var = t70Var.c0;
                if (s70Var == null || !t70Var.I(s70Var, keyEvent.getKeyCode(), keyEvent)) {
                    if (t70Var.c0 == null) {
                        s70 s70VarC = t70Var.C(0);
                        t70Var.J(s70VarC, keyEvent);
                        boolean zI = t70Var.I(s70VarC, keyEvent.getKeyCode(), keyEvent);
                        s70VarC.k = false;
                        if (!zI) {
                        }
                    }
                    return false;
                }
                s70 s70Var2 = t70Var.c0;
                if (s70Var2 != null) {
                    s70Var2.l = true;
                    return true;
                }
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.q.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.q.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.q.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        this.q.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        this.q.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.q.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        if (this.t) {
            this.q.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0 || (menu instanceof uj9)) {
            return this.q.onCreatePanelMenu(i, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i) {
        return this.q.onCreatePanelView(i);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.q.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        return this.q.onMenuItemSelected(i, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i, Menu menu) {
        b(i, menu);
        if (i == 108) {
            t70 t70Var = this.w;
            t70Var.D();
            b9k b9kVar = t70Var.F;
            if (b9kVar != null) {
                b9kVar.c(true);
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        if (this.v) {
            this.q.onPanelClosed(i, menu);
            return;
        }
        c(i, menu);
        t70 t70Var = this.w;
        if (i == 108) {
            t70Var.D();
            b9k b9kVar = t70Var.F;
            if (b9kVar != null) {
                b9kVar.c(false);
                return;
            }
            return;
        }
        if (i == 0) {
            s70 s70VarC = t70Var.C(i);
            if (s70VarC.m) {
                t70Var.w(s70VarC, false);
            }
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z) {
        bs.w(this.q, z);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        uj9 uj9Var = menu instanceof uj9 ? (uj9) menu : null;
        if (i == 0 && uj9Var == null) {
            return false;
        }
        if (uj9Var != null) {
            uj9Var.x(true);
        }
        boolean zOnPreparePanel = this.q.onPreparePanel(i, view, menu);
        if (uj9Var != null) {
            uj9Var.x(false);
        }
        return zOnPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        uj9 uj9Var = this.w.C(0).h;
        if (uj9Var != null) {
            d(list, uj9Var, i);
        } else {
            d(list, menu, i);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return this.q.onSearchRequested(searchEvent);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.q.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        this.q.onWindowFocusChanged(z);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
        ViewGroup viewGroup;
        t70 t70Var = this.w;
        Context context = t70Var.C;
        if (i != 0) {
            return this.q.onWindowStartingActionMode(callback, i);
        }
        gi giVar = new gi(context, callback);
        ke keVar = t70Var.L;
        if (keVar != null) {
            keVar.a();
        }
        j27 j27Var = new j27(t70Var, giVar);
        t70Var.D();
        b9k b9kVar = t70Var.F;
        if (b9kVar != null) {
            t70Var.L = b9kVar.m(j27Var);
        }
        if (t70Var.L == null) {
            e0j e0jVar = t70Var.P;
            if (e0jVar != null) {
                e0jVar.b();
            }
            ke keVar2 = t70Var.L;
            if (keVar2 != null) {
                keVar2.a();
            }
            byte b = 1;
            byte b2 = 0;
            if (t70Var.M == null) {
                if (t70Var.Y) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = context.getTheme();
                    theme.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = context.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        ea3 ea3Var = new ea3(context, 0);
                        ea3Var.getTheme().setTo(themeNewTheme);
                        context = ea3Var;
                    }
                    t70Var.M = new ActionBarContextView(context);
                    PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, R.attr.actionModePopupWindowStyle);
                    t70Var.N = popupWindow;
                    aab.p0(popupWindow);
                    t70Var.N.setContentView(t70Var.M);
                    t70Var.N.setWidth(-1);
                    context.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
                    t70Var.M.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                    t70Var.N.setHeight(-2);
                    t70Var.O = new m70(t70Var, b2);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) t70Var.R.findViewById(R.id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        t70Var.D();
                        b9k b9kVar2 = t70Var.F;
                        Context contextE = b9kVar2 != null ? b9kVar2.e() : null;
                        if (contextE != null) {
                            context = contextE;
                        }
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(context));
                        t70Var.M = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (t70Var.M != null) {
                e0j e0jVar2 = t70Var.P;
                if (e0jVar2 != null) {
                    e0jVar2.b();
                }
                t70Var.M.e();
                o4g o4gVar = new o4g(t70Var.M.getContext(), t70Var.M, j27Var);
                if (j27Var.B(o4gVar, o4gVar.d())) {
                    o4gVar.i();
                    t70Var.M.c(o4gVar);
                    t70Var.L = o4gVar;
                    boolean z = t70Var.Q && (viewGroup = t70Var.R) != null && viewGroup.isLaidOut();
                    ActionBarContextView actionBarContextView = t70Var.M;
                    if (z) {
                        actionBarContextView.setAlpha(0.0f);
                        e0j e0jVarA = dzi.a(t70Var.M);
                        e0jVarA.a(1.0f);
                        t70Var.P = e0jVarA;
                        e0jVarA.d(new l70(t70Var, b));
                    } else {
                        actionBarContextView.setAlpha(1.0f);
                        t70Var.M.setVisibility(0);
                        if (t70Var.M.getParent() instanceof View) {
                            View view = (View) t70Var.M.getParent();
                            WeakHashMap weakHashMap = dzi.a;
                            view.requestApplyInsets();
                        }
                    }
                    if (t70Var.N != null) {
                        t70Var.D.getDecorView().post(t70Var.O);
                    }
                } else {
                    t70Var.L = null;
                }
            }
            t70Var.L();
            t70Var.L = t70Var.L;
        }
        t70Var.L();
        ke keVar3 = t70Var.L;
        if (keVar3 != null) {
            return giVar.b(keVar3);
        }
        return null;
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.q.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }
}
