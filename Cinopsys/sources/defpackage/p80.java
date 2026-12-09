package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final class p80 extends k58 implements r80 {
    public CharSequence T;
    public m80 U;
    public final Rect V;
    public int W;
    public final /* synthetic */ s80 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p80(s80 s80Var, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle);
        this.X = s80Var;
        this.V = new Rect();
        this.G = s80Var;
        this.P = true;
        this.Q.setFocusable(true);
        this.H = new n80(this);
    }

    @Override // defpackage.r80
    public final CharSequence f() {
        return this.T;
    }

    @Override // defpackage.r80
    public final void i(CharSequence charSequence) {
        this.T = charSequence;
    }

    @Override // defpackage.r80
    public final void n(int i) {
        this.W = i;
    }

    @Override // defpackage.r80
    public final void o(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        e80 e80Var = this.Q;
        boolean zIsShowing = e80Var.isShowing();
        s();
        e80Var.setInputMethodMode(2);
        g();
        dk4 dk4Var = this.u;
        dk4Var.setChoiceMode(1);
        dk4Var.setTextDirection(i);
        dk4Var.setTextAlignment(i2);
        s80 s80Var = this.X;
        int selectedItemPosition = s80Var.getSelectedItemPosition();
        dk4 dk4Var2 = this.u;
        if (e80Var.isShowing() && dk4Var2 != null) {
            dk4Var2.setListSelectionHidden(false);
            dk4Var2.setSelection(selectedItemPosition);
            if (dk4Var2.getChoiceMode() != 0) {
                dk4Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (zIsShowing || (viewTreeObserver = s80Var.getViewTreeObserver()) == null) {
            return;
        }
        k80 k80Var = new k80(this, (byte) 1);
        viewTreeObserver.addOnGlobalLayoutListener(k80Var);
        e80Var.setOnDismissListener(new o80(this, k80Var));
    }

    @Override // defpackage.k58, defpackage.r80
    public final void q(ListAdapter listAdapter) {
        super.q(listAdapter);
        this.U = (m80) listAdapter;
    }

    public final void s() {
        int i;
        e80 e80Var = this.Q;
        Drawable background = e80Var.getBackground();
        s80 s80Var = this.X;
        Rect rect = s80Var.z;
        if (background != null) {
            background.getPadding(rect);
            boolean z = r0j.a;
            i = s80Var.getLayoutDirection() == 1 ? rect.right : -rect.left;
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = s80Var.getPaddingLeft();
        int paddingRight = s80Var.getPaddingRight();
        int width = s80Var.getWidth();
        int i2 = s80Var.y;
        if (i2 == -2) {
            int iA = s80Var.a(this.U, e80Var.getBackground());
            int i3 = (s80Var.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (iA > i3) {
                iA = i3;
            }
            r(Math.max(iA, (width - paddingLeft) - paddingRight));
        } else if (i2 == -1) {
            r((width - paddingLeft) - paddingRight);
        } else {
            r(i2);
        }
        boolean z2 = r0j.a;
        this.x = s80Var.getLayoutDirection() == 1 ? (((width - paddingRight) - this.w) - this.W) + i : paddingLeft + this.W + i;
    }
}
