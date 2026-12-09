package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class oj0 implements Runnable {
    public static Handler x;
    public final /* synthetic */ kjk w;
    public volatile int t = 1;
    public final AtomicBoolean u = new AtomicBoolean();
    public final AtomicBoolean v = new AtomicBoolean();
    public final or9 q = new or9(this, new nr9(this, 0));

    public oj0(kjk kjkVar) {
        this.w = kjkVar;
    }

    public final void a(Object obj) {
        Handler handler;
        synchronized (oj0.class) {
            handler = x;
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
                x = handler;
            }
        }
        handler.post(new zwk(this, obj, false, (byte) 6));
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.w.a();
    }
}
