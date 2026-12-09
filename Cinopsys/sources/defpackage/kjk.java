package defpackage;

import android.os.AsyncTask;
import android.util.Log;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class kjk {
    public k88 a;
    public boolean b = false;
    public boolean c = false;
    public boolean d = true;
    public boolean e = false;
    public Executor f;
    public volatile oj0 g;
    public volatile oj0 h;
    public final Semaphore i;
    public final Set j;

    public kjk(SignInHubActivity signInHubActivity, Set set) {
        signInHubActivity.getApplicationContext();
        this.i = new Semaphore(0);
        this.j = set;
    }

    public final void a() {
        if (this.h != null || this.g == null) {
            return;
        }
        this.g.getClass();
        if (this.f == null) {
            this.f = AsyncTask.THREAD_POOL_EXECUTOR;
        }
        oj0 oj0Var = this.g;
        Executor executor = this.f;
        if (oj0Var.t == 1) {
            oj0Var.t = 2;
            executor.execute(oj0Var.q);
            return;
        }
        int iE = lra.E(oj0Var.t);
        if (iE == 1) {
            ds.r("Cannot execute task: the task is already running.");
        } else if (iE != 2) {
            ds.r("We should never reach this state");
        } else {
            ds.r("Cannot execute task: the task has already been executed (a task can be executed only once)");
        }
    }

    public final void b() {
        Iterator it = this.j.iterator();
        if (it.hasNext()) {
            ((zhk) it.next()).getClass();
            vbd.i();
            return;
        }
        try {
            this.i.tryAcquire(0, 5L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Log.i("GACSignInLoader", "Unexpected InterruptedException", e);
            Thread.currentThread().interrupt();
        }
    }

    public final boolean c() {
        if (this.g == null) {
            return false;
        }
        boolean z = this.b;
        if (!z) {
            if (z) {
                d();
            } else {
                this.e = true;
            }
        }
        oj0 oj0Var = this.h;
        oj0 oj0Var2 = this.g;
        if (oj0Var != null) {
            oj0Var2.getClass();
            this.g = null;
            return false;
        }
        oj0Var2.getClass();
        oj0 oj0Var3 = this.g;
        oj0Var3.u.set(true);
        boolean zCancel = oj0Var3.q.cancel(false);
        if (zCancel) {
            this.h = this.g;
        }
        this.g = null;
        return zCancel;
    }

    public final void d() {
        c();
        this.g = new oj0(this);
        a();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        Class<?> cls = getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append(" id=0}");
        return sb.toString();
    }
}
