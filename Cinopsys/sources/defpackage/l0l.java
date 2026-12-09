package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes.dex */
public final class l0l extends FutureTask implements Comparable {
    public final long q;
    public final boolean t;
    public final String u;
    public final /* synthetic */ n0l v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0l(n0l n0lVar, Callable callable, boolean z) {
        super(callable);
        this.v = n0lVar;
        long andIncrement = n0l.C.getAndIncrement();
        this.q = andIncrement;
        this.u = "Task exception on worker thread";
        this.t = z;
        if (andIncrement == Long.MAX_VALUE) {
            n0lVar.d().x.a("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        l0l l0lVar = (l0l) obj;
        boolean z = l0lVar.t;
        boolean z2 = this.t;
        if (z2 != z) {
            return !z2 ? 1 : -1;
        }
        long j = l0lVar.q;
        long j2 = this.q;
        if (j2 < j) {
            return -1;
        }
        if (j2 > j) {
            return 1;
        }
        this.v.d().y.b("Two tasks share the same index. index", Long.valueOf(j2));
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    public final void setException(Throwable th) {
        this.v.d().x.b(this.u, th);
        super.setException(th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0l(n0l n0lVar, Runnable runnable, boolean z, String str) {
        super(runnable, null);
        this.v = n0lVar;
        long andIncrement = n0l.C.getAndIncrement();
        this.q = andIncrement;
        this.u = str;
        this.t = z;
        if (andIncrement == Long.MAX_VALUE) {
            n0lVar.d().x.a("Tasks index overflow");
        }
    }
}
