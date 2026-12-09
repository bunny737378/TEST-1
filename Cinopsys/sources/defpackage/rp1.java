package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public class rp1 implements s32 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater A;
    public static final /* synthetic */ long B;
    public static final /* synthetic */ long C;
    public static final /* synthetic */ long D;
    public static final /* synthetic */ long E;
    public static final /* synthetic */ long F;
    public static final /* synthetic */ long G;
    public static final /* synthetic */ long H;
    public static final /* synthetic */ long I;
    public static final /* synthetic */ long J;
    public static final /* synthetic */ AtomicLongFieldUpdater u = AtomicLongFieldUpdater.newUpdater(rp1.class, "sendersAndCloseStatus$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater v;
    public static final /* synthetic */ AtomicLongFieldUpdater w;
    public static final /* synthetic */ AtomicLongFieldUpdater x;
    public static final /* synthetic */ AtomicReferenceFieldUpdater y;
    public static final /* synthetic */ AtomicReferenceFieldUpdater z;
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    public final int q;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;
    public final gv0 t;

    static {
        Unsafe unsafe = gf0.a;
        J = unsafe.objectFieldOffset(rp1.class.getDeclaredField("sendersAndCloseStatus$volatile"));
        v = AtomicLongFieldUpdater.newUpdater(rp1.class, "receivers$volatile");
        H = unsafe.objectFieldOffset(rp1.class.getDeclaredField("receivers$volatile"));
        w = AtomicLongFieldUpdater.newUpdater(rp1.class, "bufferEnd$volatile");
        C = unsafe.objectFieldOffset(rp1.class.getDeclaredField("bufferEnd$volatile"));
        x = AtomicLongFieldUpdater.newUpdater(rp1.class, "completedExpandBuffersAndPauseFlag$volatile");
        F = unsafe.objectFieldOffset(rp1.class.getDeclaredField("completedExpandBuffersAndPauseFlag$volatile"));
        y = AtomicReferenceFieldUpdater.newUpdater(rp1.class, Object.class, "sendSegment$volatile");
        I = unsafe.objectFieldOffset(rp1.class.getDeclaredField("sendSegment$volatile"));
        z = AtomicReferenceFieldUpdater.newUpdater(rp1.class, Object.class, "receiveSegment$volatile");
        G = unsafe.objectFieldOffset(rp1.class.getDeclaredField("receiveSegment$volatile"));
        A = AtomicReferenceFieldUpdater.newUpdater(rp1.class, Object.class, "bufferEndSegment$volatile");
        D = unsafe.objectFieldOffset(rp1.class.getDeclaredField("bufferEndSegment$volatile"));
        B = unsafe.objectFieldOffset(rp1.class.getDeclaredField("_closeCause$volatile"));
        E = unsafe.objectFieldOffset(rp1.class.getDeclaredField("closeHandler$volatile"));
    }

    public rp1(int i, sla slaVar) {
        this.q = i;
        if (i < 0) {
            ds.g(tb2.k(i, "Invalid channel capacity: ", ", should be >=0"));
            throw null;
        }
        k42 k42Var = tp1.a;
        this.bufferEnd$volatile = i != 0 ? i != Integer.MAX_VALUE ? i : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = k();
        k42 k42Var2 = new k42(0L, null, this, 3);
        this.sendSegment$volatile = k42Var2;
        this.receiveSegment$volatile = k42Var2;
        if (C()) {
            k42Var2 = tp1.a;
            k42Var2.getClass();
        }
        this.bufferEndSegment$volatile = k42Var2;
        this.t = null;
        this._closeCause$volatile = tp1.s;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static Object G(rp1 rp1Var, la3 la3Var) {
        pp1 pp1Var;
        k42 k42Var;
        if (la3Var instanceof pp1) {
            pp1Var = (pp1) la3Var;
            int i = pp1Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                pp1Var.x = i - Integer.MIN_VALUE;
            } else {
                pp1Var = new pp1(rp1Var, la3Var);
            }
        } else {
            pp1Var = new pp1(rp1Var, la3Var);
        }
        pp1 pp1Var2 = pp1Var;
        Object obj = pp1Var2.v;
        int i2 = pp1Var2.x;
        if (i2 != 0) {
            if (i2 == 1) {
                d26.N(obj);
                return ((j42) obj).a;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        k42 k42Var2 = (k42) gf0.a.getObjectVolatile(rp1Var, G);
        while (!rp1Var.z()) {
            long andIncrement = v.getAndIncrement(rp1Var);
            long j = tp1.b;
            long j2 = andIncrement / j;
            int i3 = (int) (andIncrement % j);
            if (k42Var2.v != j2) {
                k42 k42VarH = rp1Var.h(j2, k42Var2);
                if (k42VarH != null) {
                    k42Var = k42VarH;
                } else {
                    continue;
                }
            } else {
                k42Var = k42Var2;
            }
            rp1 rp1Var2 = rp1Var;
            Object objM = rp1Var2.M(k42Var, i3, andIncrement, null);
            if (objM == tp1.m) {
                ds.r("unexpected");
                return null;
            }
            if (objM != tp1.o) {
                if (objM != tp1.n) {
                    k42Var.b();
                    return objM;
                }
                pp1Var2.x = 1;
                Object objH = rp1Var2.H(k42Var, i3, andIncrement, pp1Var2);
                jc3 jc3Var = jc3.q;
                return objH == jc3Var ? jc3Var : objH;
            }
            if (andIncrement < rp1Var2.u()) {
                k42Var.b();
            }
            rp1Var = rp1Var2;
            k42Var2 = k42Var;
        }
        return new h42(rp1Var.m());
    }

    public final boolean A() {
        return y(gf0.a.getLongVolatile(this, J), false);
    }

    public boolean B() {
        return false;
    }

    public final boolean C() {
        long jK = k();
        return jK == 0 || jK == Long.MAX_VALUE;
    }

    public final void D(long j, k42 k42Var) {
        k42 k42Var2;
        k42 k42Var3;
        while (k42Var.v < j && (k42Var3 = (k42) k42Var.c()) != null) {
            k42Var = k42Var3;
        }
        while (true) {
            if (!k42Var.d() || (k42Var2 = (k42) k42Var.c()) == null) {
                while (true) {
                    r5e r5eVar = (r5e) gf0.a.getObjectVolatile(this, D);
                    if (r5eVar.v >= k42Var.v) {
                        return;
                    }
                    if (!k42Var.j()) {
                        break;
                    }
                    if (b3.z(this, r5eVar, k42Var)) {
                        if (r5eVar.f()) {
                            r5eVar.e();
                            return;
                        }
                        return;
                    } else if (k42Var.f()) {
                        k42Var.e();
                    }
                }
            } else {
                k42Var = k42Var2;
            }
        }
    }

    public final Object E(ja3 ja3Var, Object obj) {
        fy1 fy1Var = new fy1(1, ayc.J(ja3Var));
        fy1Var.w();
        fy1Var.f(new acd(s()));
        Object objT = fy1Var.t();
        return objT == jc3.q ? objT : woi.a;
    }

    public final void F(Object obj, fy1 fy1Var) {
        fy1Var.f(new acd(s()));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object H(k42 k42Var, int i, long j, la3 la3Var) {
        qp1 qp1Var;
        j42 j42Var;
        k42 k42Var2;
        if (la3Var instanceof qp1) {
            qp1Var = (qp1) la3Var;
            int i2 = qp1Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qp1Var.x = i2 - Integer.MIN_VALUE;
            } else {
                qp1Var = new qp1(this, la3Var);
            }
        } else {
            qp1Var = new qp1(this, la3Var);
        }
        Object objT = qp1Var.v;
        int i3 = qp1Var.x;
        if (i3 == 0) {
            d26.N(objT);
            qp1Var.x = 1;
            fy1 fy1VarM = qgl.M(ayc.J(qp1Var));
            try {
                wzc wzcVar = new wzc(fy1VarM);
                Object objM = M(k42Var, i, j, wzcVar);
                if (objM != tp1.m) {
                    if (objM == tp1.o) {
                        if (j < u()) {
                            k42Var.b();
                        }
                        k42 k42Var3 = (k42) gf0.a.getObjectVolatile(this, G);
                        while (true) {
                            if (z()) {
                                fy1VarM.f(new j42(new h42(m())));
                                break;
                            }
                            long andIncrement = v.getAndIncrement(this);
                            long j2 = tp1.b;
                            long j3 = andIncrement / j2;
                            int i4 = (int) (andIncrement % j2);
                            if (k42Var3.v != j3) {
                                k42 k42VarH = h(j3, k42Var3);
                                if (k42VarH != null) {
                                    k42Var2 = k42VarH;
                                } else {
                                    continue;
                                }
                            } else {
                                k42Var2 = k42Var3;
                            }
                            Object objM2 = M(k42Var2, i4, andIncrement, wzcVar);
                            k42 k42Var4 = k42Var2;
                            if (objM2 == tp1.m) {
                                wzcVar.b(k42Var4, i4);
                                break;
                            }
                            if (objM2 == tp1.o) {
                                if (andIncrement < u()) {
                                    k42Var4.b();
                                }
                                k42Var3 = k42Var4;
                            } else {
                                if (objM2 == tp1.n) {
                                    throw new IllegalStateException("unexpected");
                                }
                                k42Var4.b();
                                j42Var = new j42(objM2);
                            }
                        }
                    } else {
                        k42Var.b();
                        j42Var = new j42(objM);
                    }
                    fy1VarM.u(j42Var, null);
                    break;
                }
                wzcVar.b(k42Var, i);
                objT = fy1VarM.t();
                jc3 jc3Var = jc3.q;
                if (objT == jc3Var) {
                    return jc3Var;
                }
            } catch (Throwable th) {
                fy1VarM.E();
                throw th;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objT);
        }
        return ((j42) objT).a;
    }

    public final void I(k6e k6eVar) {
        k42 k42Var;
        k42 k42Var2 = (k42) gf0.a.getObjectVolatile(this, G);
        while (!this.z()) {
            long andIncrement = v.getAndIncrement(this);
            long j = tp1.b;
            long j2 = andIncrement / j;
            int i = (int) (andIncrement % j);
            if (k42Var2.v != j2) {
                k42 k42VarH = this.h(j2, k42Var2);
                if (k42VarH != null) {
                    k42Var = k42VarH;
                } else {
                    continue;
                }
            } else {
                k42Var = k42Var2;
            }
            Object objM = this.M(k42Var, i, andIncrement, k6eVar);
            k42Var2 = k42Var;
            if (objM == tp1.m) {
                k6e k6eVar2 = k6eVar != 0 ? k6eVar : null;
                if (k6eVar2 != null) {
                    k6eVar2.u = k42Var2;
                    k6eVar2.v = i;
                    return;
                }
                return;
            }
            if (objM != tp1.o) {
                if (objM == tp1.n) {
                    ds.r("unexpected");
                    return;
                } else {
                    k42Var2.b();
                    k6eVar.w = objM;
                    return;
                }
            }
            if (andIncrement < this.u()) {
                k42Var2.b();
            }
            this = this;
            k6eVar = k6eVar;
        }
        k6eVar.w = tp1.l;
    }

    public final void J(u0j u0jVar, boolean z2) {
        if (u0jVar instanceof ey1) {
            ((ja3) u0jVar).f(new acd(z2 ? p() : s()));
            return;
        }
        if (u0jVar instanceof wzc) {
            ((wzc) u0jVar).q.f(new j42(new h42(m())));
            return;
        }
        if (!(u0jVar instanceof ip1)) {
            if (u0jVar instanceof k6e) {
                ((k6e) u0jVar).h(this, tp1.l);
                return;
            } else {
                qp3.i("Unexpected waiter: ", u0jVar);
                return;
            }
        }
        ip1 ip1Var = (ip1) u0jVar;
        fy1 fy1Var = ip1Var.t;
        fy1Var.getClass();
        ip1Var.t = null;
        ip1Var.q = tp1.l;
        Throwable thM = ip1Var.u.m();
        if (thM == null) {
            fy1Var.f(Boolean.FALSE);
        } else {
            fy1Var.f(new acd(thM));
        }
    }

    public final boolean K(Object obj, Object obj2) throws mc4 {
        if (obj instanceof k6e) {
            return ((k6e) obj).h(this, obj2) == 0;
        }
        if (obj instanceof wzc) {
            fy1 fy1Var = ((wzc) obj).q;
            j42 j42Var = new j42(obj2);
            k42 k42Var = tp1.a;
            mu5 mu5VarH = fy1Var.h(j42Var, null);
            if (mu5VarH == null) {
                return false;
            }
            fy1Var.D(mu5VarH);
            return true;
        }
        if (!(obj instanceof ip1)) {
            if (!(obj instanceof ey1)) {
                qp3.i("Unexpected receiver type: ", obj);
                return false;
            }
            ey1 ey1Var = (ey1) obj;
            k42 k42Var2 = tp1.a;
            mu5 mu5VarH2 = ey1Var.h(obj2, null);
            if (mu5VarH2 == null) {
                return false;
            }
            ey1Var.D(mu5VarH2);
            return true;
        }
        ip1 ip1Var = (ip1) obj;
        fy1 fy1Var2 = ip1Var.t;
        fy1Var2.getClass();
        ip1Var.t = null;
        ip1Var.q = obj2;
        Boolean bool = Boolean.TRUE;
        ip1Var.u.getClass();
        k42 k42Var3 = tp1.a;
        mu5 mu5VarH3 = fy1Var2.h(bool, null);
        if (mu5VarH3 == null) {
            return false;
        }
        fy1Var2.D(mu5VarH3);
        return true;
    }

    public final boolean L(Object obj, k42 k42Var, int i) {
        pji pjiVar;
        boolean z2 = obj instanceof ey1;
        woi woiVar = woi.a;
        if (z2) {
            ey1 ey1Var = (ey1) obj;
            k42 k42Var2 = tp1.a;
            mu5 mu5VarH = ey1Var.h(woiVar, null);
            if (mu5VarH == null) {
                return false;
            }
            ey1Var.D(mu5VarH);
            return true;
        }
        if (!(obj instanceof k6e)) {
            qp3.i("Unexpected waiter: ", obj);
            return false;
        }
        int iH = ((k6e) obj).h(this, woiVar);
        pji pjiVar2 = pji.q;
        pji pjiVar3 = pji.t;
        if (iH == 0) {
            pjiVar = pjiVar2;
        } else if (iH == 1) {
            pjiVar = pjiVar3;
        } else if (iH == 2) {
            pjiVar = pji.u;
        } else {
            if (iH != 3) {
                ds.r(bjb.n("Unexpected internal result: ", iH));
                return false;
            }
            pjiVar = pji.v;
        }
        if (pjiVar == pjiVar3) {
            k42Var.n(i, null);
        }
        return pjiVar == pjiVar2;
    }

    public final Object M(k42 k42Var, int i, long j, Object obj) {
        Object objL = k42Var.l(i);
        AtomicReferenceArray atomicReferenceArray = k42Var.z;
        long j2 = J;
        if (objL == null) {
            if (j >= (gf0.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (obj == null) {
                    return tp1.n;
                }
                if (k42Var.k(i, objL, obj)) {
                    g();
                    return tp1.m;
                }
            }
        } else if (objL == tp1.d && k42Var.k(i, objL, tp1.i)) {
            g();
            Object obj2 = atomicReferenceArray.get(i << 1);
            k42Var.n(i, null);
            return obj2;
        }
        while (true) {
            Object objL2 = k42Var.l(i);
            if (objL2 == null || objL2 == tp1.e) {
                if (j < (gf0.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                    if (k42Var.k(i, objL2, tp1.h)) {
                        g();
                        return tp1.o;
                    }
                } else {
                    if (obj == null) {
                        return tp1.n;
                    }
                    if (k42Var.k(i, objL2, obj)) {
                        g();
                        return tp1.m;
                    }
                }
            } else if (objL2 != tp1.d) {
                mu5 mu5Var = tp1.j;
                if (objL2 == mu5Var) {
                    return tp1.o;
                }
                if (objL2 == tp1.h) {
                    return tp1.o;
                }
                if (objL2 == tp1.l) {
                    g();
                    return tp1.o;
                }
                if (objL2 != tp1.g && k42Var.k(i, objL2, tp1.f)) {
                    boolean z2 = objL2 instanceof v0j;
                    if (z2) {
                        objL2 = ((v0j) objL2).a;
                    }
                    if (L(objL2, k42Var, i)) {
                        k42Var.o(i, tp1.i);
                        g();
                        Object obj3 = atomicReferenceArray.get(i << 1);
                        k42Var.n(i, null);
                        return obj3;
                    }
                    k42Var.o(i, mu5Var);
                    k42Var.i();
                    if (z2) {
                        g();
                    }
                    return tp1.o;
                }
            } else if (k42Var.k(i, objL2, tp1.i)) {
                g();
                Object obj4 = atomicReferenceArray.get(i << 1);
                k42Var.n(i, null);
                return obj4;
            }
        }
    }

    public final int N(k42 k42Var, int i, Object obj, long j, Object obj2, boolean z2) {
        k42Var.n(i, obj);
        if (z2) {
            return O(k42Var, i, obj, j, obj2, z2);
        }
        Object objL = k42Var.l(i);
        if (objL == null) {
            if (a(j)) {
                if (k42Var.k(i, null, tp1.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (k42Var.k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (objL instanceof u0j) {
            k42Var.n(i, null);
            if (K(objL, obj)) {
                k42Var.o(i, tp1.i);
                return 0;
            }
            mu5 mu5Var = tp1.k;
            if (k42Var.z.getAndSet((i << 1) + 1, mu5Var) == mu5Var) {
                return 5;
            }
            k42Var.m(i, true);
            return 5;
        }
        return O(k42Var, i, obj, j, obj2, z2);
    }

    public final int O(k42 k42Var, int i, Object obj, long j, Object obj2, boolean z2) {
        while (true) {
            Object objL = k42Var.l(i);
            if (objL == null) {
                if (!a(j) || z2) {
                    if (z2) {
                        if (k42Var.k(i, null, tp1.j)) {
                            k42Var.i();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (k42Var.k(i, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (k42Var.k(i, null, tp1.d)) {
                    break;
                }
            } else {
                if (objL != tp1.e) {
                    mu5 mu5Var = tp1.k;
                    if (objL == mu5Var) {
                        k42Var.n(i, null);
                        return 5;
                    }
                    if (objL == tp1.h) {
                        k42Var.n(i, null);
                        return 5;
                    }
                    if (objL == tp1.l) {
                        k42Var.n(i, null);
                        A();
                        return 4;
                    }
                    k42Var.n(i, null);
                    if (objL instanceof v0j) {
                        objL = ((v0j) objL).a;
                    }
                    if (K(objL, obj)) {
                        k42Var.o(i, tp1.i);
                        return 0;
                    }
                    if (k42Var.z.getAndSet((i << 1) + 1, mu5Var) != mu5Var) {
                        k42Var.m(i, true);
                    }
                    return 5;
                }
                if (k42Var.k(i, objL, tp1.d)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void P(long j) {
        rp1 rp1Var = this;
        if (rp1Var.C()) {
            return;
        }
        while (rp1Var.k() <= j) {
            rp1Var = this;
        }
        int i = tp1.c;
        int i2 = 0;
        while (true) {
            long j2 = F;
            if (i2 < i) {
                long jK = rp1Var.k();
                if (jK == (gf0.a.getLongVolatile(rp1Var, j2) & 4611686018427387903L) && jK == rp1Var.k()) {
                    return;
                } else {
                    i2++;
                }
            } else {
                while (true) {
                    Unsafe unsafe = gf0.a;
                    long longVolatile = unsafe.getLongVolatile(rp1Var, j2);
                    if (unsafe.compareAndSwapLong(rp1Var, F, longVolatile, 4611686018427387904L + (longVolatile & 4611686018427387903L))) {
                        break;
                    } else {
                        rp1Var = this;
                    }
                }
                while (true) {
                    long jK2 = rp1Var.k();
                    Unsafe unsafe2 = gf0.a;
                    long longVolatile2 = unsafe2.getLongVolatile(rp1Var, j2);
                    long j3 = longVolatile2 & 4611686018427387903L;
                    boolean z2 = (longVolatile2 & 4611686018427387904L) != 0;
                    if (jK2 == j3 && jK2 == rp1Var.k()) {
                        break;
                    }
                    if (z2) {
                        rp1Var = this;
                    } else {
                        rp1Var = this;
                        unsafe2.compareAndSwapLong(rp1Var, F, longVolatile2, j3 + 4611686018427387904L);
                    }
                }
                while (true) {
                    Unsafe unsafe3 = gf0.a;
                    long longVolatile3 = unsafe3.getLongVolatile(rp1Var, j2);
                    if (unsafe3.compareAndSwapLong(rp1Var, F, longVolatile3, longVolatile3 & 4611686018427387903L)) {
                        return;
                    } else {
                        rp1Var = this;
                    }
                }
            }
        }
    }

    public final boolean a(long j) {
        return j < k() || j < r() + ((long) this.q);
    }

    /* JADX WARN: Code duplicated, block: B:82:0x014f  */
    /* JADX WARN: Code duplicated, block: B:84:0x0152 A[RETURN] */
    @Override // defpackage.u8e
    public Object b(ja3 ja3Var, Object obj) {
        woi woiVar;
        jc3 jc3Var;
        Object objT;
        jc3 jc3Var2;
        int i;
        rp1 rp1Var = this;
        Unsafe unsafe = gf0.a;
        long j = I;
        k42 k42Var = (k42) unsafe.getObjectVolatile(rp1Var, j);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = u;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(rp1Var);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zY = rp1Var.y(andIncrement, false);
            int i2 = tp1.b;
            long j3 = i2;
            long j4 = j2 / j3;
            int i3 = (int) (j2 % j3);
            long j5 = k42Var.v;
            jc3 jc3Var3 = jc3.q;
            woiVar = woi.a;
            if (j5 != j4) {
                k42 k42VarI = rp1Var.i(j4, k42Var);
                if (k42VarI != null) {
                    k42Var = k42VarI;
                } else if (zY) {
                    Object objE = E(ja3Var, obj);
                    if (objE == jc3Var3) {
                        return objE;
                    }
                }
            }
            int iN = rp1Var.N(k42Var, i3, obj, j2, null, zY);
            if (iN == 0) {
                k42Var.b();
                return woiVar;
            }
            if (iN != 1) {
                if (iN == 2) {
                    if (!zY) {
                        break;
                    }
                    k42Var.i();
                    Object objE2 = E(ja3Var, obj);
                    if (objE2 == jc3Var3) {
                        return objE2;
                    }
                } else if (iN == 3) {
                    fy1 fy1VarM = qgl.M(ayc.J(ja3Var));
                    try {
                        int iN2 = N(k42Var, i3, obj, j2, fy1VarM, false);
                        if (iN2 != 0) {
                            if (iN2 == 1) {
                                jc3Var = jc3Var3;
                                fy1VarM.f(woiVar);
                            } else if (iN2 != 2) {
                                if (iN2 != 4) {
                                    String str = "unexpected";
                                    if (iN2 != 5) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    k42Var.b();
                                    k42 k42Var2 = (k42) gf0.a.getObjectVolatile(this, j);
                                    while (true) {
                                        long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                        long j6 = andIncrement2 & 1152921504606846975L;
                                        boolean zY2 = y(andIncrement2, false);
                                        int i4 = tp1.b;
                                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = atomicLongFieldUpdater;
                                        long j7 = i4;
                                        jc3Var = jc3Var3;
                                        long j8 = j6 / j7;
                                        int i5 = (int) (j6 % j7);
                                        if (k42Var2.v != j8) {
                                            k42 k42VarI2 = i(j8, k42Var2);
                                            if (k42VarI2 != null) {
                                                i = i5;
                                                k42Var2 = k42VarI2;
                                            } else if (!zY2) {
                                                atomicLongFieldUpdater = atomicLongFieldUpdater2;
                                                jc3Var3 = jc3Var;
                                            }
                                        } else {
                                            i = i5;
                                        }
                                        int iN3 = N(k42Var2, i, obj, j6, fy1VarM, zY2);
                                        if (iN3 == 0) {
                                            k42Var2.b();
                                        } else if (iN3 != 1) {
                                            if (iN3 == 2) {
                                                if (!zY2) {
                                                    fy1VarM.b(k42Var2, i + i4);
                                                    break;
                                                }
                                                k42Var2.i();
                                            } else {
                                                if (iN3 == 3) {
                                                    throw new IllegalStateException(str);
                                                }
                                                if (iN3 != 4) {
                                                    if (iN3 == 5) {
                                                        k42Var2.b();
                                                    }
                                                    str = str;
                                                    atomicLongFieldUpdater = atomicLongFieldUpdater2;
                                                    jc3Var3 = jc3Var;
                                                } else if (j6 < r()) {
                                                    k42Var2.b();
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    jc3Var = jc3Var3;
                                    if (j2 < r()) {
                                        k42Var.b();
                                    }
                                }
                                F(obj, fy1VarM);
                                break;
                            } else {
                                jc3Var = jc3Var3;
                                fy1VarM.b(k42Var, i3 + i2);
                            }
                            objT = fy1VarM.t();
                            jc3Var2 = jc3Var;
                            if (objT != jc3Var2) {
                                objT = woiVar;
                            }
                            if (objT == jc3Var2) {
                                return objT;
                            }
                        } else {
                            jc3Var = jc3Var3;
                            k42Var.b();
                        }
                        fy1VarM.f(woiVar);
                        objT = fy1VarM.t();
                        jc3Var2 = jc3Var;
                        if (objT != jc3Var2) {
                            objT = woiVar;
                        }
                        if (objT == jc3Var2) {
                            return objT;
                        }
                    } catch (Throwable th) {
                        fy1VarM.E();
                        throw th;
                    }
                } else if (iN != 4) {
                    if (iN == 5) {
                        k42Var.b();
                    }
                    rp1Var = this;
                } else {
                    if (j2 < r()) {
                        k42Var.b();
                    }
                    Object objE3 = E(ja3Var, obj);
                    if (objE3 == jc3Var3) {
                        return objE3;
                    }
                }
            } else {
                break;
            }
        }
        return woiVar;
    }

    public final boolean c(Throwable th, boolean z2) {
        boolean z3;
        Unsafe unsafe;
        long j;
        long longVolatile;
        long j2;
        Object objectVolatile;
        Unsafe unsafe2;
        Unsafe unsafe3;
        long j3;
        long longVolatile2;
        Unsafe unsafe4;
        long j4;
        long longVolatile3;
        if (z2) {
            do {
                unsafe4 = gf0.a;
                j4 = J;
                longVolatile3 = unsafe4.getLongVolatile(this, j4);
                if (((int) (longVolatile3 >> 60)) != 0) {
                    break;
                }
                k42 k42Var = tp1.a;
            } while (!unsafe4.compareAndSwapLong(this, j4, longVolatile3, (longVolatile3 & 1152921504606846975L) + 1152921504606846976L));
        }
        mu5 mu5Var = tp1.s;
        while (true) {
            Unsafe unsafe5 = gf0.a;
            long j5 = B;
            if (unsafe5.compareAndSwapObject(this, j5, mu5Var, th)) {
                z3 = true;
                break;
            }
            if (unsafe5.getObjectVolatile(this, j5) != mu5Var) {
                z3 = false;
                break;
            }
        }
        if (z2) {
            do {
                unsafe3 = gf0.a;
                j3 = J;
                longVolatile2 = unsafe3.getLongVolatile(this, j3);
            } while (!unsafe3.compareAndSwapLong(this, j3, longVolatile2, (longVolatile2 & 1152921504606846975L) + 3458764513820540928L));
        } else {
            do {
                unsafe = gf0.a;
                j = J;
                longVolatile = unsafe.getLongVolatile(this, j);
                int i = (int) (longVolatile >> 60);
                if (i == 0) {
                    j2 = (longVolatile & 1152921504606846975L) + 2305843009213693952L;
                } else {
                    if (i != 1) {
                        break;
                    }
                    j2 = (longVolatile & 1152921504606846975L) + 3458764513820540928L;
                }
            } while (!unsafe.compareAndSwapLong(this, j, longVolatile, j2));
        }
        A();
        if (z3) {
            loop3: while (true) {
                Unsafe unsafe6 = gf0.a;
                long j6 = E;
                objectVolatile = unsafe6.getObjectVolatile(this, j6);
                mu5 mu5Var2 = objectVolatile == null ? tp1.q : tp1.r;
                do {
                    unsafe2 = gf0.a;
                    if (unsafe2.compareAndSwapObject(this, E, objectVolatile, mu5Var2)) {
                        break loop3;
                    }
                } while (unsafe2.getObjectVolatile(this, j6) == objectVolatile);
            }
            if (objectVolatile != null) {
                bki.h(1, objectVolatile);
                ((gt5) objectVolatile).j(m());
                return z3;
            }
        }
        return z3;
    }

    @Override // defpackage.u8e
    public final boolean d(Throwable th) {
        return c(th, false);
    }

    public final k42 e(long j) {
        h23 h23Var;
        long j2;
        Unsafe unsafe;
        long j3;
        Unsafe unsafe2 = gf0.a;
        Object objectVolatile = unsafe2.getObjectVolatile(this, D);
        k42 k42Var = (k42) unsafe2.getObjectVolatile(this, I);
        if (k42Var.v > ((k42) objectVolatile).v) {
            objectVolatile = k42Var;
        }
        k42 k42Var2 = (k42) unsafe2.getObjectVolatile(this, G);
        if (k42Var2.v > ((k42) objectVolatile).v) {
            objectVolatile = k42Var2;
        }
        h23 h23Var2 = (h23) objectVolatile;
        loop0: while (true) {
            h23Var = h23Var2;
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h23.q;
                h23Var.getClass();
                Object objectVolatile2 = gf0.a.getObjectVolatile(h23Var, h23.t);
                mu5 mu5Var = g23.a;
                if (objectVolatile2 == mu5Var) {
                    break loop0;
                }
                h23Var2 = (h23) objectVolatile2;
                if (h23Var2 == null) {
                    do {
                        unsafe = gf0.a;
                        j3 = h23.t;
                        if (unsafe.compareAndSwapObject(h23Var, j3, (Object) null, mu5Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(h23Var, j3) == null);
                }
            }
        }
        k42 k42Var3 = (k42) h23Var;
        if (B()) {
            k42 k42Var4 = k42Var3;
            loop3: while (true) {
                int i = tp1.b - 1;
                while (true) {
                    if (-1 < i) {
                        j2 = (k42Var4.v * ((long) tp1.b)) + ((long) i);
                        if (j2 >= r()) {
                            while (true) {
                                Object objL = k42Var4.l(i);
                                if (objL != null && objL != tp1.e) {
                                    if (objL != tp1.d) {
                                        break;
                                    }
                                    break loop3;
                                }
                                if (k42Var4.k(i, objL, tp1.l)) {
                                    k42Var4.i();
                                    break;
                                }
                            }
                            i--;
                        }
                    } else {
                        k42Var4 = (k42) ((h23) gf0.a.getObjectVolatile(k42Var4, h23.u));
                        if (k42Var4 == null) {
                        }
                    }
                    j2 = -1;
                    break;
                }
            }
            if (j2 != -1) {
                f(j2);
            }
        }
        Object objU = null;
        loop6: for (k42 k42Var5 = k42Var3; k42Var5 != null; k42Var5 = (k42) ((h23) gf0.a.getObjectVolatile(k42Var5, h23.u))) {
            for (int i2 = tp1.b - 1; -1 < i2; i2--) {
                if ((k42Var5.v * ((long) tp1.b)) + ((long) i2) < j) {
                    break loop6;
                }
                while (true) {
                    Object objL2 = k42Var5.l(i2);
                    if (objL2 != null && objL2 != tp1.e) {
                        if (!(objL2 instanceof v0j)) {
                            if (!(objL2 instanceof u0j)) {
                                break;
                            }
                            if (k42Var5.k(i2, objL2, tp1.l)) {
                                objU = bf3.U(objU, objL2);
                                k42Var5.m(i2, true);
                                break;
                            }
                        } else {
                            if (k42Var5.k(i2, objL2, tp1.l)) {
                                objU = bf3.U(objU, ((v0j) objL2).a);
                                k42Var5.m(i2, true);
                                break;
                            }
                        }
                    } else {
                        if (k42Var5.k(i2, objL2, tp1.l)) {
                            k42Var5.i();
                            break;
                        }
                    }
                }
            }
        }
        if (objU != null) {
            if (!(objU instanceof ArrayList)) {
                J((u0j) objU, true);
                return k42Var3;
            }
            ArrayList arrayList = (ArrayList) objU;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                J((u0j) arrayList.get(size), true);
            }
        }
        return k42Var3;
    }

    public final void f(long j) {
        k42 k42Var = (k42) gf0.a.getObjectVolatile(this, G);
        while (true) {
            Unsafe unsafe = gf0.a;
            long j2 = H;
            long longVolatile = unsafe.getLongVolatile(this, j2);
            if (j < Math.max(((long) this.q) + longVolatile, this.k())) {
                return;
            }
            this = this;
            if (unsafe.compareAndSwapLong(this, j2, longVolatile, 1 + longVolatile)) {
                long j3 = tp1.b;
                long j4 = longVolatile / j3;
                int i = (int) (longVolatile % j3);
                if (k42Var.v != j4) {
                    k42 k42VarH = this.h(j4, k42Var);
                    if (k42VarH != null) {
                        k42Var = k42VarH;
                    }
                }
                k42 k42Var2 = k42Var;
                if (this.M(k42Var2, i, longVolatile, null) != tp1.o || longVolatile < this.u()) {
                    k42Var2.b();
                }
                k42Var = k42Var2;
            }
        }
    }

    public final void g() {
        long j;
        Object objA;
        if (C()) {
            return;
        }
        Unsafe unsafe = gf0.a;
        long j2 = D;
        k42 k42Var = (k42) unsafe.getObjectVolatile(this, j2);
        while (true) {
            long andIncrement = w.getAndIncrement(this);
            long j3 = andIncrement / ((long) tp1.b);
            if (u() <= andIncrement) {
                if (k42Var.v < j3 && k42Var.c() != null) {
                    D(j3, k42Var);
                }
                v(1L);
                return;
            }
            if (k42Var.v != j3) {
                sp1 sp1Var = sp1.z;
                while (true) {
                    objA = g23.a(k42Var, j3, sp1Var);
                    if (ul8.G(objA)) {
                        j = j2;
                        break;
                    }
                    r5e r5eVarE = ul8.E(objA);
                    while (true) {
                        r5e r5eVar = (r5e) gf0.a.getObjectVolatile(this, j2);
                        j = j2;
                        if (r5eVar.v >= r5eVarE.v) {
                            break;
                        }
                        if (!r5eVarE.j()) {
                            break;
                        }
                        if (b3.A(this, r5eVar, r5eVarE)) {
                            if (!r5eVar.f()) {
                                break;
                            }
                            r5eVar.e();
                            break;
                        } else {
                            if (r5eVarE.f()) {
                                r5eVarE.e();
                            }
                            j2 = j;
                        }
                    }
                    j2 = j;
                }
                k42 k42Var2 = null;
                if (ul8.G(objA)) {
                    A();
                    D(j3, k42Var);
                    v(1L);
                } else {
                    k42 k42Var3 = (k42) ul8.E(objA);
                    long j4 = k42Var3.v;
                    if (j4 > j3) {
                        long j5 = ((long) tp1.b) * j4;
                        if (gf0.a.compareAndSwapLong(this, C, 1 + andIncrement, j5)) {
                            v(j5 - andIncrement);
                        } else {
                            v(1L);
                        }
                    } else {
                        k42Var2 = k42Var3;
                    }
                }
                if (k42Var2 == null) {
                    continue;
                } else {
                    k42Var = k42Var2;
                }
                j2 = j;
            } else {
                j = j2;
            }
            int i = (int) (andIncrement % ((long) tp1.b));
            Object objL = k42Var.l(i);
            boolean z2 = objL instanceof u0j;
            long j6 = H;
            if (!z2 || andIncrement < gf0.a.getLongVolatile(this, j6) || !k42Var.k(i, objL, tp1.g)) {
                while (true) {
                    Object objL2 = k42Var.l(i);
                    if (objL2 instanceof u0j) {
                        if (andIncrement < gf0.a.getLongVolatile(this, j6)) {
                            if (k42Var.k(i, objL2, new v0j((u0j) objL2))) {
                                v(1L);
                                return;
                            }
                        } else if (k42Var.k(i, objL2, tp1.g)) {
                            if (!L(objL2, k42Var, i)) {
                                k42Var.o(i, tp1.j);
                                k42Var.i();
                                break;
                            } else {
                                k42Var.o(i, tp1.d);
                                v(1L);
                                return;
                            }
                        }
                    } else {
                        if (objL2 == tp1.j) {
                            break;
                        }
                        if (objL2 == null) {
                            if (k42Var.k(i, objL2, tp1.e)) {
                                v(1L);
                                return;
                            }
                        } else if (objL2 == tp1.d || objL2 == tp1.h || objL2 == tp1.i || objL2 == tp1.k || objL2 == tp1.l) {
                            v(1L);
                            return;
                        } else if (objL2 != tp1.f) {
                            qp3.i("Unexpected cell state: ", objL2);
                            return;
                        }
                    }
                }
                v(1L);
            } else if (L(objL, k42Var, i)) {
                k42Var.o(i, tp1.d);
                v(1L);
                return;
            } else {
                k42Var.o(i, tp1.j);
                k42Var.i();
                v(1L);
            }
            j2 = j;
        }
    }

    public final k42 h(long j, k42 k42Var) {
        Object objA;
        k42 k42Var2;
        Unsafe unsafe;
        long j2;
        long longVolatile;
        Unsafe unsafe2;
        k42 k42Var3 = tp1.a;
        sp1 sp1Var = sp1.z;
        loop0: while (true) {
            objA = g23.a(k42Var, j, sp1Var);
            if (ul8.G(objA)) {
                break;
            }
            r5e r5eVarE = ul8.E(objA);
            while (true) {
                Unsafe unsafe3 = gf0.a;
                long j3 = G;
                r5e r5eVar = (r5e) unsafe3.getObjectVolatile(this, j3);
                if (r5eVar.v >= r5eVarE.v) {
                    break loop0;
                }
                if (r5eVarE.j()) {
                    do {
                        unsafe2 = gf0.a;
                        if (unsafe2.compareAndSwapObject(this, G, r5eVar, r5eVarE)) {
                            if (!r5eVar.f()) {
                                break loop0;
                            }
                            r5eVar.e();
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(this, j3) == r5eVar);
                    if (r5eVarE.f()) {
                        r5eVarE.e();
                    }
                }
            }
        }
        if (ul8.G(objA)) {
            A();
            if (k42Var.v * ((long) tp1.b) < u()) {
                k42Var.b();
                return null;
            }
        } else {
            k42 k42Var4 = (k42) ul8.E(objA);
            long j4 = k42Var4.v;
            if (C() || j > k() / ((long) tp1.b)) {
                k42Var2 = k42Var4;
                break;
            }
            loop3: while (true) {
                Unsafe unsafe4 = gf0.a;
                long j5 = D;
                r5e r5eVar2 = (r5e) unsafe4.getObjectVolatile(this, j5);
                if (r5eVar2.v >= j4 || !k42Var4.j()) {
                    k42Var2 = k42Var4;
                    break;
                }
                while (true) {
                    Unsafe unsafe5 = gf0.a;
                    k42Var2 = k42Var4;
                    if (unsafe5.compareAndSwapObject(this, D, r5eVar2, k42Var4)) {
                        if (!r5eVar2.f()) {
                            break loop3;
                        }
                        r5eVar2.e();
                        break loop3;
                    }
                    if (unsafe5.getObjectVolatile(this, j5) != r5eVar2) {
                        break;
                    }
                    k42Var4 = k42Var2;
                }
                if (k42Var2.f()) {
                    k42Var2.e();
                }
                k42Var4 = k42Var2;
            }
            if (j4 <= j) {
                return k42Var2;
            }
            long j6 = j4 * ((long) tp1.b);
            do {
                unsafe = gf0.a;
                j2 = H;
                longVolatile = unsafe.getLongVolatile(this, j2);
                if (longVolatile >= j6) {
                    break;
                }
            } while (!unsafe.compareAndSwapLong(this, j2, longVolatile, j6));
            if (j4 * ((long) tp1.b) < u()) {
                k42Var2.b();
            }
        }
        return null;
    }

    public final k42 i(long j, k42 k42Var) {
        Object objA;
        k42 k42Var2;
        long j2;
        Unsafe unsafe;
        rp1 rp1Var = this;
        k42 k42Var3 = tp1.a;
        sp1 sp1Var = sp1.z;
        loop0: while (true) {
            objA = g23.a(k42Var, j, sp1Var);
            if (ul8.G(objA)) {
                break;
            }
            r5e r5eVarE = ul8.E(objA);
            while (true) {
                Unsafe unsafe2 = gf0.a;
                long j3 = I;
                r5e r5eVar = (r5e) unsafe2.getObjectVolatile(rp1Var, j3);
                if (r5eVar.v >= r5eVarE.v) {
                    break loop0;
                }
                if (r5eVarE.j()) {
                    do {
                        unsafe = gf0.a;
                        if (unsafe.compareAndSwapObject(rp1Var, I, r5eVar, r5eVarE)) {
                            if (!r5eVar.f()) {
                                break loop0;
                            }
                            r5eVar.e();
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(rp1Var, j3) == r5eVar);
                    if (r5eVarE.f()) {
                        r5eVarE.e();
                    }
                }
            }
        }
        k42 k42Var4 = null;
        if (ul8.G(objA)) {
            rp1Var.A();
            if (k42Var.v * ((long) tp1.b) >= rp1Var.r()) {
                return null;
            }
            k42Var.b();
            return null;
        }
        k42 k42Var5 = (k42) ul8.E(objA);
        long j4 = k42Var5.v;
        if (j4 <= j) {
            return k42Var5;
        }
        long j5 = j4 * ((long) tp1.b);
        while (true) {
            Unsafe unsafe3 = gf0.a;
            long j6 = J;
            long longVolatile = unsafe3.getLongVolatile(rp1Var, j6);
            long j7 = 1152921504606846975L & longVolatile;
            if (j7 >= j5) {
                k42Var2 = k42Var4;
                j2 = j4;
                break;
            }
            k42Var2 = k42Var4;
            j2 = j4;
            if (unsafe3.compareAndSwapLong(rp1Var, j6, longVolatile, j7 + (((long) ((int) (longVolatile >> 60))) << 60))) {
                break;
            }
            rp1Var = this;
            k42Var4 = k42Var2;
            j4 = j2;
        }
        if (j2 * ((long) tp1.b) >= r()) {
            return k42Var2;
        }
        k42Var5.b();
        return k42Var2;
    }

    @Override // defpackage.s32
    public final ip1 iterator() {
        return new ip1(this);
    }

    @Override // defpackage.u8e
    public Object j(Object obj) {
        rp1 rp1Var = this;
        Unsafe unsafe = gf0.a;
        long longVolatile = unsafe.getLongVolatile(rp1Var, J);
        long j = 1152921504606846975L;
        boolean z2 = rp1Var.y(longVolatile, false) ? false : !rp1Var.a(longVolatile & 1152921504606846975L);
        i42 i42Var = j42.b;
        if (z2) {
            return i42Var;
        }
        Object obj2 = tp1.j;
        k42 k42Var = (k42) unsafe.getObjectVolatile(rp1Var, I);
        while (true) {
            long andIncrement = u.getAndIncrement(rp1Var);
            long j2 = andIncrement & j;
            boolean zY = rp1Var.y(andIncrement, false);
            int i = tp1.b;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (k42Var.v != j4) {
                k42 k42VarI = rp1Var.i(j4, k42Var);
                if (k42VarI != null) {
                    k42Var = k42VarI;
                } else {
                    if (zY) {
                        return new h42(rp1Var.s());
                    }
                    j = 1152921504606846975L;
                }
            }
            int iN = rp1Var.N(k42Var, i2, obj, j2, obj2, zY);
            woi woiVar = woi.a;
            if (iN == 0) {
                k42Var.b();
                return woiVar;
            }
            if (iN == 1) {
                return woiVar;
            }
            if (iN == 2) {
                if (zY) {
                    k42Var.i();
                    return new h42(s());
                }
                u0j u0jVar = obj2 instanceof u0j ? (u0j) obj2 : null;
                if (u0jVar != null) {
                    u0jVar.b(k42Var, i2 + i);
                }
                k42Var.i();
                return i42Var;
            }
            if (iN == 3) {
                ds.r("unexpected");
                return null;
            }
            if (iN == 4) {
                if (j2 < r()) {
                    k42Var.b();
                }
                return new h42(s());
            }
            if (iN == 5) {
                k42Var.b();
            }
            j = 1152921504606846975L;
            rp1Var = this;
        }
    }

    public final long k() {
        return gf0.a.getLongVolatile(this, C);
    }

    @Override // defpackage.s32
    public final void l(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        c(cancellationException, true);
    }

    public final Throwable m() {
        return (Throwable) gf0.a.getObjectVolatile(this, B);
    }

    @Override // defpackage.s32
    public final gy0 n() {
        lp1 lp1Var = lp1.z;
        bki.h(3, lp1Var);
        mp1 mp1Var = mp1.z;
        bki.h(3, mp1Var);
        return new gy0(this, lp1Var, mp1Var, this.t, (byte) 15);
    }

    @Override // defpackage.s32
    public final gy0 o() {
        np1 np1Var = np1.z;
        bki.h(3, np1Var);
        op1 op1Var = op1.z;
        bki.h(3, op1Var);
        return new gy0(this, np1Var, op1Var, this.t, (byte) 15);
    }

    public final Throwable p() {
        Throwable thM = m();
        return thM == null ? new vi2() : thM;
    }

    @Override // defpackage.s32
    public final Object q() {
        k42 k42Var;
        Unsafe unsafe = gf0.a;
        long longVolatile = unsafe.getLongVolatile(this, H);
        long longVolatile2 = unsafe.getLongVolatile(this, J);
        if (y(longVolatile2, true)) {
            return new h42(m());
        }
        long j = longVolatile2 & 1152921504606846975L;
        i42 i42Var = j42.b;
        if (longVolatile >= j) {
            return i42Var;
        }
        Object obj = tp1.k;
        k42 k42Var2 = (k42) unsafe.getObjectVolatile(this, G);
        while (!this.z()) {
            long andIncrement = v.getAndIncrement(this);
            long j2 = tp1.b;
            long j3 = andIncrement / j2;
            int i = (int) (andIncrement % j2);
            if (k42Var2.v != j3) {
                k42 k42VarH = this.h(j3, k42Var2);
                if (k42VarH != null) {
                    k42Var = k42VarH;
                } else {
                    continue;
                }
            } else {
                k42Var = k42Var2;
            }
            rp1 rp1Var = this;
            Object objM = rp1Var.M(k42Var, i, andIncrement, obj);
            k42Var2 = k42Var;
            if (objM == tp1.m) {
                u0j u0jVar = obj instanceof u0j ? (u0j) obj : null;
                if (u0jVar != null) {
                    u0jVar.b(k42Var2, i);
                }
                rp1Var.P(andIncrement);
                k42Var2.i();
                return i42Var;
            }
            if (objM != tp1.o) {
                if (objM != tp1.n) {
                    k42Var2.b();
                    return objM;
                }
                ds.r("unexpected");
                return null;
            }
            if (andIncrement < rp1Var.u()) {
                k42Var2.b();
            }
            this = rp1Var;
        }
        return new h42(this.m());
    }

    public final long r() {
        return gf0.a.getLongVolatile(this, H);
    }

    public final Throwable s() {
        Throwable thM = m();
        return thM == null ? new uh2("Channel was closed", (byte) 1) : thM;
    }

    @Override // defpackage.s32
    public final Object t(ja3 ja3Var) throws Throwable {
        k42 k42Var;
        Throwable th;
        k42 k42Var2;
        Unsafe unsafe = gf0.a;
        long j = G;
        k42 k42Var3 = (k42) unsafe.getObjectVolatile(this, j);
        while (!this.z()) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = v;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j2 = tp1.b;
            long j3 = andIncrement / j2;
            int i = (int) (andIncrement % j2);
            if (k42Var3.v != j3) {
                k42 k42VarH = this.h(j3, k42Var3);
                if (k42VarH != null) {
                    k42Var = k42VarH;
                } else {
                    continue;
                }
            } else {
                k42Var = k42Var3;
            }
            rp1 rp1Var = this;
            Object objM = rp1Var.M(k42Var, i, andIncrement, null);
            mu5 mu5Var = tp1.m;
            if (objM == mu5Var) {
                ds.r("unexpected");
                return null;
            }
            mu5 mu5Var2 = tp1.o;
            if (objM == mu5Var2) {
                if (andIncrement < rp1Var.u()) {
                    k42Var.b();
                }
                this = rp1Var;
                k42Var3 = k42Var;
            } else {
                if (objM != tp1.n) {
                    k42Var.b();
                    return objM;
                }
                fy1 fy1VarM = qgl.M(ayc.J(ja3Var));
                try {
                    Object objM2 = rp1Var.M(k42Var, i, andIncrement, fy1VarM);
                    if (objM2 != mu5Var) {
                        if (objM2 == mu5Var2) {
                            if (andIncrement < rp1Var.u()) {
                                k42Var.b();
                            }
                            k42 k42Var4 = (k42) gf0.a.getObjectVolatile(rp1Var, j);
                            while (true) {
                                if (rp1Var.z()) {
                                    fy1VarM.f(new acd(rp1Var.p()));
                                    break;
                                }
                                fy1 fy1Var = fy1VarM;
                                try {
                                    long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(rp1Var);
                                    long j4 = tp1.b;
                                    long j5 = andIncrement2 / j4;
                                    int i2 = (int) (andIncrement2 % j4);
                                    if (k42Var4.v != j5) {
                                        try {
                                            k42 k42VarH2 = rp1Var.h(j5, k42Var4);
                                            if (k42VarH2 == null) {
                                                fy1VarM = fy1Var;
                                            } else {
                                                k42Var2 = k42VarH2;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            fy1VarM = fy1Var;
                                            fy1VarM.E();
                                            throw th;
                                        }
                                    } else {
                                        k42Var2 = k42Var4;
                                    }
                                    rp1 rp1Var2 = rp1Var;
                                    objM2 = rp1Var2.M(k42Var2, i2, andIncrement2, fy1Var);
                                    rp1Var = rp1Var2;
                                    k42 k42Var5 = k42Var2;
                                    fy1VarM = fy1Var;
                                    if (objM2 == tp1.m) {
                                        fy1VarM.b(k42Var5, i2);
                                        break;
                                    }
                                    if (objM2 == tp1.o) {
                                        if (andIncrement2 < rp1Var.u()) {
                                            k42Var5.b();
                                        }
                                        k42Var4 = k42Var5;
                                    } else {
                                        if (objM2 == tp1.n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        k42Var5.b();
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    fy1VarM = fy1Var;
                                    th = th;
                                    fy1VarM.E();
                                    throw th;
                                }
                            }
                        } else {
                            k42Var.b();
                        }
                        fy1VarM.u(objM2, null);
                        break;
                    }
                    fy1VarM.b(k42Var, i);
                    return fy1VarM.t();
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        }
        Throwable thP = this.p();
        int i3 = i4g.a;
        throw thP;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        Unsafe unsafe = gf0.a;
        int longVolatile = (int) (unsafe.getLongVolatile(this, J) >> 60);
        if (longVolatile == 2) {
            sb.append("closed,");
        } else if (longVolatile == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.q + ',');
        sb.append("data=[");
        int i = 0;
        List listO = bn1.O(unsafe.getObjectVolatile(this, G), unsafe.getObjectVolatile(this, I), unsafe.getObjectVolatile(this, D));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listO) {
            if (((k42) obj) != tp1.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            w46.b();
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j = ((k42) next).v;
            do {
                Object next2 = it.next();
                long j2 = ((k42) next2).v;
                if (j > j2) {
                    next = next2;
                    j = j2;
                }
            } while (it.hasNext());
        }
        k42 k42Var = (k42) next;
        long jR = r();
        long jU = u();
        loop2: while (true) {
            int i2 = tp1.b;
            for (int i3 = i; i3 < i2; i3++) {
                long j3 = (k42Var.v * ((long) tp1.b)) + ((long) i3);
                if (j3 >= jU && j3 >= jR) {
                    break loop2;
                }
                Object objL = k42Var.l(i3);
                Object obj2 = k42Var.z.get(i3 << 1);
                if (objL instanceof ey1) {
                    string = (jU > j3 || j3 >= jR) ? (jR > j3 || j3 >= jU) ? "cont" : "send" : "receive";
                } else if (objL instanceof k6e) {
                    string = (jU > j3 || j3 >= jR) ? (jR > j3 || j3 >= jU) ? "select" : "onSend" : "onReceive";
                } else if (objL instanceof wzc) {
                    string = "receiveCatching";
                } else if (objL instanceof v0j) {
                    string = "EB(" + objL + ')';
                } else if (e77.i(objL, tp1.f) || e77.i(objL, tp1.g)) {
                    string = "resuming_sender";
                } else {
                    if (objL != null && !objL.equals(tp1.e) && !objL.equals(tp1.i) && !objL.equals(tp1.h) && !objL.equals(tp1.k) && !objL.equals(tp1.j) && !objL.equals(tp1.l)) {
                        string = objL.toString();
                    }
                }
                if (obj2 != null) {
                    sb.append("(" + string + ',' + obj2 + "),");
                } else {
                    sb.append(string + ',');
                }
            }
            k42Var = (k42) k42Var.c();
            if (k42Var == null) {
                break;
            }
            i = 0;
        }
        if (xcg.Y0(sb) == ',') {
            sb.deleteCharAt(sb.length() - 1).getClass();
        }
        sb.append("]");
        return sb.toString();
    }

    public final long u() {
        return gf0.a.getLongVolatile(this, J) & 1152921504606846975L;
    }

    public final void v(long j) {
        if ((x.addAndGet(this, j) & 4611686018427387904L) != 0) {
            while ((gf0.a.getLongVolatile(this, F) & 4611686018427387904L) != 0) {
            }
        }
    }

    @Override // defpackage.s32
    public final Object x(io2 io2Var) {
        return G(this, io2Var);
    }

    public final boolean y(long j, boolean z2) {
        int i = (int) (j >> 60);
        if (i != 0 && i != 1) {
            if (i == 2) {
                e(j & 1152921504606846975L);
                if (z2) {
                    while (true) {
                        Unsafe unsafe = gf0.a;
                        long j2 = G;
                        k42 k42VarH = (k42) unsafe.getObjectVolatile(this, j2);
                        long jR = r();
                        if (u() <= jR) {
                            break;
                        }
                        long j3 = tp1.b;
                        long j4 = jR / j3;
                        if (k42VarH.v != j4 && (k42VarH = h(j4, k42VarH)) == null) {
                            if (((k42) unsafe.getObjectVolatile(this, j2)).v < j4) {
                                break;
                            }
                        } else {
                            k42VarH.b();
                            int i2 = (int) (jR % j3);
                            while (true) {
                                Object objL = k42VarH.l(i2);
                                if (objL != null && objL != tp1.e) {
                                    if (objL != tp1.d && (objL == tp1.j || objL == tp1.l || objL == tp1.i || objL == tp1.h || (objL != tp1.g && (objL == tp1.f || jR != r())))) {
                                        break;
                                        break;
                                        break;
                                        break;
                                        break;
                                        break;
                                    }
                                } else if (k42VarH.k(i2, objL, tp1.h)) {
                                    g();
                                    break;
                                }
                            }
                            gf0.a.compareAndSwapLong(this, H, jR, jR + 1);
                        }
                    }
                }
            } else {
                if (i != 3) {
                    w46.h(bjb.C(i, "unexpected close status: "));
                    return false;
                }
                k42 k42VarE = e(j & 1152921504606846975L);
                Object objU = null;
                loop0: do {
                    for (int i3 = tp1.b - 1; -1 < i3; i3--) {
                        long j5 = (k42VarE.v * ((long) tp1.b)) + ((long) i3);
                        while (true) {
                            Object objL2 = k42VarE.l(i3);
                            if (objL2 == tp1.i) {
                                break loop0;
                            }
                            if (objL2 != tp1.d) {
                                if (objL2 != tp1.e && objL2 != null) {
                                    if (!(objL2 instanceof u0j) && !(objL2 instanceof v0j)) {
                                        mu5 mu5Var = tp1.g;
                                        if (objL2 == mu5Var || objL2 == tp1.f) {
                                            break loop0;
                                        }
                                        if (objL2 != mu5Var) {
                                            break;
                                        }
                                    } else {
                                        if (j5 < r()) {
                                            break loop0;
                                        }
                                        u0j u0jVar = objL2 instanceof v0j ? ((v0j) objL2).a : (u0j) objL2;
                                        if (k42VarE.k(i3, objL2, tp1.l)) {
                                            objU = bf3.U(objU, u0jVar);
                                            k42VarE.n(i3, null);
                                            k42VarE.i();
                                            break;
                                        }
                                    }
                                } else {
                                    if (k42VarE.k(i3, objL2, tp1.l)) {
                                        k42VarE.i();
                                        break;
                                    }
                                }
                            } else {
                                if (j5 < r()) {
                                    break loop0;
                                }
                                if (k42VarE.k(i3, objL2, tp1.l)) {
                                    k42VarE.n(i3, null);
                                    k42VarE.i();
                                    break;
                                }
                            }
                        }
                    }
                    k42VarE = (k42) ((h23) gf0.a.getObjectVolatile(k42VarE, h23.u));
                } while (k42VarE != null);
                if (objU != null) {
                    if (objU instanceof ArrayList) {
                        ArrayList arrayList = (ArrayList) objU;
                        for (int size = arrayList.size() - 1; -1 < size; size--) {
                            J((u0j) arrayList.get(size), false);
                        }
                    } else {
                        J((u0j) objU, false);
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean z() {
        return y(gf0.a.getLongVolatile(this, J), true);
    }
}
