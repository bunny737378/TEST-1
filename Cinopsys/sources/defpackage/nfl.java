package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class nfl {
    public final Object a = new Object();
    public final sc4 b = new sc4();
    public boolean c;
    public volatile boolean d;
    public Object e;
    public Exception f;

    public final nfl a(Executor executor, joa joaVar) {
        this.b.c(new x1l(executor, joaVar));
        p();
        return this;
    }

    public final nfl b(koa koaVar) {
        this.b.c(new x1l(lyg.a, koaVar));
        p();
        return this;
    }

    public final nfl c(Executor executor, noa noaVar) {
        this.b.c(new x1l(executor, noaVar));
        p();
        return this;
    }

    public final nfl d(Executor executor, zoa zoaVar) {
        this.b.c(new x1l(executor, zoaVar));
        p();
        return this;
    }

    public final nfl e(Executor executor, ka3 ka3Var) {
        nfl nflVar = new nfl();
        this.b.c(new rwk(executor, ka3Var, nflVar, (byte) 0));
        p();
        return nflVar;
    }

    public final nfl f(Executor executor, ka3 ka3Var) {
        nfl nflVar = new nfl();
        this.b.c(new rwk(executor, ka3Var, nflVar, (byte) 1));
        p();
        return nflVar;
    }

    public final Exception g() {
        Exception exc;
        synchronized (this.a) {
            exc = this.f;
        }
        return exc;
    }

    public final Object h() {
        Object obj;
        synchronized (this.a) {
            ual.r("Task is not yet complete", this.c);
            if (this.d) {
                throw new CancellationException("Task is already canceled.");
            }
            Exception exc = this.f;
            if (exc != null) {
                throw new qid(exc);
            }
            obj = this.e;
        }
        return obj;
    }

    public final boolean i() {
        boolean z;
        synchronized (this.a) {
            z = this.c;
        }
        return z;
    }

    public final boolean j() {
        boolean z;
        synchronized (this.a) {
            z = false;
            if (this.c && !this.d && this.f == null) {
                z = true;
            }
        }
        return z;
    }

    public final nfl k(Executor executor, kfg kfgVar) {
        nfl nflVar = new nfl();
        this.b.c(new x1l(executor, kfgVar, nflVar));
        p();
        return nflVar;
    }

    public final void l(Object obj) {
        synchronized (this.a) {
            if (this.c) {
                throw uh2.a(this);
            }
            this.c = true;
            this.e = obj;
        }
        this.b.d(this);
    }

    public final boolean m(Object obj) {
        synchronized (this.a) {
            if (this.c) {
                return false;
            }
            this.c = true;
            this.e = obj;
            this.b.d(this);
            return true;
        }
    }

    public final void n(Exception exc) {
        ual.q("Exception must not be null", exc);
        synchronized (this.a) {
            if (this.c) {
                throw uh2.a(this);
            }
            this.c = true;
            this.f = exc;
        }
        this.b.d(this);
    }

    public final void o() {
        synchronized (this.a) {
            if (this.c) {
                return;
            }
            this.c = true;
            this.d = true;
            this.b.d(this);
        }
    }

    public final void p() {
        synchronized (this.a) {
            if (this.c) {
                this.b.d(this);
            }
        }
    }
}
