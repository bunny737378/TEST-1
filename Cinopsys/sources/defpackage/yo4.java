package defpackage;

import android.os.Handler;
import android.widget.EditText;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class yo4 extends dtk implements Runnable {
    public final WeakReference E;

    public yo4(EditText editText) {
        super((byte) 12);
        this.E = new WeakReference(editText);
    }

    @Override // java.lang.Runnable
    public final void run() {
        zo4.a((EditText) this.E.get(), 1);
    }

    @Override // defpackage.dtk
    public final void y() {
        Handler handler;
        EditText editText = (EditText) this.E.get();
        if (editText == null || (handler = editText.getHandler()) == null) {
            return;
        }
        handler.post(this);
    }
}
