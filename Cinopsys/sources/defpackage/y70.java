package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final class y70 extends EditText {
    public final a70 q;
    public final z80 t;
    public final t80 u;
    public final h6h v;
    public final oj8 w;
    public x70 x;
    public y80 y;

    public y70(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.editTextStyle);
        q7h.a(this, getContext());
        a70 a70Var = new a70(this);
        this.q = a70Var;
        a70Var.d(attributeSet, R.attr.editTextStyle);
        z80 z80Var = new z80(this);
        this.t = z80Var;
        z80Var.h(attributeSet, R.attr.editTextStyle);
        z80Var.b();
        t80 t80Var = new t80();
        t80Var.a = this;
        this.u = t80Var;
        this.v = new h6h();
        oj8 oj8Var = new oj8(this);
        this.w = oj8Var;
        oj8Var.s0(attributeSet, R.attr.editTextStyle);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean zIsFocusable = isFocusable();
        boolean zIsClickable = isClickable();
        boolean zIsLongClickable = isLongClickable();
        int inputType = getInputType();
        KeyListener keyListenerN0 = oj8Var.n0(keyListener);
        if (keyListenerN0 != keyListener) {
            super.setKeyListener(keyListenerN0);
            setRawInputType(inputType);
            setFocusable(zIsFocusable);
            setClickable(zIsClickable);
            setLongClickable(zIsLongClickable);
        }
    }

    private x70 getSuperCaller() {
        x70 x70Var = this.x;
        if (x70Var != null) {
            return x70Var;
        }
        x70 x70Var2 = new x70(this);
        this.x = x70Var2;
        return x70Var2;
    }

    public final m73 b(m73 m73Var) {
        this.v.getClass();
        return h6h.a(this, m73Var);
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

    @Override // android.widget.TextView
    public String getFontVariationSettings() {
        return getFontVariationSettingsManager().e;
    }

    public y80 getFontVariationSettingsManager() {
        y80 y80Var = this.y;
        if (y80Var != null) {
            return y80Var;
        }
        y80 y80Var2 = new y80(this, new b70(this, (byte) 1));
        this.y = y80Var2;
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

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : getEditableText();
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

    @Override // android.widget.TextView
    public Typeface getTypeface() {
        return Build.VERSION.SDK_INT >= 26 ? getFontVariationSettingsManager().c : super.getTypeface();
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        String[] strArrD;
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.t.getClass();
        int i = Build.VERSION.SDK_INT;
        if (i < 30 && inputConnectionOnCreateInputConnection != null) {
            xm4.d(editorInfo, getText());
        }
        hoe.S(editorInfo, inputConnectionOnCreateInputConnection, this);
        if (inputConnectionOnCreateInputConnection != null && i <= 30 && (strArrD = dzi.d(this)) != null) {
            xm4.c(editorInfo, strArrD);
            inputConnectionOnCreateInputConnection = dr4.v(inputConnectionOnCreateInputConnection, editorInfo, new cc(this, (byte) 7));
        }
        return this.w.C0(inputConnectionOnCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = Build.VERSION.SDK_INT;
        if (i < 30 || i >= 33) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        i73 h73Var;
        if (Build.VERSION.SDK_INT < 31 && dragEvent.getLocalState() == null && dzi.d(this) != null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                }
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (activity == null) {
                Log.i("ReceiveContent", "Can't handle drop: no activity: view=" + this);
            } else if (dragEvent.getAction() != 1 && dragEvent.getAction() == 3) {
                activity.requestDragAndDropPermissions(dragEvent);
                int offsetForPosition = getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
                beginBatchEdit();
                try {
                    Selection.setSelection((Spannable) getText(), offsetForPosition);
                    ClipData clipData = dragEvent.getClipData();
                    if (Build.VERSION.SDK_INT >= 31) {
                        h73Var = new h73(clipData, 3);
                    } else {
                        j73 j73Var = new j73();
                        j73Var.b = clipData;
                        j73Var.c = (byte) 3;
                        h73Var = j73Var;
                    }
                    dzi.f(this, h73Var.build());
                    return true;
                } finally {
                    endBatchEdit();
                }
            }
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        i73 h73Var;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31 || dzi.d(this) == null || !(i == 16908322 || i == 16908337)) {
            return super.onTextContextMenuItem(i);
        }
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            if (i2 >= 31) {
                h73Var = new h73(primaryClip, 1);
            } else {
                j73 j73Var = new j73();
                j73Var.b = primaryClip;
                j73Var.c = (byte) 1;
                h73Var = j73Var;
            }
            h73Var.e(i == 16908322 ? 0 : 1);
            dzi.f(this, h73Var.build());
        }
        return true;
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

    public void setEmojiCompatEnabled(boolean z) {
        this.w.G0(z);
    }

    @Override // android.widget.TextView
    public final boolean setFontVariationSettings(String str) {
        return getFontVariationSettingsManager().a(str);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.w.n0(keyListener));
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
