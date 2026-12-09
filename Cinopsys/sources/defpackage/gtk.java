package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class gtk extends Thread {
    public final WeakReference q;
    public final long t;
    public final CountDownLatch u = new CountDownLatch(1);
    public boolean v = false;

    public gtk(il ilVar, long j) {
        this.q = new WeakReference(ilVar);
        this.t = j;
        start();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        il ilVar;
        WeakReference weakReference = this.q;
        try {
            if (this.u.await(this.t, TimeUnit.MILLISECONDS) || (ilVar = (il) weakReference.get()) == null) {
                return;
            }
            ilVar.b();
            this.v = true;
        } catch (InterruptedException unused) {
            il ilVar2 = (il) weakReference.get();
            if (ilVar2 != null) {
                ilVar2.b();
                this.v = true;
            }
        }
    }
}
