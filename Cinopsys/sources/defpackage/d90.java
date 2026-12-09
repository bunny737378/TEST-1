package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes2.dex */
public class d90 extends TextView {
    public final a70 q;
    public final z80 t;
    public final t80 u;
    public z70 v;
    public boolean w;
    public ztk x;
    public Future y;
    public y80 z;

    public d90(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.w = false;
        this.x = null;
        q7h.a(this, getContext());
        a70 a70Var = new a70(this);
        this.q = a70Var;
        a70Var.d(attributeSet, i);
        z80 z80Var = new z80(this);
        this.t = z80Var;
        z80Var.h(attributeSet, i);
        z80Var.b();
        t80 t80Var = new t80();
        t80Var.a = this;
        this.u = t80Var;
        getEmojiTextViewHelper().a(attributeSet, i);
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
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public String getFontVariationSettings() {
        return getFontVariationSettingsManager().e;
    }

    public y80 getFontVariationSettingsManager() {
        y80 y80Var = this.z;
        if (y80Var != null) {
            return y80Var;
        }
        y80 y80Var2 = new y80(this, new b70(this, (byte) 2));
        this.z = y80Var2;
        return y80Var2;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public a90 getSuperCaller() {
        ztk ztkVar = this.x;
        if (ztkVar != null) {
            return ztkVar;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            c90 c90Var = new c90(this);
            this.x = c90Var;
            return c90Var;
        }
        if (i >= 28) {
            b90 b90Var = new b90(this);
            this.x = b90Var;
            return b90Var;
        }
        if (i < 26) {
            return ztkVar;
        }
        ztk ztkVar2 = new ztk((Object) this, (byte) 6);
        this.x = ztkVar2;
        return ztkVar2;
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
    public CharSequence getText() {
        Future future = this.y;
        if (future != null) {
            try {
                this.y = null;
                if (future.get() != null) {
                    throw new ClassCastException();
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                s6e.I(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        t80 t80Var;
        if (Build.VERSION.SDK_INT >= 28 || (t80Var = this.u) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = t80Var.b;
        return textClassifier == null ? bs.s(t80Var.a) : textClassifier;
    }

    public epb getTextMetricsParamsCompat() {
        return s6e.I(this);
    }

    @Override // android.widget.TextView
    public Typeface getTypeface() {
        return Build.VERSION.SDK_INT >= 26 ? getFontVariationSettingsManager().c : super.getTypeface();
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.t.getClass();
        if (Build.VERSION.SDK_INT < 30 && inputConnectionOnCreateInputConnection != null) {
            xm4.d(editorInfo, getText());
        }
        hoe.S(editorInfo, inputConnectionOnCreateInputConnection, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = Build.VERSION.SDK_INT;
        if (i < 30 || i >= 33 || !onCheckIsTextEditor()) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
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

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        Future future = this.y;
        if (future != null) {
            try {
                this.y = null;
                if (future.get() != null) {
                    throw new ClassCastException();
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                s6e.I(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        super.onMeasure(i, i2);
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

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i != 0 ? rpe.O(context, i) : null, i2 != 0 ? rpe.O(context, i2) : null, i3 != 0 ? rpe.O(context, i3) : null, i4 != 0 ? rpe.O(context, i4) : null);
        z80 z80Var = this.t;
        if (z80Var != null) {
            z80Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i != 0 ? rpe.O(context, i) : null, i2 != 0 ? rpe.O(context, i2) : null, i3 != 0 ? rpe.O(context, i3) : null, i4 != 0 ? rpe.O(context, i4) : null);
        z80 z80Var = this.t;
        if (z80Var != null) {
            z80Var.b();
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
    public void setFirstBaselineToTopHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().j(i);
        } else {
            s6e.a0(this, i);
        }
    }

    @Override // android.widget.TextView
    public final boolean setFontVariationSettings(String str) {
        return getFontVariationSettingsManager().a(str);
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().g(i);
        } else {
            s6e.b0(this, i);
        }
    }

    @Override // android.widget.TextView
    public final void setLineHeight(int i, float f) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 34) {
            getSuperCaller().l(i, f);
        } else if (i2 >= 34) {
            o4.u(this, i, f);
        } else {
            s6e.c0(this, Math.round(TypedValue.applyDimension(i, f, getResources().getDisplayMetrics())));
        }
    }

    public void setPrecomputedText(fpb fpbVar) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        s6e.I(this);
        throw null;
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
    public void setTextClassifier(TextClassifier textClassifier) {
        t80 t80Var;
        if (Build.VERSION.SDK_INT >= 28 || (t80Var = this.u) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            t80Var.b = textClassifier;
        }
    }

    public void setTextFuture(Future<fpb> future) {
        this.y = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(epb epbVar) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = epbVar.b;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i = 1;
        if (textDirectionHeuristic2 != textDirectionHeuristic3 && textDirectionHeuristic2 != (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            if (textDirectionHeuristic2 == TextDirectionHeuristics.ANYRTL_LTR) {
                i = 2;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LTR) {
                i = 3;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.RTL) {
                i = 4;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LOCALE) {
                i = 5;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic) {
                i = 6;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic3) {
                i = 7;
            }
        }
        setTextDirection(i);
        getPaint().set(epbVar.a);
        setBreakStrategy(epbVar.c);
        setHyphenationFrequency(epbVar.d);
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
    public final void setTypeface(Typeface typeface, int i) {
        if (this.w) {
            return;
        }
        if (typeface != null && i > 0) {
            Context context = getContext();
            s06 s06Var = gki.a;
            if (context == null) {
                ds.i("Context cannot be null");
                return;
            }
            typeface = Typeface.create(typeface, i);
        }
        this.w = true;
        try {
            super.setTypeface(typeface, i);
        } finally {
            this.w = false;
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i) {
        s6e.c0(this, i);
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface) {
        if (Build.VERSION.SDK_INT >= 26) {
            y80 fontVariationSettingsManager = getFontVariationSettingsManager();
            fontVariationSettingsManager.c = typeface;
            fontVariationSettingsManager.d = typeface;
            fontVariationSettingsManager.b.accept(typeface);
            return;
        }
        super.setTypeface(typeface);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        z80 z80Var = this.t;
        if (z80Var != null) {
            z80Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        z80 z80Var = this.t;
        if (z80Var != null) {
            z80Var.b();
        }
    }

    public d90(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }
}
