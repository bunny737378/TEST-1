package defpackage;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class ryc implements Runnable {
    public final ix1 q;
    public volatile AtomicInteger t = new AtomicInteger(0);
    public final /* synthetic */ uyc u;

    public ryc(uyc uycVar, ix1 ix1Var) {
        this.u = uycVar;
        this.q = ix1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strConcat = "OkHttp ".concat(this.u.t.a.h());
        uyc uycVar = this.u;
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(strConcat);
        try {
            uycVar.x.h();
            boolean z = false;
            try {
                try {
                    try {
                        this.q.f(uycVar, uycVar.f());
                    } catch (IOException e) {
                        e = e;
                        z = true;
                        if (z) {
                            yib yibVar = yib.a;
                            yib yibVar2 = yib.a;
                            StringBuilder sb = new StringBuilder("Callback failure for ");
                            StringBuilder sb2 = new StringBuilder(uycVar.J ? "canceled " : "");
                            sb2.append(uycVar.u ? "web socket" : "call");
                            sb2.append(" to ");
                            sb2.append(uycVar.t.a.h());
                            sb.append(sb2.toString());
                            yibVar2.j(4, sb.toString(), e);
                        } else {
                            this.q.h(uycVar, e);
                        }
                    } catch (Throwable th) {
                        th = th;
                        z = true;
                        uycVar.c();
                        if (!z) {
                            IOException iOException = new IOException("canceled due to " + th);
                            iOException.initCause(th);
                            this.q.h(uycVar, iOException);
                        }
                        if (!(th instanceof InterruptedException)) {
                            throw th;
                        }
                        Thread.currentThread().interrupt();
                    }
                } catch (Throwable th2) {
                    rc4 rc4Var = uycVar.q.a;
                    rc4Var.getClass();
                    rc4.c(rc4Var, null, null, this, 3);
                    throw th2;
                }
            } catch (IOException e2) {
                e = e2;
            } catch (Throwable th3) {
                th = th3;
            }
            rc4 rc4Var2 = uycVar.q.a;
            rc4Var2.getClass();
            rc4.c(rc4Var2, null, null, this, 3);
            threadCurrentThread.setName(name);
        } catch (Throwable th4) {
            threadCurrentThread.setName(name);
            throw th4;
        }
    }
}
