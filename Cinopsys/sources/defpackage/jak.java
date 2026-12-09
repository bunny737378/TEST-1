package defpackage;

import android.view.Window;

/* JADX INFO: loaded from: classes2.dex */
public final class jak extends iak {
    public jak(Window window, vgl vglVar) {
        super(window, vglVar, 0);
    }

    @Override // defpackage.ick
    public final void v0(boolean z) {
        if (!z) {
            P0(16);
            return;
        }
        Window window = this.r;
        window.clearFlags(134217728);
        window.addFlags(Integer.MIN_VALUE);
        O0(16);
    }
}
