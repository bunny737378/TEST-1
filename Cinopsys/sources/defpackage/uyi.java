package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes2.dex */
public abstract class uyi {
    public static WindowInsets a(View view, WindowInsets windowInsets) {
        int i = izi.a;
        return view.dispatchApplyWindowInsets(windowInsets);
    }
}
