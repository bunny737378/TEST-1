package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;

/* JADX INFO: loaded from: classes2.dex */
public class z60 extends AutoCompleteTextView {
    public static final int[] v = {R.attr.popupBackground};
    public final a70 q;
    public final z80 t;
    public final oj8 u;

    public z60(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, com.cinopsys.movieshows.R.attr.autoCompleteTextViewStyle);
        q7h.a(this, getContext());
        fsc fscVarN = fsc.n(getContext(), attributeSet, v, com.cinopsys.movieshows.R.attr.autoCompleteTextViewStyle);
        if (((TypedArray) fscVarN.u).hasValue(0)) {
            setDropDownBackgroundDrawable(fscVarN.g(0));
        }
        fscVarN.p();
        a70 a70Var = new a70(this);
        this.q = a70Var;
        a70Var.d(attributeSet, com.cinopsys.movieshows.R.attr.autoCompleteTextViewStyle);
        z80 z80Var = new z80(this);
        this.t = z80Var;
        z80Var.h(attributeSet, com.cinopsys.movieshows.R.attr.autoCompleteTextViewStyle);
        z80Var.b();
        oj8 oj8Var = new oj8(this);
        this.u = oj8Var;
        oj8Var.s0(attributeSet, com.cinopsys.movieshows.R.attr.autoCompleteTextViewStyle);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean zIsFocusable = super.isFocusable();
        boolean zIsClickable = super.isClickable();
        boolean zIsLongClickable = super.isLongClickable();
        int inputType = super.getInputType();
        KeyListener keyListenerN0 = oj8Var.n0(keyListener);
        if (keyListenerN0 != keyListener) {
            super.setKeyListener(keyListenerN0);
            super.setRawInputType(inputType);
            super.setFocusable(zIsFocusable);
            super.setClickable(zIsClickable);
            super.setLongClickable(zIsLongClickable);
        }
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
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return s6e.h0(super.getCustomSelectionActionModeCallback());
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

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        hoe.S(editorInfo, inputConnectionOnCreateInputConnection, this);
        return this.u.C0(inputConnectionOnCreateInputConnection, editorInfo);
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
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(s6e.i0(callback, this));
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(rpe.O(getContext(), i));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.u.G0(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.u.n0(keyListener));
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

    public z60(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
