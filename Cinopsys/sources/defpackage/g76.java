package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes2.dex */
public final class g76 implements Executor {
    public final /* synthetic */ byte q;
    public final Handler t;

    public g76(Looper looper) {
        this.q = (byte) 0;
        this.t = new cjk(looper, (byte) 3);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.q;
        Handler handler = this.t;
        switch (b) {
            case 0:
                ((cjk) handler).post(runnable);
                return;
            case 1:
                runnable.getClass();
                if (handler.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler + " is shutting down");
            default:
                ((cjk) handler).post(runnable);
                return;
        }
    }

    public /* synthetic */ g76(Handler handler, byte b) {
        this.q = b;
        this.t = handler;
    }
}
