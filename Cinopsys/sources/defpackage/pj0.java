package defpackage;

import android.os.Process;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class pj0 extends Thread {
    public final /* synthetic */ byte q = 0;

    public /* synthetic */ pj0(String str) {
        super(str);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        switch (this.q) {
            case 0:
                break;
            default:
                Process.setThreadPriority(19);
                synchronized (this) {
                    while (true) {
                        try {
                            wait();
                        } catch (InterruptedException unused) {
                            return;
                        }
                    }
                }
                break;
        }
        while (true) {
            try {
                ReentrantLock reentrantLock = qj0.j;
                reentrantLock.lock();
                try {
                    qj0 qj0VarI = bn1.i();
                    if (qj0VarI == qj0.i) {
                        qj0.i = null;
                        return;
                    } else {
                        reentrantLock.unlock();
                        if (qj0VarI != null) {
                            qj0VarI.j();
                        }
                    }
                } finally {
                    reentrantLock.unlock();
                }
            } catch (InterruptedException unused2) {
            }
        }
    }

    public /* synthetic */ pj0(ThreadGroup threadGroup, String str) {
        super(threadGroup, str);
    }
}
