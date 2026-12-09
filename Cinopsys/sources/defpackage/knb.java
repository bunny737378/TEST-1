package defpackage;

import android.view.WindowManager;

/* JADX INFO: loaded from: classes2.dex */
public final class knb {
    public static final knb a = new knb();

    public final void a(WindowManager.LayoutParams layoutParams, int i) {
        if (i > 0) {
            layoutParams.flags |= 4;
        } else {
            layoutParams.flags &= -5;
        }
        layoutParams.setBlurBehindRadius(i);
    }
}
