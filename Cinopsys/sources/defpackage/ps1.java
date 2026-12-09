package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class ps1 implements zs1, zt1 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater g;
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long i;
    public static final /* synthetic */ long j;
    public final boolean b;
    private volatile int flushBufferSize;
    public final ep1 c = new ep1();
    public final Object d = new Object();
    volatile /* synthetic */ Object suspensionSlot = hs1.b;
    public final ep1 e = new ep1();
    public final ep1 f = new ep1();
    volatile /* synthetic */ Object _closedCause = null;
    private volatile /* synthetic */ Object closeHandler = null;

    static {
        Unsafe unsafe = gf0.a;
        j = unsafe.objectFieldOffset(ps1.class.getDeclaredField("suspensionSlot"));
        g = AtomicReferenceFieldUpdater.newUpdater(ps1.class, Object.class, "_closedCause");
        h = unsafe.objectFieldOffset(ps1.class.getDeclaredField("_closedCause"));
        i = unsafe.objectFieldOffset(ps1.class.getDeclaredField("closeHandler"));
    }

    public ps1(boolean z) {
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zs1
    public final void a(Throwable th) {
        ps1 ps1Var;
        Throwable thB;
        if (this._closedCause != null) {
            return;
        }
        pi2 pi2Var = new pi2(th);
        while (true) {
            Unsafe unsafe = gf0.a;
            long j2 = h;
            ps1Var = this;
            if (unsafe.compareAndSwapObject(ps1Var, j2, (Object) null, pi2Var) || unsafe.getObjectVolatile(ps1Var, j2) != null) {
                break;
            } else {
                this = ps1Var;
            }
        }
        Throwable th2 = pi2Var.a;
        if (th2 == 0) {
            thB = null;
        } else if (th2 instanceof ta3) {
            thB = ((ta3) th2).a();
        } else {
            thB = th2 instanceof CancellationException ? v76.b(((CancellationException) th2).getMessage(), pi2Var.a) : new si2(th2);
        }
        ps1Var.k(thB);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zs1
    public final Throwable b() {
        Throwable th;
        pi2 pi2Var = (pi2) this._closedCause;
        if (pi2Var == null || (th = pi2Var.a) == 0) {
            return null;
        }
        if (th instanceof ta3) {
            return ((ta3) th).a();
        }
        return th instanceof CancellationException ? v76.b(((CancellationException) th).getMessage(), pi2Var.a) : new si2(th);
    }

    @Override // defpackage.zt1
    public final boolean c() {
        return this._closedCause != null;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:34:0x00af A[LOOP:0: B:28:0x0089->B:34:0x00af, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:61:0x012a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:78:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x00a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0128 -> B:62:0x012b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:79:0x00a9
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.zs1
    public final java.lang.Object d(int r19, defpackage.la3 r20) {
        /*
            Method dump skipped, instruction units count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ps1.d(int, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:30:0x008d A[PHI: r13
      0x008d: PHI (r13v5 ps1) = (r13v1 ps1), (r13v1 ps1), (r13v1 ps1), (r13v6 ps1) binds: [B:40:0x00b6, B:48:0x00d5, B:46:0x00cc, B:29:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x00f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:? A[LOOP:0: B:19:0x004e->B:68:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    @Override // defpackage.zt1
    public final Object e(ja3 ja3Var) throws Throwable {
        ns1 ns1Var;
        ps1 ps1Var;
        ps1 ps1Var2;
        fy1 fy1Var;
        hs1 hs1Var = hs1.b;
        woi woiVar = woi.a;
        if (ja3Var instanceof ns1) {
            ns1Var = (ns1) ja3Var;
            int i2 = ns1Var.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ns1Var.y = i2 - Integer.MIN_VALUE;
            } else {
                ns1Var = new ns1(this, ja3Var);
            }
        } else {
            ns1Var = new ns1(this, ja3Var);
        }
        Object obj = ns1Var.w;
        jc3 jc3Var = jc3.q;
        int i3 = ns1Var.y;
        if (i3 == 0) {
            d26.N(obj);
            Throwable thB = b();
            if (thB != null) {
                throw thB;
            }
            l();
            if (!m()) {
                ps1Var = this;
            }
            return woiVar;
        }
        if (i3 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ps1 ps1Var3 = ns1Var.v;
        d26.N(obj);
        ps1Var = ps1Var3;
        while (!m() && this._closedCause == null) {
            ns1Var.v = ps1Var;
            ns1Var.y = 1;
            fy1 fy1Var2 = new fy1(1, ayc.J(ns1Var));
            fy1Var2.w();
            ks1 ks1Var = new ks1(fy1Var2);
            ls1 ls1Var = (ls1) ps1Var.suspensionSlot;
            boolean z = ls1Var instanceof gs1;
            if (z) {
                ps1Var2 = ps1Var;
            } else {
                while (true) {
                    Unsafe unsafe = gf0.a;
                    long j2 = j;
                    ps1Var2 = ps1Var;
                    if (!unsafe.compareAndSwapObject(ps1Var2, j2, ls1Var, ks1Var)) {
                        if (unsafe.getObjectVolatile(ps1Var2, j2) != ls1Var) {
                            ks1Var.b();
                        } else {
                            ps1Var = ps1Var2;
                        }
                    }
                    fy1Var = fy1Var2;
                    ps1Var = ps1Var2;
                    if (fy1Var.t() == jc3Var) {
                        return jc3Var;
                    }
                }
            }
            if (ls1Var instanceof ks1) {
                js1 js1Var = (js1) ls1Var;
                js1Var.a(new uh2("write", js1Var.c(), (byte) 2));
            } else if (ls1Var instanceof js1) {
                ((js1) ls1Var).b();
            } else {
                if (z) {
                    ks1Var.a(((gs1) ls1Var).b);
                } else if (!e77.i(ls1Var, hs1Var)) {
                    qp3.c();
                    return null;
                }
                fy1Var = fy1Var2;
                ps1Var = ps1Var2;
                if (fy1Var.t() == jc3Var) {
                    return jc3Var;
                }
            }
            if (m() || this._closedCause != null) {
                ls1 ls1Var2 = (ls1) ps1Var2.suspensionSlot;
                if (ls1Var2 instanceof ks1) {
                    fy1 fy1Var3 = fy1Var2;
                    while (true) {
                        Unsafe unsafe2 = gf0.a;
                        long j3 = j;
                        fy1Var = fy1Var3;
                        ps1Var = ps1Var2;
                        if (!unsafe2.compareAndSwapObject(ps1Var, j3, ls1Var2, hs1Var)) {
                            if (unsafe2.getObjectVolatile(ps1Var, j3) != ls1Var2) {
                                break;
                            }
                            ps1Var2 = ps1Var;
                            fy1Var3 = fy1Var;
                        } else {
                            ((js1) ls1Var2).b();
                            break;
                        }
                    }
                } else {
                    fy1Var = fy1Var2;
                    ps1Var = ps1Var2;
                }
            } else {
                fy1Var = fy1Var2;
                ps1Var = ps1Var2;
            }
            if (fy1Var.t() == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zt1
    public final ep1 f() throws Throwable {
        Throwable thB;
        if (!c()) {
            return this.f;
        }
        pi2 pi2Var = (pi2) this._closedCause;
        if (pi2Var != null) {
            Throwable th = pi2Var.a;
            if (th == 0) {
                thB = null;
            } else if (th instanceof ta3) {
                thB = ((ta3) th).a();
            } else {
                thB = th instanceof CancellationException ? v76.b(((CancellationException) th).getMessage(), pi2Var.a) : new ui2(th);
            }
            if (thB != null) {
                throw thB;
            }
        }
        throw new ui2();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.zt1
    public final Object g(ja3 ja3Var) {
        os1 os1Var;
        pi2 pi2Var;
        if (ja3Var instanceof os1) {
            os1Var = (os1) ja3Var;
            int i2 = os1Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                os1Var.x = i2 - Integer.MIN_VALUE;
            } else {
                os1Var = new os1(this, ja3Var);
            }
        } else {
            os1Var = new os1(this, ja3Var);
        }
        Object obj = os1Var.v;
        int i3 = os1Var.x;
        try {
            if (i3 == 0) {
                d26.N(obj);
                os1Var.x = 1;
                Object objE = e(os1Var);
                jc3 jc3Var = jc3.q;
                if (objE == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i3 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
            }
            while (true) {
                Unsafe unsafe = gf0.a;
                long j2 = h;
                ps1 ps1Var = this;
                boolean zCompareAndSwapObject = unsafe.compareAndSwapObject(ps1Var, j2, (Object) null, pi2Var);
                woi woiVar = woi.a;
                if (zCompareAndSwapObject) {
                    ps1Var.k(null);
                    return woiVar;
                }
                if (unsafe.getObjectVolatile(ps1Var, j2) != null) {
                    return woiVar;
                }
                this = ps1Var;
            }
        } catch (Throwable unused) {
        }
        pi2Var = v7h.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zs1
    public final ep1 h() throws Throwable {
        Throwable thB;
        pi2 pi2Var = (pi2) this._closedCause;
        if (pi2Var != null) {
            Throwable th = pi2Var.a;
            if (th == 0) {
                thB = null;
            } else if (th instanceof ta3) {
                thB = ((ta3) th).a();
            } else {
                thB = th instanceof CancellationException ? v76.b(((CancellationException) th).getMessage(), pi2Var.a) : new ui2(th);
            }
            if (thB != null) {
                throw thB;
            }
        }
        if (this.e.t()) {
            n();
        }
        return this.e;
    }

    @Override // defpackage.zs1
    public final boolean i() {
        pi2 pi2Var = (pi2) this._closedCause;
        if (pi2Var == null || pi2Var.a == null) {
            return c() && this.flushBufferSize == 0 && this.e.t();
        }
        return true;
    }

    @Override // defpackage.zt1
    public final boolean j() {
        return this.b;
    }

    public final void k(Throwable th) {
        gs1 gs1Var;
        if (th != null) {
            gs1Var = new gs1(th);
        } else {
            ls1.a.getClass();
            gs1Var = xe8.K;
        }
        ls1 ls1Var = (ls1) gf0.a.getAndSetObject(this, j, gs1Var);
        if (ls1Var instanceof js1) {
            ((js1) ls1Var).a(th);
        }
        gt5 gt5Var = (gt5) gf0.a.getAndSetObject(this, i, (Object) null);
        if (gt5Var != null) {
            gt5Var.j(th);
        }
    }

    public final void l() {
        if (this.f.t()) {
            return;
        }
        synchronized (this.d) {
            ep1 ep1Var = this.f;
            int i2 = (int) ep1Var.u;
            this.c.r(ep1Var);
            this.flushBufferSize += i2;
        }
        ls1 ls1Var = (ls1) this.suspensionSlot;
        if (!(ls1Var instanceof is1)) {
            return;
        }
        hs1 hs1Var = hs1.b;
        while (true) {
            ps1 ps1Var = this;
            if (gf0.a.compareAndSwapObject(ps1Var, j, ls1Var, hs1Var)) {
                ((js1) ls1Var).b();
                return;
            } else if (gf0.a.getObjectVolatile(ps1Var, j) != ls1Var) {
                return;
            } else {
                this = ps1Var;
            }
        }
    }

    public final boolean m() {
        return this.flushBufferSize < 1048576;
    }

    public final void n() {
        synchronized (this.d) {
            this.c.v(this.e);
            this.flushBufferSize = 0;
        }
        ls1 ls1Var = (ls1) this.suspensionSlot;
        if (!(ls1Var instanceof ks1)) {
            return;
        }
        hs1 hs1Var = hs1.b;
        while (true) {
            ps1 ps1Var = this;
            if (gf0.a.compareAndSwapObject(ps1Var, j, ls1Var, hs1Var)) {
                ((js1) ls1Var).b();
                return;
            } else if (gf0.a.getObjectVolatile(ps1Var, j) != ls1Var) {
                return;
            } else {
                this = ps1Var;
            }
        }
    }

    public final String toString() {
        return "ByteChannel[" + hashCode() + ']';
    }
}
