package defpackage;

import android.os.SystemClock;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class jyk implements Runnable {
    public final long q;
    public final long t;
    public final boolean u;
    public final /* synthetic */ uyk v;

    public jyk(uyk uykVar, boolean z) {
        Objects.requireNonNull(uykVar);
        this.v = uykVar;
        this.q = System.currentTimeMillis();
        this.t = SystemClock.elapsedRealtime();
        this.u = z;
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        uyk uykVar = this.v;
        if (uykVar.e) {
            b();
            return;
        }
        try {
            a();
        } catch (Exception e) {
            uykVar.d(e, false, this.u);
            b();
        }
    }

    public void b() {
    }
}
