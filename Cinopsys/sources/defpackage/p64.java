package defpackage;

import android.view.Window;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes2.dex */
public final class p64 {
    public static final p64 a = new p64();

    public static void a(Window window, int i) {
        window.setBackgroundBlurRadius(i);
    }

    public final void b(Window window, int i) {
        if (i <= 0) {
            window.clearFlags(4);
            return;
        }
        window.addFlags(4);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.setBlurBehindRadius(i);
        window.setAttributes(attributes);
    }
}
