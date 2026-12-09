package defpackage;

import android.os.Build;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: loaded from: classes2.dex */
public final class cqd {
    public final bqd a;

    public cqd(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.a = new aqd(nestedScrollView);
        } else {
            this.a = new okb((byte) 10);
        }
    }
}
