package defpackage;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public abstract class ksk {
    public static volatile cjk d;
    public final a6l a;
    public final nz3 b;
    public volatile long c;

    public ksk(a6l a6lVar) {
        ual.p(a6lVar);
        this.a = a6lVar;
        this.b = new nz3(this, a6lVar, (byte) 6);
    }

    public abstract void a();

    public final void b(long j) {
        d();
        if (j >= 0) {
            a6l a6lVar = this.a;
            a6lVar.e().getClass();
            this.c = System.currentTimeMillis();
            if (e().postDelayed(this.b, j)) {
                return;
            }
            a6lVar.d().x.b("Failed to schedule delayed post. time", Long.valueOf(j));
        }
    }

    public final boolean c() {
        return this.c != 0;
    }

    public final void d() {
        this.c = 0L;
        e().removeCallbacks(this.b);
    }

    public final Handler e() {
        cjk cjkVar;
        if (d != null) {
            return d;
        }
        synchronized (ksk.class) {
            if (d == null) {
                d = new cjk(this.a.h().getMainLooper(), (byte) 2);
            }
            cjkVar = d;
        }
        return cjkVar;
    }
}
