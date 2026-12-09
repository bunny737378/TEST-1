package defpackage;

import android.os.Handler;
import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class qo4 extends dtk implements Runnable {
    public final WeakReference E;
    public final WeakReference F;

    public qo4(TextView textView, ro4 ro4Var) {
        super((byte) 12);
        this.E = new WeakReference(textView);
        this.F = new WeakReference(ro4Var);
    }

    @Override // java.lang.Runnable
    public final void run() {
        InputFilter[] filters;
        int length;
        TextView textView = (TextView) this.E.get();
        InputFilter inputFilter = (InputFilter) this.F.get();
        if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
            return;
        }
        for (InputFilter inputFilter2 : filters) {
            if (inputFilter2 == inputFilter) {
                if (textView.isAttachedToWindow()) {
                    CharSequence text = textView.getText();
                    io4 io4VarA = io4.a();
                    if (text == null) {
                        length = 0;
                    } else {
                        io4VarA.getClass();
                        length = text.length();
                    }
                    CharSequence charSequenceH = io4VarA.h(0, length, 0, text);
                    if (text != charSequenceH) {
                        int selectionStart = Selection.getSelectionStart(charSequenceH);
                        int selectionEnd = Selection.getSelectionEnd(charSequenceH);
                        textView.setText(charSequenceH);
                        if (charSequenceH instanceof Spannable) {
                            Spannable spannable = (Spannable) charSequenceH;
                            if (selectionStart < 0) {
                                if (selectionEnd >= 0) {
                                    Selection.setSelection(spannable, selectionEnd);
                                    return;
                                }
                                return;
                            } else if (selectionEnd >= 0) {
                                Selection.setSelection(spannable, selectionStart, selectionEnd);
                                return;
                            } else {
                                Selection.setSelection(spannable, selectionStart);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }

    @Override // defpackage.dtk
    public final void y() {
        Handler handler;
        TextView textView = (TextView) this.E.get();
        if (textView == null || (handler = textView.getHandler()) == null) {
            return;
        }
        handler.post(this);
    }
}
