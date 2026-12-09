package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class dal extends BroadcastReceiver {
    public final /* synthetic */ AtomicBoolean a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ dce c;
    public final /* synthetic */ vmb d;
    public final /* synthetic */ Executor e;

    public dal(AtomicBoolean atomicBoolean, Context context, dce dceVar, vmb vmbVar, Executor executor) {
        this.a = atomicBoolean;
        this.b = context;
        this.c = dceVar;
        this.d = vmbVar;
        this.e = executor;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (this.a.compareAndSet(false, true)) {
            try {
                this.b.unregisterReceiver(this);
            } catch (IllegalArgumentException e) {
                Log.w("DirectBootUtils", "Failed to unregister receiver", e);
            }
            nji njiVarR = nji.r(this.d);
            this.e.execute(njiVarR);
            this.c.p(njiVarR);
        }
    }
}
