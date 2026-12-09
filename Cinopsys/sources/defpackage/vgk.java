package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.webkit.JavascriptInterface;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public final class vgk {
    public final Handler a = new Handler(Looper.getMainLooper());
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public vgk() {
        new AtomicLong(0L);
    }

    @JavascriptInterface
    public final void sendBooleanValue(final long j, final boolean z) {
        this.a.post(new Runnable(j, z) { // from class: ugk
            public final /* synthetic */ long t;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.q.b.remove(Long.valueOf(this.t)) == null) {
                    return;
                }
                w46.o();
            }
        });
    }
}
