package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.ToggleButton;

/* JADX INFO: loaded from: classes2.dex */
public final class h90 extends ToggleButton {
    public final a70 q;
    public final z80 t;
    public z70 u;

    public h90(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.buttonStyleToggle);
        q7h.a(this, getContext());
        a70 a70Var = new a70(this);
        this.q = a70Var;
        a70Var.d(attributeSet, R.attr.buttonStyleToggle);
        z80 z80Var = new z80(this);
        this.t = z80Var;
        z80Var.h(attributeSet, R.attr.buttonStyleToggle);
        getEmojiTextViewHelper().a(attributeSet, R.attr.buttonStyleToggle);
    }

    private z70 getEmojiTextViewHelper() {
        z70 z70Var = this.u;
        if (z70Var != null) {
            return z70Var;
        }
        z70 z70Var2 = new z70(this);
        this.u = z70Var2;
        return z70Var2;
    }

    @Override // android.widget.ToggleButton, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        a70 a70Var = this.q;
        if (a70Var != null) {
            a70Var.a();
        }
        z80 z80Var = this.t;
        if (z80Var != null) {
            z80Var.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        a70 a70Var = this.q;
        if (a70Var != null) {
            return a70Var.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        a70 a70Var = this.q;
        if (a70Var != null) {
            return a70Var.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.t.f();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.t.g();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().b(z);
    }

    @Override // android.widget.ToggleButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        a70 a70Var = this.q;
        if (a70Var != null) {
            a70Var.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        a70 a70Var = this.q;
        if (a70Var != null) {
            a70Var.f(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        z80 z80Var = this.t;
        if (z80Var != null) {
            z80Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        z80 z80Var = this.t;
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
        a70 a70Var = this.q;
        if (a70Var != null) {
            a70Var.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        a70 a70Var = this.q;
        if (a70Var != null) {
            a70Var.i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        z80 z80Var = this.t;
        z80Var.m(colorStateList);
        z80Var.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        z80 z80Var = this.t;
        z80Var.n(mode);
        z80Var.b();
    }
}
