package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final class c70 extends Button {
    public final a70 q;
    public final z80 t;
    public z70 u;
    public y80 v;

    public c70(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.buttonStyle);
        q7h.a(this, getContext());
        a70 a70Var = new a70(this);
        this.q = a70Var;
        a70Var.d(attributeSet, R.attr.buttonStyle);
        z80 z80Var = new z80(this);
        this.t = z80Var;
        z80Var.h(attributeSet, R.attr.buttonStyle);
        z80Var.b();
        getEmojiTextViewHelper().a(attributeSet, R.attr.buttonStyle);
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

    @Override // android.widget.TextView, android.view.View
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

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (r0j.c) {
            return super.getAutoSizeMaxTextSize();
        }
        z80 z80Var = this.t;
        if (z80Var != null) {
            return Math.round(z80Var.i.e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (r0j.c) {
            return super.getAutoSizeMinTextSize();
        }
        z80 z80Var = this.t;
        if (z80Var != null) {
            return Math.round(z80Var.i.d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (r0j.c) {
            return super.getAutoSizeStepGranularity();
        }
        z80 z80Var = this.t;
        if (z80Var != null) {
            return Math.round(z80Var.i.c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (r0j.c) {
            return super.getAutoSizeTextAvailableSizes();
        }
        z80 z80Var = this.t;
        return z80Var != null ? z80Var.i.f : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (r0j.c) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        z80 z80Var = this.t;
        if (z80Var != null) {
            return z80Var.i.a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return s6e.h0(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public String getFontVariationSettings() {
        return getFontVariationSettingsManager().e;
    }

    public y80 getFontVariationSettingsManager() {
        y80 y80Var = this.v;
        if (y80Var != null) {
            return y80Var;
        }
        y80 y80Var2 = new y80(this, new b70(this, (byte) 0));
        this.v = y80Var2;
        return y80Var2;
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
    public Typeface getTypeface() {
        return Build.VERSION.SDK_INT >= 26 ? getFontVariationSettingsManager().c : super.getTypeface();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        z80 z80Var = this.t;
        if (z80Var == null || r0j.c) {
            return;
        }
        z80Var.i.a();
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        z80 z80Var = this.t;
        if (z80Var != null) {
            g90 g90Var = z80Var.i;
            if (r0j.c || !g90Var.f()) {
                return;
            }
            g90Var.a();
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().b(z);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (r0j.c) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        z80 z80Var = this.t;
        if (z80Var != null) {
            z80Var.j(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (r0j.c) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        z80 z80Var = this.t;
        if (z80Var != null) {
            z80Var.k(iArr, i);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (r0j.c) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        z80 z80Var = this.t;
        if (z80Var != null) {
            z80Var.l(i);
        }
    }

    @Override // android.view.View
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
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(s6e.i0(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((hz1) getEmojiTextViewHelper().b.q).f0(inputFilterArr));
    }

    @Override // android.widget.TextView
    public final boolean setFontVariationSettings(String str) {
        return getFontVariationSettingsManager().a(str);
    }

    public void setSupportAllCaps(boolean z) {
        z80 z80Var = this.t;
        if (z80Var != null) {
            z80Var.a.setAllCaps(z);
        }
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

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        z80 z80Var = this.t;
        if (z80Var != null) {
            z80Var.i(context, i);
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        boolean z = r0j.c;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        z80 z80Var = this.t;
        if (z80Var != null) {
            g90 g90Var = z80Var.i;
            if (z || g90Var.f()) {
                return;
            }
            g90Var.g(i, f);
        }
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface) {
        if (Build.VERSION.SDK_INT < 26) {
            super.setTypeface(typeface);
            return;
        }
        y80 fontVariationSettingsManager = getFontVariationSettingsManager();
        fontVariationSettingsManager.c = typeface;
        fontVariationSettingsManager.d = typeface;
        fontVariationSettingsManager.b.accept(typeface);
    }
}
