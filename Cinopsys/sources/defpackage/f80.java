package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final class f80 extends RadioButton {
    public final g70 q;
    public final a70 t;
    public final z80 u;
    public z70 v;

    public f80(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.radioButtonStyle);
        q7h.a(this, getContext());
        g70 g70Var = new g70(this);
        this.q = g70Var;
        g70Var.c(attributeSet, R.attr.radioButtonStyle);
        a70 a70Var = new a70(this);
        this.t = a70Var;
        a70Var.d(attributeSet, R.attr.radioButtonStyle);
        z80 z80Var = new z80(this);
        this.u = z80Var;
        z80Var.h(attributeSet, R.attr.radioButtonStyle);
        getEmojiTextViewHelper().a(attributeSet, R.attr.radioButtonStyle);
    }

    private z70 getEmojiTextViewHelper() {
        z70 z70Var = this.v;
        if (z70Var != null) {
            return z70Var;
        }
        z70 z70Var2 = new z70(this);
        this.v = z70Var2;
        return z70Var2;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        a70 a70Var = this.t;
        if (a70Var != null) {
            a70Var.a();
        }
        z80 z80Var = this.u;
        if (z80Var != null) {
            z80Var.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        a70 a70Var = this.t;
        if (a70Var != null) {
            return a70Var.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        a70 a70Var = this.t;
        if (a70Var != null) {
            return a70Var.c();
        }
        return null;
    }

    public ColorStateList getSupportButtonTintList() {
        g70 g70Var = this.q;
        if (g70Var != null) {
            return g70Var.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        g70 g70Var = this.q;
        if (g70Var != null) {
            return g70Var.b;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.u.f();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.u.g();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().b(z);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        a70 a70Var = this.t;
        if (a70Var != null) {
            a70Var.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        a70 a70Var = this.t;
        if (a70Var != null) {
            a70Var.f(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        g70 g70Var = this.q;
        if (g70Var != null) {
            if (g70Var.e) {
                g70Var.e = false;
            } else {
                g70Var.e = true;
                g70Var.a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        z80 z80Var = this.u;
        if (z80Var != null) {
            z80Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        z80 z80Var = this.u;
        if (z80Var != null) {
            z80Var.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((hz1) getEmojiTextViewHelper().b.q).f0(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        a70 a70Var = this.t;
        if (a70Var != null) {
            a70Var.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        a70 a70Var = this.t;
        if (a70Var != null) {
            a70Var.i(mode);
        }
    }

    public void setSupportButtonTintList(ColorStateList colorStateList) {
        g70 g70Var = this.q;
        if (g70Var != null) {
            g70Var.a = colorStateList;
            g70Var.c = true;
            g70Var.a();
        }
    }

    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        g70 g70Var = this.q;
        if (g70Var != null) {
            g70Var.b = mode;
            g70Var.d = true;
            g70Var.a();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        z80 z80Var = this.u;
        z80Var.m(colorStateList);
        z80Var.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        z80 z80Var = this.u;
        z80Var.n(mode);
        z80Var.b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(rpe.O(getContext(), i));
    }
}
