package defpackage;

import android.os.Build;

/* JADX INFO: loaded from: classes2.dex */
public final class wak implements vak {
    public final x04 b;

    public wak() {
        this.b = Build.VERSION.SDK_INT >= 34 ? y04.q : g.E;
        bn1.h(1, 2, 4, 8, 16, 32, 64, 128);
    }
}
