package defpackage;

import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
public final class gnk implements zoa, noa, joa {
    public final Object q = new Object();
    public final int t;
    public final nfl u;
    public int v;
    public int w;
    public int x;
    public Exception y;
    public boolean z;

    public gnk(int i, nfl nflVar) {
        this.t = i;
        this.u = nflVar;
    }

    public final void a() {
        int i = this.v;
        int i2 = this.w;
        int i3 = i + i2 + this.x;
        int i4 = this.t;
        if (i3 == i4) {
            Exception exc = this.y;
            nfl nflVar = this.u;
            if (exc != null) {
                int length = String.valueOf(i2).length();
                nflVar.n(new ExecutionException(cg5.p(new StringBuilder(String.valueOf(i4).length() + length + 8 + 24), i2, " out of ", i4, " underlying tasks failed"), this.y));
            } else if (this.z) {
                nflVar.o();
            } else {
                nflVar.l(null);
            }
        }
    }

    @Override // defpackage.zoa
    public final void d(Object obj) {
        synchronized (this.q) {
            this.v++;
            a();
        }
    }

    @Override // defpackage.joa
    public final void l() {
        synchronized (this.q) {
            this.x++;
            this.z = true;
            a();
        }
    }

    @Override // defpackage.noa
    public final void p(Exception exc) {
        synchronized (this.q) {
            this.w++;
            this.y = exc;
            a();
        }
    }
}
