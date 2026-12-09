package defpackage;

import android.app.ActivityManager;
import android.os.Build;
import android.util.Log;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class ke3 implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ Throwable b;
    public final /* synthetic */ Thread c;
    public final /* synthetic */ z23 d;
    public final /* synthetic */ ne3 e;

    public ke3(ne3 ne3Var, long j, Throwable th, Thread thread, z23 z23Var) {
        this.e = ne3Var;
        this.a = j;
        this.b = th;
        this.c = thread;
        this.d = z23Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        long j = this.a;
        long j2 = j / 1000;
        ne3 ne3Var = this.e;
        String strE = ne3Var.e();
        pe8 pe8Var = ne3Var.c;
        if (strE == null) {
            Log.e("FirebaseCrashlytics", "Tried to write a fatal exception while no session was open.", null);
            return leg.l0(null);
        }
        pe8Var.h();
        kbe kbeVar = ne3Var.m;
        String strConcat = "Persisting fatal event for session ".concat(strE);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", strConcat, null);
        }
        kbeVar.h(this.b, this.c, "crash", new lz4(strE, j2, np4.q), true);
        try {
            if (!ne3Var.g.c(".ae" + j).createNewFile()) {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e) {
            Log.w("FirebaseCrashlytics", "Could not create app exception marker file.", e);
        }
        if (Build.VERSION.SDK_INT >= 37 && (this.b instanceof OutOfMemoryError)) {
            Log.i("FirebaseCrashlytics", "OOMs will be sent on restart", null);
            ((ActivityManager) ne3Var.a.getSystemService("activity")).setProcessStateSummary("OOM, Java Heap".getBytes());
            ((lb5) pe8Var.q).c((String) pe8Var.t).delete();
            return leg.l0(null);
        }
        z23 z23Var = this.d;
        ne3Var.a(false, z23Var, false);
        ne3Var.b(new du1().a, Boolean.FALSE);
        if (!ne3Var.b.k()) {
            return leg.l0(null);
        }
        nfl nflVar = ((jyg) ((AtomicReference) z23Var.h).get()).a;
        eg3 eg3Var = (eg3) ne3Var.e.t;
        vjk vjkVar = new vjk();
        vjkVar.q = this;
        return nflVar.k(eg3Var, vjkVar);
    }
}
