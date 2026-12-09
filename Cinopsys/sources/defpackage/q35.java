package defpackage;

import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class q35 implements e05 {
    public final hzc q;
    public final oyg t;
    public long u;
    public final CopyOnWriteArrayList v;
    public final LinkedBlockingDeque w;

    public q35(hzc hzcVar, oyg oygVar) {
        oygVar.getClass();
        this.q = hzcVar;
        this.t = oygVar;
        this.u = Long.MIN_VALUE;
        this.v = new CopyOnWriteArrayList();
        this.w = new LinkedBlockingDeque();
    }

    @Override // defpackage.e05
    public final vyc a() throws IOException {
        nhd nhdVarD;
        long j;
        nhd nhdVar;
        IOException iOException = null;
        while (true) {
            try {
                if (this.v.isEmpty() && !this.q.a(null)) {
                    break;
                }
                if (this.q.k.J) {
                    throw new IOException("Canceled");
                }
                long jNanoTime = System.nanoTime();
                long j2 = this.u - jNanoTime;
                if (this.v.isEmpty() || j2 <= 0) {
                    nhdVarD = d();
                    j = 250000000;
                    this.u = jNanoTime + 250000000;
                } else {
                    j = j2;
                    nhdVarD = null;
                }
                if (nhdVarD == null) {
                    TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                    CopyOnWriteArrayList copyOnWriteArrayList = this.v;
                    if (copyOnWriteArrayList.isEmpty() || (nhdVar = (nhd) this.w.poll(j, timeUnit)) == null) {
                        nhdVarD = null;
                    } else {
                        copyOnWriteArrayList.remove(nhdVar.a);
                        nhdVarD = nhdVar;
                    }
                    if (nhdVarD == null) {
                        continue;
                    }
                }
                boolean z = false;
                if (nhdVarD.b == null && nhdVarD.c == null) {
                    b();
                    if (!nhdVarD.a.c()) {
                        nhdVarD = nhdVarD.a.g();
                    }
                    if (nhdVarD.b == null && nhdVarD.c == null) {
                        z = true;
                    }
                    if (z) {
                        vyc vycVarB = nhdVarD.a.b();
                        b();
                        return vycVarB;
                    }
                }
                Throwable th = nhdVarD.c;
                if (th != null) {
                    if (!(th instanceof IOException)) {
                        throw th;
                    }
                    if (iOException == null) {
                        iOException = (IOException) th;
                    } else {
                        gq4.G(iOException, th);
                    }
                    if (!q7b.z((IOException) th)) {
                        break;
                    }
                }
                o43 o43Var = nhdVarD.b;
                if (o43Var != null) {
                    this.q.p.addFirst(o43Var);
                }
            } catch (Throwable th2) {
                b();
                throw th2;
            }
        }
        b();
        iOException.getClass();
        throw iOException;
    }

    public final void b() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.v;
        Iterator it = copyOnWriteArrayList.iterator();
        it.getClass();
        while (it.hasNext()) {
            ohd ohdVar = (ohd) it.next();
            ohdVar.cancel();
            ohd ohdVarA = ohdVar.a();
            if (ohdVarA != null) {
                this.q.p.addLast(ohdVarA);
            }
        }
        copyOnWriteArrayList.clear();
    }

    @Override // defpackage.e05
    public final hzc c() {
        return this.q;
    }

    public final nhd d() {
        ohd h35Var;
        hzc hzcVar = this.q;
        if (hzcVar.a(null)) {
            try {
                h35Var = hzcVar.b();
            } catch (Throwable th) {
                h35Var = new h35(th);
            }
            if (h35Var.c()) {
                return new nhd(h35Var, (Throwable) null, 6);
            }
            if (h35Var instanceof h35) {
                return ((h35) h35Var).a;
            }
            this.v.add(h35Var);
            this.t.d().d(new p35(ohk.b + " connect " + hzcVar.i.h.h(), h35Var, this), 0L);
        }
        return null;
    }
}
