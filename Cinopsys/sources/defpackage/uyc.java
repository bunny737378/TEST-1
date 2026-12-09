package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class uyc implements cx1, Cloneable {
    public e05 A;
    public vyc B;
    public boolean C;
    public b05 D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public volatile boolean J;
    public volatile b05 K;
    public final CopyOnWriteArrayList L;
    public final hna q;
    public final bad t;
    public final boolean u;
    public final kn4 v;
    public volatile dz4 w;
    public final tyc x;
    public final AtomicBoolean y;
    public Object z;

    static {
        AtomicReferenceFieldUpdater.newUpdater(uyc.class, dz4.class, "w");
    }

    public uyc(hna hnaVar, bad badVar, boolean z) {
        badVar.getClass();
        this.q = hnaVar;
        this.t = badVar;
        this.u = z;
        this.v = (kn4) hnaVar.D.t;
        hnaVar.d.getClass();
        this.w = dz4.a;
        tyc tycVar = new tyc(this);
        tycVar.g(0L, TimeUnit.MILLISECONDS);
        this.x = tycVar;
        this.y = new AtomicBoolean();
        this.I = true;
        this.L = new CopyOnWriteArrayList();
        new AtomicReference(badVar.e);
    }

    public final void a(vyc vycVar) {
        vycVar.getClass();
        TimeZone timeZone = ohk.a;
        if (this.B != null) {
            ds.r("Check failed.");
        } else {
            this.B = vycVar;
            vycVar.p.add(new syc(this, this.z));
        }
    }

    public final IOException b(IOException iOException) {
        IOException interruptedIOException;
        Socket socketI;
        TimeZone timeZone = ohk.a;
        vyc vycVar = this.B;
        if (vycVar != null) {
            synchronized (vycVar) {
                socketI = i();
            }
            if (this.B == null) {
                if (socketI != null) {
                    ohk.c(socketI);
                }
                this.w.getClass();
            } else if (socketI != null) {
                ds.r("Check failed.");
                return null;
            }
        }
        if (this.C || !this.x.i()) {
            interruptedIOException = iOException;
        } else {
            interruptedIOException = new InterruptedIOException("timeout");
            if (iOException != null) {
                interruptedIOException.initCause(iOException);
            }
        }
        dz4 dz4Var = this.w;
        if (iOException == null) {
            dz4Var.getClass();
            return interruptedIOException;
        }
        interruptedIOException.getClass();
        dz4Var.getClass();
        return interruptedIOException;
    }

    public final void c() {
        if (this.J) {
            return;
        }
        this.J = true;
        b05 b05Var = this.K;
        if (b05Var != null) {
            ((d05) b05Var.e).cancel();
        }
        Iterator it = this.L.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((ohd) it.next()).cancel();
        }
        this.w.getClass();
    }

    public final Object clone() {
        return new uyc(this.q, this.t, this.u);
    }

    public final obd d() {
        if (!this.y.compareAndSet(false, true)) {
            ds.r("Already Executed");
            return null;
        }
        this.x.h();
        yib yibVar = yib.a;
        this.z = yib.a.h();
        this.w.getClass();
        try {
            rc4 rc4Var = this.q.a;
            synchronized (rc4Var) {
                rc4Var.f.add(this);
            }
            obd obdVarF = f();
            rc4 rc4Var2 = this.q.a;
            rc4Var2.getClass();
            rc4.c(rc4Var2, null, this, null, 5);
            return obdVarF;
        } catch (Throwable th) {
            rc4 rc4Var3 = this.q.a;
            rc4Var3.getClass();
            rc4.c(rc4Var3, null, this, null, 5);
            throw th;
        }
    }

    public final void e(boolean z) {
        b05 b05Var;
        synchronized (this) {
            if (!this.I) {
                throw new IllegalStateException("released");
            }
        }
        if (z && (b05Var = this.K) != null) {
            ((d05) b05Var.e).cancel();
            ((uyc) b05Var.c).g(b05Var, true, true, true, true, null);
        }
        this.D = null;
    }

    public final obd f() {
        ArrayList arrayList = new ArrayList();
        vl2.x0(arrayList, this.q.b);
        arrayList.add(new su1((byte) 8));
        arrayList.add(new su1((byte) 4));
        arrayList.add(new su1((byte) 5));
        arrayList.add(su1.d);
        if (!this.u) {
            vl2.x0(arrayList, this.q.c);
        }
        arrayList.add(su1.c);
        bad badVar = this.t;
        hna hnaVar = this.q;
        badVar.getClass();
        try {
            try {
                obd obdVarB = new dzc(this, arrayList, 0, null, badVar, hnaVar.w, hnaVar.x, hnaVar.y, hnaVar.g, hnaVar.k, hnaVar.u, hnaVar.D, hnaVar.j, hnaVar.l, hnaVar.t, hnaVar.n, hnaVar.m, hnaVar.e, hnaVar.o, hnaVar.p, hnaVar.q, hnaVar.v).b(this.t);
                if (this.J) {
                    mhk.b(obdVarB);
                    throw new IOException("Canceled");
                }
                h(null);
                return obdVarB;
            } catch (IOException e) {
                IOException iOExceptionH = h(e);
                iOExceptionH.getClass();
                throw iOExceptionH;
            }
        } catch (Throwable th) {
            if (0 == 0) {
                h(null);
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0026 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0028 A[Catch: all -> 0x0054, TryCatch #0 {, blocks: (B:7:0x0010, B:19:0x0028, B:21:0x002c, B:23:0x0030, B:25:0x0034, B:26:0x0036, B:28:0x003a, B:30:0x003e, B:32:0x0042, B:37:0x004b, B:10:0x0016, B:13:0x001c, B:16:0x0022), top: B:60:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x002c A[Catch: all -> 0x0054, TryCatch #0 {, blocks: (B:7:0x0010, B:19:0x0028, B:21:0x002c, B:23:0x0030, B:25:0x0034, B:26:0x0036, B:28:0x003a, B:30:0x003e, B:32:0x0042, B:37:0x004b, B:10:0x0016, B:13:0x001c, B:16:0x0022), top: B:60:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0030 A[Catch: all -> 0x0054, TryCatch #0 {, blocks: (B:7:0x0010, B:19:0x0028, B:21:0x002c, B:23:0x0030, B:25:0x0034, B:26:0x0036, B:28:0x003a, B:30:0x003e, B:32:0x0042, B:37:0x004b, B:10:0x0016, B:13:0x001c, B:16:0x0022), top: B:60:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0034 A[Catch: all -> 0x0054, TryCatch #0 {, blocks: (B:7:0x0010, B:19:0x0028, B:21:0x002c, B:23:0x0030, B:25:0x0034, B:26:0x0036, B:28:0x003a, B:30:0x003e, B:32:0x0042, B:37:0x004b, B:10:0x0016, B:13:0x001c, B:16:0x0022), top: B:60:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0048  */
    /* JADX WARN: Code duplicated, block: B:9:0x0014  */
    public final IOException g(b05 b05Var, boolean z, boolean z2, boolean z3, boolean z4, IOException iOException) {
        boolean z5;
        boolean z6;
        boolean z7;
        b05Var.getClass();
        if (b05Var.equals(this.K)) {
            synchronized (this) {
                z5 = false;
                if (!z) {
                    z6 = !z2 ? false : false;
                } else if (this.E) {
                    if (z) {
                        this.E = false;
                    }
                    if (z2) {
                        this.F = false;
                    }
                    if (z4) {
                        this.G = false;
                    }
                    if (z3) {
                        this.H = false;
                    }
                    if (this.E) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    if (z7) {
                        z5 = true;
                    }
                    boolean z8 = z5;
                    z5 = z7;
                    z6 = z8;
                } else if ((!z2 && this.F) || ((z4 && this.G) || (z3 && this.H))) {
                    if (z) {
                        this.E = false;
                    }
                    if (z2) {
                        this.F = false;
                    }
                    if (z4) {
                        this.G = false;
                    }
                    if (z3) {
                        this.H = false;
                    }
                    if (this.E || this.F || this.G || this.H) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    if (z7 && !this.I) {
                        z5 = true;
                    }
                    boolean z9 = z5;
                    z5 = z7;
                    z6 = z9;
                }
            }
            if (z5) {
                this.K = null;
                vyc vycVar = this.B;
                if (vycVar != null) {
                    synchronized (vycVar) {
                        vycVar.m++;
                    }
                }
            }
            if (z6) {
                return b(iOException);
            }
        }
        return iOException;
    }

    public final IOException h(IOException iOException) {
        boolean z;
        synchronized (this) {
            z = false;
            if (this.I) {
                this.I = false;
                if (!this.E && !this.F && !this.G && !this.H) {
                    z = true;
                }
            }
        }
        return z ? b(iOException) : iOException;
    }

    public final Socket i() {
        vyc vycVar = this.B;
        vycVar.getClass();
        TimeZone timeZone = ohk.a;
        ArrayList arrayList = vycVar.p;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i = -1;
                break;
            }
            Object obj = arrayList.get(i2);
            i2++;
            if (e77.i(((Reference) obj).get(), this)) {
                break;
            }
            i++;
        }
        if (i == -1) {
            ds.r("Check failed.");
            return null;
        }
        arrayList.remove(i);
        this.B = null;
        if (!arrayList.isEmpty()) {
            return null;
        }
        vycVar.q = System.nanoTime();
        kn4 kn4Var = this.v;
        nyg nygVar = (nyg) kn4Var.t;
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) kn4Var.v;
        TimeZone timeZone2 = ohk.a;
        if (!vycVar.j) {
            nygVar.d((hc4) kn4Var.u, 0L);
            return null;
        }
        vycVar.j = true;
        concurrentLinkedQueue.remove(vycVar);
        if (concurrentLinkedQueue.isEmpty()) {
            nygVar.a();
        }
        return vycVar.e;
    }
}
