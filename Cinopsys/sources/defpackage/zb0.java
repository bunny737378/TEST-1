package defpackage;

import android.view.ViewTreeObserver;
import com.google.firebase.perf.metrics.AppStartTrace;

/* JADX INFO: loaded from: classes.dex */
public final class zb0 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ AppStartTrace q;

    public zb0(AppStartTrace appStartTrace) {
        this.q = appStartTrace;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        this.q.L++;
    }
}
