package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final class f70 extends CheckedTextView {
    public final g70 q;
    public final a70 t;
    public final z80 u;
    public z70 v;

    public f70(Context context, AttributeSet attributeSet) {
        int resourceId;
        int resourceId2;
        super(context, attributeSet, R.attr.checkedTextViewStyle);
        q7h.a(this, getContext());
        z80 z80Var = new z80(this);
        this.u = z80Var;
        z80Var.h(attributeSet, R.attr.checkedTextViewStyle);
        z80Var.b();
        a70 a70Var = new a70(this);
        this.t = a70Var;
        a70Var.d(attributeSet, R.attr.checkedTextViewStyle);
        this.q = new g70(this);
        Context context2 = getContext();
        int[] iArr = ppc.l;
        fsc fscVarN = fsc.n(context2, attributeSet, iArr, R.attr.checkedTextViewStyle);
        TypedArray typedArray = (TypedArray) fscVarN.u;
        dzi.g(this, getContext(), iArr, attributeSet, (TypedArray) fscVarN.u, R.attr.checkedTextViewStyle);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    setCheckMarkDrawable(rpe.O(getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (typedArray.hasValue(0)) {
                        setCheckMarkDrawable(rpe.O(getContext(), resourceId));
                    }
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                setCheckMarkDrawable(rpe.O(getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                setCheckMarkTintList(fscVarN.f(2));
            }
            if (typedArray.hasValue(3)) {
                setCheckMarkTintMode(zh4.b(typedArray.getInt(3, -1), null));
            }
            fscVarN.p();
            getEmojiTextViewHelper().a(attributeSet, R.attr.checkedTextViewStyle);
        } catch (Throwable th) {
            fscVarN.p();
            throw th;
        }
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

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        z80 z80Var = this.u;
        if (z80Var != null) {
            z80Var.b();
        }
        a70 a70Var = this.t;
        if (a70Var != null) {
            a70Var.a();
        }
        g70 g70Var = this.q;
        if (g70Var != null) {
            g70Var.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return s6e.h0(super.getCustomSelectionActionModeCallback());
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

    public ColorStateList getSupportCheckMarkTintList() {
        g70 g70Var = this.q;
        if (g70Var != null) {
            return g70Var.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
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

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        hoe.S(editorInfo, inputConnectionOnCreateInputConnection, this);
        return inputConnectionOnCreateInputConnection;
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

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        g70 g70Var = this.q;
        if (g70Var != null) {
            if (g70Var.e) {
                g70Var.e = false;
            } else {
                g70Var.e = true;
                g70Var.b();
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

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(s6e.i0(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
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

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        g70 g70Var = this.q;
        if (g70Var != null) {
            g70Var.a = colorStateList;
            g70Var.c = true;
            g70Var.b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        g70 g70Var = this.q;
        if (g70Var != null) {
            g70Var.b = mode;
            g70Var.d = true;
            g70Var.b();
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

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        z80 z80Var = this.u;
        if (z80Var != null) {
            z80Var.i(context, i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(rpe.O(getContext(), i));
    }
}
