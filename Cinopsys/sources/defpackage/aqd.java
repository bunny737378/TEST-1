package defpackage;

import android.view.ScrollFeedbackProvider;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: loaded from: classes2.dex */
public final class aqd implements bqd {
    public final ScrollFeedbackProvider q;

    public aqd(NestedScrollView nestedScrollView) {
        this.q = ScrollFeedbackProvider.createProvider(nestedScrollView);
    }

    @Override // defpackage.bqd
    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
        this.q.onScrollLimit(i, i2, i3, z);
    }

    @Override // defpackage.bqd
    public final void onScrollProgress(int i, int i2, int i3, int i4) {
        this.q.onScrollProgress(i, i2, i3, i4);
    }
}
