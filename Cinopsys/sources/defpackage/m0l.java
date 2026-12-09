package defpackage;

import android.os.Process;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public final class m0l extends Thread {
    public final Object q;
    public final BlockingQueue t;
    public boolean u = false;
    public final /* synthetic */ n0l v;

    public m0l(n0l n0lVar, String str, BlockingQueue blockingQueue) {
        this.v = n0lVar;
        ual.p(blockingQueue);
        this.q = new Object();
        this.t = blockingQueue;
        setName(str);
    }

    public final void a() {
        n0l n0lVar = this.v;
        synchronized (n0lVar.A) {
            if (!this.u) {
                n0lVar.B.release();
                n0lVar.A.notifyAll();
                if (this == n0lVar.u) {
                    n0lVar.u = null;
                } else if (this == n0lVar.v) {
                    n0lVar.v = null;
                } else {
                    n0lVar.d().x.a("Current scheduler thread is neither worker nor network");
                }
                this.u = true;
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z = false;
        while (!z) {
            try {
                this.v.B.acquire();
                z = true;
            } catch (InterruptedException e) {
                this.v.d().A.b(String.valueOf(getName()).concat(" was interrupted"), e);
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                BlockingQueue blockingQueue = this.t;
                l0l l0lVar = (l0l) blockingQueue.poll();
                if (l0lVar != null) {
                    Process.setThreadPriority(true != l0lVar.t ? 10 : threadPriority);
                    l0lVar.run();
                } else {
                    Object obj = this.q;
                    synchronized (obj) {
                        if (blockingQueue.peek() == null) {
                            this.v.getClass();
                            try {
                                obj.wait(30000L);
                            } catch (InterruptedException e2) {
                                this.v.d().A.b(String.valueOf(getName()).concat(" was interrupted"), e2);
                            }
                        }
                    }
                    synchronized (this.v.A) {
                        if (this.t.peek() == null) {
                            a();
                            a();
                            return;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            a();
            throw th;
        }
    }
}
