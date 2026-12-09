package defpackage;

import android.content.Context;
import android.util.Log;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class qe3 {
    public final Context a;
    public final pn3 b;
    public final pq6 c;
    public final long d;
    public pe8 e;
    public pe8 f;
    public ne3 g;
    public final ws6 h;
    public final lb5 i;
    public final ko j;
    public final ko k;
    public final ge3 l;
    public final se3 m;
    public final p26 n;
    public final ai2 o;
    public final ocd p;

    public qe3(nd5 nd5Var, ws6 ws6Var, se3 se3Var, pn3 pn3Var, ko koVar, ko koVar2, lb5 lb5Var, ge3 ge3Var, p26 p26Var, ai2 ai2Var) {
        this.b = pn3Var;
        nd5Var.a();
        Context context = nd5Var.a;
        this.a = context;
        this.h = ws6Var;
        this.m = se3Var;
        this.j = koVar;
        this.k = koVar2;
        this.i = lb5Var;
        this.l = ge3Var;
        this.n = p26Var;
        this.o = ai2Var;
        this.p = new ocd(context, lb5Var);
        this.d = System.currentTimeMillis();
        this.c = new pq6((byte) 16);
    }

    public final void a(z23 z23Var) {
        ai2.q();
        ai2.q();
        this.e.h();
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Initialization marker file was created.", null);
        }
        try {
            try {
                this.j.b(new pe3(this));
                this.g.i();
                if (!z23Var.e().b.a) {
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", "Collection of crash reports disabled in Crashlytics settings.", null);
                    }
                    throw new RuntimeException("Collection of crash reports disabled in Crashlytics settings.");
                }
                if (!this.g.d(z23Var)) {
                    Log.w("FirebaseCrashlytics", "Previous sessions could not be finalized.", null);
                }
                this.g.j(((jyg) ((AtomicReference) z23Var.h).get()).a);
                c();
            } catch (Exception e) {
                Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during asynchronous initialization.", e);
            }
        } catch (Throwable th) {
            c();
            throw th;
        }
    }

    public final void b(z23 z23Var) {
        Future<?> futureSubmit = ((eg3) this.o.t).q.submit(new yt(this, z23Var, (byte) 6));
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously.", null);
        }
        try {
            futureSubmit.get(3L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Log.e("FirebaseCrashlytics", "Crashlytics was interrupted during initialization.", e);
            Thread.currentThread().interrupt();
        } catch (ExecutionException e2) {
            Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during initialization.", e2);
        } catch (TimeoutException e3) {
            Log.e("FirebaseCrashlytics", "Crashlytics timed out during initialization.", e3);
        }
    }

    public final void c() {
        ai2.q();
        try {
            pe8 pe8Var = this.e;
            if (((lb5) pe8Var.q).c((String) pe8Var.t).delete()) {
                return;
            }
            Log.w("FirebaseCrashlytics", "Initialization marker file was not properly removed.", null);
        } catch (Exception e) {
            Log.e("FirebaseCrashlytics", "Problem encountered deleting Crashlytics initialization marker.", e);
        }
    }
}
