package defpackage;

import android.content.Context;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nvb implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Context t;

    public /* synthetic */ nvb(Context context, byte b) {
        this.q = b;
        this.t = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.q;
        byte b2 = 1;
        Context context = this.t;
        switch (b) {
            case 0:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new nvb(context, b2));
                break;
            default:
                ual.h0(context, new yd0((byte) 1), ual.d, false);
                break;
        }
    }
}
