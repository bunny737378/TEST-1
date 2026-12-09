package defpackage;

import android.util.Log;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class s23 {
    public static final HashMap d = new HashMap();
    public static final yd0 e = new yd0((byte) 1);
    public final Executor a;
    public final h33 b;
    public nfl c = null;

    public s23(Executor executor, h33 h33Var) {
        this.a = executor;
        this.b = h33Var;
    }

    public static Object a(nfl nflVar) throws ExecutionException, TimeoutException {
        ehd ehdVar = new ehd((byte) 6);
        Executor executor = e;
        nflVar.d(executor, ehdVar);
        nflVar.c(executor, ehdVar);
        nflVar.a(executor, ehdVar);
        if (!((CountDownLatch) ehdVar.q).await(5L, TimeUnit.SECONDS)) {
            throw new TimeoutException("Task await timed out.");
        }
        if (nflVar.j()) {
            return nflVar.h();
        }
        throw new ExecutionException(nflVar.g());
    }

    public final synchronized nfl b() {
        nfl nflVar = this.c;
        if (nflVar == null || (nflVar.i() && !this.c.j())) {
            this.c = leg.V(this.a, new q23(this.b, (byte) 0));
        }
        return this.c;
    }

    public final u23 c() {
        synchronized (this) {
            nfl nflVar = this.c;
            if (nflVar != null && nflVar.j()) {
                return (u23) this.c.h();
            }
            try {
                return (u23) a(b());
            } catch (InterruptedException | ExecutionException | TimeoutException e2) {
                Log.d("FirebaseRemoteConfig", "Reading from storage file failed.", e2);
                return null;
            }
        }
    }

    public final nfl d(u23 u23Var) {
        r23 r23Var = new r23(this, u23Var, (byte) 0);
        Executor executor = this.a;
        return leg.V(executor, r23Var).k(executor, new ww2(this, u23Var, (byte) 1));
    }
}
