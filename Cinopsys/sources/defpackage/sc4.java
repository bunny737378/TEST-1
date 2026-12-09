package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayDeque;
import java.util.NoSuchElementException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class sc4 {
    public boolean a;
    public final Object b;
    public Object c;

    public sc4(ExecutorService executorService, int i) {
        Handler handler = new Handler(Looper.getMainLooper());
        executorService.getClass();
        this.b = executorService;
        this.c = handler;
        this.a = false;
    }

    public final void a(Runnable runnable, lz3 lz3Var) {
        lz3Var.getClass();
        synchronized (((ExecutorService) this.b)) {
            if (!((ExecutorService) this.b).isShutdown()) {
                xh1 xh1Var = new xh1(runnable, this, (byte) 11);
                if (lz3Var == lz3.NONE || !(((ExecutorService) this.b) instanceof ScheduledExecutorService)) {
                    ((ExecutorService) this.b).submit(xh1Var);
                } else {
                    gg8 gg8Var = new gg8(uk4.d(lz3Var.b()), uk4.d(lz3Var.a()));
                    dqc dqcVar = eqc.q;
                    try {
                        long jL = fcb.L(gg8Var);
                        if (this.a) {
                            jL = (long) (jL * 0.01d);
                        }
                        ((ScheduledExecutorService) ((ExecutorService) this.b)).schedule(xh1Var, jL, TimeUnit.MILLISECONDS);
                    } catch (IllegalArgumentException e) {
                        throw new NoSuchElementException(e.getMessage());
                    }
                }
            }
        }
    }

    public final void c(ddl ddlVar) {
        synchronized (this.b) {
            ArrayDeque arrayDeque = (ArrayDeque) this.c;
            if (arrayDeque == null) {
                arrayDeque = new ArrayDeque();
                this.c = arrayDeque;
            }
            arrayDeque.add(ddlVar);
        }
    }

    public final void d(nfl nflVar) {
        ddl ddlVar;
        synchronized (this.b) {
            if (((ArrayDeque) this.c) == null || this.a) {
                return;
            }
            this.a = true;
            while (true) {
                synchronized (this.b) {
                    ddlVar = (ddl) ((ArrayDeque) this.c).poll();
                    if (ddlVar == null) {
                        this.a = false;
                        return;
                    }
                }
                ddlVar.a(nflVar);
            }
        }
    }

    public sc4() {
        this.b = new Object();
    }
}
