package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class md5 extends BroadcastReceiver {
    public static final AtomicReference b = new AtomicReference();
    public final Context a;

    public md5(Context context) {
        this.a = context;
    }

    public static void a(Context context) {
        AtomicReference atomicReference = b;
        if (atomicReference.get() == null) {
            md5 md5Var = new md5(context);
            while (!atomicReference.compareAndSet(null, md5Var)) {
                if (atomicReference.get() != null) {
                    return;
                }
            }
            context.registerReceiver(md5Var, new IntentFilter("android.intent.action.USER_UNLOCKED"));
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        synchronized (nd5.k) {
            Iterator it = ((se0) nd5.l.values()).iterator();
            while (it.hasNext()) {
                ((nd5) it.next()).e();
            }
        }
        this.a.unregisterReceiver(this);
    }
}
