package defpackage;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class rph implements tk9 {
    public uj9 q;
    public zj9 t;
    public final /* synthetic */ Toolbar u;

    public rph(Toolbar toolbar) {
        this.u = toolbar;
    }

    @Override // defpackage.tk9
    public final boolean c(qdg qdgVar) {
        return false;
    }

    @Override // defpackage.tk9
    public final boolean d() {
        return false;
    }

    @Override // defpackage.tk9
    public final boolean e(zj9 zj9Var) {
        Toolbar toolbar = this.u;
        KeyEvent.Callback callback = toolbar.A;
        if (callback instanceof uj2) {
            ((bk9) ((uj2) callback)).q.onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.A);
        toolbar.removeView(toolbar.z);
        toolbar.A = null;
        ArrayList arrayList = toolbar.W;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.t = null;
        toolbar.requestLayout();
        zj9Var.C = false;
        zj9Var.n.q(false);
        toolbar.t();
        return true;
    }

    @Override // defpackage.tk9
    public final boolean h(zj9 zj9Var) {
        Toolbar toolbar = this.u;
        toolbar.c();
        ViewParent parent = toolbar.z.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.z);
            }
            toolbar.addView(toolbar.z);
        }
        View actionView = zj9Var.getActionView();
        toolbar.A = actionView;
        this.t = zj9Var;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.A);
            }
            sph sphVarH = Toolbar.h();
            sphVarH.a = (toolbar.F & 112) | 8388611;
            sphVarH.b = (byte) 2;
            toolbar.A.setLayoutParams(sphVarH);
            toolbar.addView(toolbar.A);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((sph) childAt.getLayoutParams()).b != 2 && childAt != toolbar.q) {
                toolbar.removeViewAt(childCount);
                toolbar.W.add(childAt);
            }
        }
        toolbar.requestLayout();
        zj9Var.C = true;
        zj9Var.n.q(false);
        KeyEvent.Callback callback = toolbar.A;
        if (callback instanceof uj2) {
            ((bk9) ((uj2) callback)).q.onActionViewExpanded();
        }
        toolbar.t();
        return true;
    }

    @Override // defpackage.tk9
    public final void i() {
        if (this.t != null) {
            uj9 uj9Var = this.q;
            if (uj9Var != null) {
                int size = uj9Var.f.size();
                for (int i = 0; i < size; i++) {
                    if (this.q.getItem(i) == this.t) {
                        return;
                    }
                }
            }
            e(this.t);
        }
    }

    @Override // defpackage.tk9
    public final void k(Context context, uj9 uj9Var) {
        zj9 zj9Var;
        uj9 uj9Var2 = this.q;
        if (uj9Var2 != null && (zj9Var = this.t) != null) {
            uj9Var2.e(zj9Var);
        }
        this.q = uj9Var;
    }

    @Override // defpackage.tk9
    public final void a(uj9 uj9Var, boolean z) {
    }
}
