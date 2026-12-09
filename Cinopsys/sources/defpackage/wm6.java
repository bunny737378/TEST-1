package defpackage;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public final class wm6 implements a1g {
    public final tm6 A;
    public final vm6 B;
    public final vm6 C;
    public zx4 D;
    public IOException E;
    public final int q;
    public final pm6 t;
    public final y8k u;
    public long v;
    public long w;
    public final ArrayDeque x;
    public boolean y;
    public final um6 z;

    public wm6(int i, pm6 pm6Var, boolean z, boolean z2, pa6 pa6Var) {
        pm6Var.getClass();
        this.q = i;
        this.t = pm6Var;
        this.u = new y8k(i);
        this.w = pm6Var.J.a();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.x = arrayDeque;
        this.z = new um6(this, pm6Var.I.a(), z2);
        this.A = new tm6(this, z);
        this.B = new vm6(this);
        this.C = new vm6(this);
        if (pa6Var == null) {
            if (h()) {
                return;
            }
            ds.r("remotely-initiated streams should have headers");
            throw null;
        }
        if (h()) {
            ds.r("locally-initiated streams shouldn't have headers yet");
            throw null;
        }
        arrayDeque.add(pa6Var);
    }

    @Override // defpackage.a1g
    public final ssf D() {
        return this.A;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0019  */
    public final void a() {
        boolean z;
        boolean zI;
        TimeZone timeZone = ohk.a;
        synchronized (this) {
            um6 um6Var = this.z;
            if (um6Var.t || !um6Var.w) {
                z = false;
            } else {
                tm6 tm6Var = this.A;
                if (tm6Var.q || tm6Var.u) {
                    z = true;
                } else {
                    z = false;
                }
            }
            zI = i();
        }
        if (z) {
            d(zx4.z, null);
        } else {
            if (zI) {
                return;
            }
            this.t.i(this.q);
        }
    }

    public final void b() throws IOException {
        tm6 tm6Var = this.A;
        if (tm6Var.u) {
            w46.k("stream closed");
            return;
        }
        if (tm6Var.q) {
            w46.k("stream finished");
            return;
        }
        if (g() != null) {
            IOException iOException = this.E;
            if (iOException != null) {
                throw iOException;
            }
            zx4 zx4VarG = g();
            zx4VarG.getClass();
            throw new sbg(zx4VarG);
        }
    }

    @Override // defpackage.a1g
    public final l1g c() {
        return this.z;
    }

    @Override // defpackage.a1g
    public final void cancel() {
        f(zx4.z);
    }

    public final void d(zx4 zx4Var, IOException iOException) {
        if (e(zx4Var, iOException)) {
            pm6 pm6Var = this.t;
            pm6Var.getClass();
            pm6Var.O.r(this.q, zx4Var);
        }
    }

    public final boolean e(zx4 zx4Var, IOException iOException) {
        TimeZone timeZone = ohk.a;
        synchronized (this) {
            if (g() == null) {
                this.D = zx4Var;
                this.E = iOException;
                notifyAll();
                if (!this.z.t || !this.A.q) {
                    this.t.i(this.q);
                    return true;
                }
            }
            return false;
        }
    }

    public final void f(zx4 zx4Var) {
        if (e(zx4Var, null)) {
            this.t.r(this.q, zx4Var);
        }
    }

    public final zx4 g() {
        zx4 zx4Var;
        synchronized (this) {
            zx4Var = this.D;
        }
        return zx4Var;
    }

    public final boolean h() {
        boolean z = (this.q & 1) == 1;
        this.t.getClass();
        return true == z;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001c A[Catch: all -> 0x0025, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0008, B:7:0x000e, B:9:0x0012, B:11:0x0018, B:13:0x001c), top: B:23:0x0001 }] */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x001e, code lost:
    
        if (r3.y == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean i() {
        /*
            r3 = this;
            monitor-enter(r3)
            zx4 r0 = r3.g()     // Catch: java.lang.Throwable -> L25
            r1 = 0
            if (r0 != 0) goto L20
            um6 r0 = r3.z     // Catch: java.lang.Throwable -> L25
            boolean r2 = r0.t     // Catch: java.lang.Throwable -> L25
            if (r2 != 0) goto L12
            boolean r0 = r0.w     // Catch: java.lang.Throwable -> L25
            if (r0 == 0) goto L22
        L12:
            tm6 r0 = r3.A     // Catch: java.lang.Throwable -> L25
            boolean r2 = r0.q     // Catch: java.lang.Throwable -> L25
            if (r2 != 0) goto L1c
            boolean r0 = r0.u     // Catch: java.lang.Throwable -> L25
            if (r0 == 0) goto L22
        L1c:
            boolean r0 = r3.y     // Catch: java.lang.Throwable -> L25
            if (r0 == 0) goto L22
        L20:
            monitor-exit(r3)
            return r1
        L22:
            monitor-exit(r3)
            r3 = 1
            return r3
        L25:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wm6.i():boolean");
    }

    public final void j(pa6 pa6Var, boolean z) {
        boolean zI;
        pa6Var.getClass();
        TimeZone timeZone = ohk.a;
        synchronized (this) {
            if (this.y && pa6Var.b(":status") == null && pa6Var.b(":method") == null) {
                this.z.getClass();
            } else {
                this.y = true;
                this.x.add(pa6Var);
            }
            if (z) {
                this.z.t = true;
            }
            zI = i();
            notifyAll();
        }
        if (zI) {
            return;
        }
        this.t.i(this.q);
    }
}
