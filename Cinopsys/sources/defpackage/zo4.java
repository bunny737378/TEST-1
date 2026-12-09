package defpackage;

import android.text.Editable;
import android.text.Selection;
import android.text.TextWatcher;
import android.widget.EditText;

/* JADX INFO: loaded from: classes2.dex */
public final class zo4 implements TextWatcher {
    public final EditText q;
    public yo4 t;
    public boolean u = true;
    public int v;
    public int w;

    public zo4(EditText editText) {
        this.q = editText;
    }

    public static void a(EditText editText, int i) {
        int length;
        if (i == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            io4 io4VarA = io4.a();
            if (editableText == null) {
                length = 0;
            } else {
                io4VarA.getClass();
                length = editableText.length();
            }
            io4VarA.h(0, length, 0, editableText);
            if (selectionStart < 0) {
                if (selectionEnd >= 0) {
                    Selection.setSelection(editableText, selectionEnd);
                }
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else {
                Selection.setSelection(editableText, selectionStart);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        EditText editText = this.q;
        if (!editText.isInEditMode() && this.u && io4.d()) {
            int i = this.v;
            int i2 = this.w;
            if (i2 > 0) {
                int iC = io4.a().c();
                if (iC != 0) {
                    if (iC == 1) {
                        io4.a().h(i, i2 + i, 0, editable);
                        return;
                    } else if (iC != 3) {
                        return;
                    }
                }
                io4 io4VarA = io4.a();
                yo4 yo4Var = this.t;
                if (yo4Var == null) {
                    yo4Var = new yo4(editText);
                    this.t = yo4Var;
                }
                io4VarA.i(yo4Var);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.v = i;
        this.w = i3;
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
