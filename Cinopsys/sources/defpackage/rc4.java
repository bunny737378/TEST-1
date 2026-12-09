package defpackage;

import java.io.InterruptedIOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class rc4 {
    public ThreadPoolExecutor c;
    public byte a = 64;
    public byte b = 5;
    public final ArrayDeque d = new ArrayDeque();
    public final ArrayDeque e = new ArrayDeque();
    public final ArrayDeque f = new ArrayDeque();

    public static void c(rc4 rc4Var, ryc rycVar, uyc uycVar, ryc rycVar2, int i) {
        p26 p26Var;
        ryc rycVarB;
        if ((i & 1) != 0) {
            rycVar = null;
        }
        if ((i & 2) != 0) {
            uycVar = null;
        }
        if ((i & 4) != 0) {
            rycVar2 = null;
        }
        rc4Var.getClass();
        TimeZone timeZone = ohk.a;
        boolean zIsShutdown = rc4Var.a().isShutdown();
        synchronized (rc4Var) {
            if (uycVar != null) {
                if (!rc4Var.f.remove(uycVar)) {
                    throw new IllegalStateException("Call wasn't in-flight!");
                }
            }
            if (rycVar2 != null) {
                rycVar2.t.decrementAndGet();
                if (!rc4Var.e.remove(rycVar2)) {
                    throw new IllegalStateException("Call wasn't in-flight!");
                }
            }
            if (rycVar != null) {
                rc4Var.d.add(rycVar);
                uyc uycVar2 = rycVar.u;
                if (!uycVar2.u && (rycVarB = rc4Var.b(uycVar2.t.a.d)) != null) {
                    rycVar.t = rycVarB.t;
                }
            }
            if ((uycVar != null || rycVar2 != null) && (zIsShutdown || rc4Var.e.isEmpty())) {
                rc4Var.f.isEmpty();
            }
            byte b = 12;
            if (zIsShutdown) {
                List listY1 = ql2.y1(rc4Var.d);
                rc4Var.d.clear();
                p26Var = new p26(listY1, b);
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = rc4Var.d.iterator();
                it.getClass();
                while (it.hasNext()) {
                    ryc rycVar3 = (ryc) it.next();
                    if (rc4Var.e.size() >= rc4Var.a) {
                        break;
                    }
                    if (rycVar3.t.get() < rc4Var.b) {
                        it.remove();
                        rycVar3.t.incrementAndGet();
                        arrayList.add(rycVar3);
                        rc4Var.e.add(rycVar3);
                    }
                }
                p26Var = new p26(arrayList, b);
            }
        }
        int size = ((List) p26Var.t).size();
        boolean z = true;
        for (int i2 = 0; i2 < size; i2++) {
            ryc rycVar4 = (ryc) ((List) p26Var.t).get(i2);
            if (rycVar4 == rycVar) {
                z = false;
            } else {
                rycVar4.u.w.getClass();
            }
            if (zIsShutdown) {
                rycVar4.getClass();
                InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                interruptedIOException.initCause(null);
                uyc uycVar3 = rycVar4.u;
                uycVar3.h(interruptedIOException);
                rycVar4.q.h(uycVar3, interruptedIOException);
            } else {
                ExecutorService executorServiceA = rc4Var.a();
                rycVar4.getClass();
                uyc uycVar4 = rycVar4.u;
                uycVar4.q.a.getClass();
                try {
                    try {
                        executorServiceA.execute(rycVar4);
                    } catch (RejectedExecutionException e) {
                        InterruptedIOException interruptedIOException2 = new InterruptedIOException("executor rejected");
                        interruptedIOException2.initCause(e);
                        uyc uycVar5 = rycVar4.u;
                        uycVar5.h(interruptedIOException2);
                        rycVar4.q.h(uycVar5, interruptedIOException2);
                        rc4 rc4Var2 = uycVar4.q.a;
                        rc4Var2.getClass();
                        c(rc4Var2, null, null, rycVar4, 3);
                    }
                } catch (Throwable th) {
                    rc4 rc4Var3 = uycVar4.q.a;
                    rc4Var3.getClass();
                    c(rc4Var3, null, null, rycVar4, 3);
                    throw th;
                }
            }
        }
        if (!z || rycVar == null) {
            return;
        }
        rycVar.u.w.getClass();
    }

    public final synchronized ExecutorService a() {
        ThreadPoolExecutor threadPoolExecutor;
        threadPoolExecutor = this.c;
        if (threadPoolExecutor == null) {
            ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new nhk(ohk.b + " Dispatcher", false));
            this.c = threadPoolExecutor2;
            threadPoolExecutor = threadPoolExecutor2;
        }
        threadPoolExecutor.getClass();
        return threadPoolExecutor;
    }

    public final ryc b(String str) {
        Iterator it = this.e.iterator();
        it.getClass();
        while (it.hasNext()) {
            ryc rycVar = (ryc) it.next();
            if (e77.i(rycVar.u.t.a.d, str)) {
                return rycVar;
            }
        }
        Iterator it2 = this.d.iterator();
        it2.getClass();
        while (it2.hasNext()) {
            ryc rycVar2 = (ryc) it2.next();
            if (e77.i(rycVar2.u.t.a.d, str)) {
                return rycVar2;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(int i) {
        if (i < 1) {
            ds.g(bjb.C(i, "max < 1: "));
            return;
        }
        synchronized (this) {
            this.a = i;
        }
        c(this, null, null, null, 7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(int i) {
        if (i < 1) {
            ds.g(bjb.C(i, "max < 1: "));
            return;
        }
        synchronized (this) {
            this.b = i;
        }
        c(this, null, null, null, 7);
    }
}
