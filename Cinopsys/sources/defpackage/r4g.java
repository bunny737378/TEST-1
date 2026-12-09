package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final class r4g extends jk9 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public kk9 C;
    public View D;
    public View E;
    public sk9 F;
    public ViewTreeObserver G;
    public boolean H;
    public boolean I;
    public int J;
    public boolean L;
    public final Context t;
    public final uj9 u;
    public final rj9 v;
    public final boolean w;
    public final int x;
    public final int y;
    public final nk9 z;
    public final k80 A = new k80(this, (byte) 3);
    public final m02 B = new m02(this, (byte) 2);
    public int K = 0;

    public r4g(Context context, uj9 uj9Var, View view, int i, boolean z) {
        this.t = context;
        this.u = uj9Var;
        this.w = z;
        this.v = new rj9(uj9Var, LayoutInflater.from(context), z, R.layout.abc_popup_menu_item_layout);
        this.y = i;
        Resources resources = context.getResources();
        this.x = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.D = view;
        this.z = new nk9(context, null, i);
        uj9Var.c(this, context);
    }

    @Override // defpackage.tk9
    public final void a(uj9 uj9Var, boolean z) {
        if (uj9Var == this.u) {
            dismiss();
            sk9 sk9Var = this.F;
            if (sk9Var != null) {
                sk9Var.a(uj9Var, z);
            }
        }
    }

    @Override // defpackage.q1f
    public final boolean b() {
        return !this.H && this.z.Q.isShowing();
    }

    @Override // defpackage.tk9
    public final boolean c(qdg qdgVar) {
        boolean z;
        if (qdgVar.hasVisibleItems()) {
            lk9 lk9Var = new lk9(this.t, qdgVar, this.E, this.w, this.y, 0);
            sk9 sk9Var = this.F;
            lk9Var.h = sk9Var;
            jk9 jk9Var = lk9Var.i;
            if (jk9Var != null) {
                jk9Var.f(sk9Var);
            }
            int size = qdgVar.f.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    z = false;
                    break;
                }
                MenuItem item = qdgVar.getItem(i);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i++;
            }
            lk9Var.g = z;
            jk9 jk9Var2 = lk9Var.i;
            if (jk9Var2 != null) {
                jk9Var2.o(z);
            }
            lk9Var.j = this.C;
            this.C = null;
            this.u.d(false);
            nk9 nk9Var = this.z;
            int width = nk9Var.x;
            int iP = nk9Var.p();
            if ((Gravity.getAbsoluteGravity(this.K, this.D.getLayoutDirection()) & 7) == 5) {
                width += this.D.getWidth();
            }
            if (!lk9Var.b()) {
                if (lk9Var.e != null) {
                    lk9Var.d(width, iP, true, true);
                }
            }
            sk9 sk9Var2 = this.F;
            if (sk9Var2 != null) {
                sk9Var2.n(qdgVar);
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.tk9
    public final boolean d() {
        return false;
    }

    @Override // defpackage.q1f
    public final void dismiss() {
        if (b()) {
            this.z.dismiss();
        }
    }

    @Override // defpackage.tk9
    public final void f(sk9 sk9Var) {
        this.F = sk9Var;
    }

    @Override // defpackage.q1f
    public final void g() {
        View view;
        if (b()) {
            return;
        }
        if (this.H || (view = this.D) == null) {
            ds.r("StandardMenuPopup cannot be used without an anchor");
            return;
        }
        this.E = view;
        nk9 nk9Var = this.z;
        e80 e80Var = nk9Var.Q;
        e80 e80Var2 = nk9Var.Q;
        e80Var.setOnDismissListener(this);
        nk9Var.H = this;
        nk9Var.P = true;
        e80Var2.setFocusable(true);
        View view2 = this.E;
        boolean z = this.G == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.G = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.A);
        }
        view2.addOnAttachStateChangeListener(this.B);
        nk9Var.G = view2;
        nk9Var.D = this.K;
        boolean z2 = this.I;
        Context context = this.t;
        rj9 rj9Var = this.v;
        if (!z2) {
            this.J = jk9.m(rj9Var, context, this.x);
            this.I = true;
        }
        nk9Var.r(this.J);
        e80Var2.setInputMethodMode(2);
        Rect rect = this.q;
        nk9Var.O = rect != null ? new Rect(rect) : null;
        nk9Var.g();
        dk4 dk4Var = nk9Var.u;
        dk4Var.setOnKeyListener(this);
        if (this.L) {
            uj9 uj9Var = this.u;
            if (uj9Var.m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) dk4Var, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(uj9Var.m);
                }
                frameLayout.setEnabled(false);
                dk4Var.addHeaderView(frameLayout, null, false);
            }
        }
        nk9Var.q(rj9Var);
        nk9Var.g();
    }

    @Override // defpackage.tk9
    public final void i() {
        this.I = false;
        rj9 rj9Var = this.v;
        if (rj9Var != null) {
            rj9Var.notifyDataSetChanged();
        }
    }

    @Override // defpackage.q1f
    public final dk4 j() {
        return this.z.u;
    }

    @Override // defpackage.jk9
    public final void n(View view) {
        this.D = view;
    }

    @Override // defpackage.jk9
    public final void o(boolean z) {
        this.v.c = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.H = true;
        this.u.d(true);
        ViewTreeObserver viewTreeObserver = this.G;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.G = this.E.getViewTreeObserver();
            }
            this.G.removeGlobalOnLayoutListener(this.A);
            this.G = null;
        }
        this.E.removeOnAttachStateChangeListener(this.B);
        kk9 kk9Var = this.C;
        if (kk9Var != null) {
            kk9Var.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // defpackage.jk9
    public final void p(int i) {
        this.K = i;
    }

    @Override // defpackage.jk9
    public final void q(int i) {
        this.z.x = i;
    }

    @Override // defpackage.jk9
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.C = (kk9) onDismissListener;
    }

    @Override // defpackage.jk9
    public final void s(boolean z) {
        this.L = z;
    }

    @Override // defpackage.jk9
    public final void t(int i) {
        this.z.m(i);
    }
}
