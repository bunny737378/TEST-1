package defpackage;

import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class vjd implements Executor {
    public final /* synthetic */ byte q;
    public final Object t;

    public vjd() {
        this.q = (byte) 2;
        cjk cjkVar = new cjk(Looper.getMainLooper());
        Looper.getMainLooper();
        this.t = cjkVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 0:
                ((ExecutorService) obj).execute(new ujd(runnable, (byte) 0));
                break;
            case 1:
                ((pck) obj).d.post(runnable);
                break;
            default:
                ((cjk) obj).post(runnable);
                break;
        }
    }

    public /* synthetic */ vjd(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }
}
