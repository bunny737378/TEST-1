package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public class p8e {
    public static final /* synthetic */ AtomicLongFieldUpdater u;
    public static final /* synthetic */ AtomicLongFieldUpdater v;
    public static final /* synthetic */ AtomicIntegerFieldUpdater w;
    public static final /* synthetic */ long x;
    public static final /* synthetic */ long y;
    public static final /* synthetic */ long z;
    private volatile /* synthetic */ int _availablePermits$volatile;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    public final int q;
    public final gv0 t;
    private volatile /* synthetic */ Object tail$volatile;

    static {
        Unsafe unsafe = gf0.a;
        y = unsafe.objectFieldOffset(p8e.class.getDeclaredField("head$volatile"));
        u = AtomicLongFieldUpdater.newUpdater(p8e.class, "deqIdx$volatile");
        z = unsafe.objectFieldOffset(p8e.class.getDeclaredField("tail$volatile"));
        v = AtomicLongFieldUpdater.newUpdater(p8e.class, "enqIdx$volatile");
        w = AtomicIntegerFieldUpdater.newUpdater(p8e.class, "_availablePermits$volatile");
        x = unsafe.objectFieldOffset(p8e.class.getDeclaredField("_availablePermits$volatile"));
    }

    public p8e(int i) {
        this.q = i;
        if (i <= 0) {
            ds.g(bjb.C(i, "Semaphore should have at least 1 permit, but had "));
            throw null;
        }
        if (i < 0) {
            ds.g(bjb.C(i, "The number of acquired permits should be in 0.."));
            throw null;
        }
        s8e s8eVar = new s8e(0L, null, 2);
        this.head$volatile = s8eVar;
        this.tail$volatile = s8eVar;
        this._availablePermits$volatile = i;
        this.t = new gv0((Object) this, (byte) 8);
    }

    public final Object a(ja3 ja3Var) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int andDecrement;
        int i;
        do {
            atomicIntegerFieldUpdater = w;
            andDecrement = atomicIntegerFieldUpdater.getAndDecrement(this);
            i = this.q;
        } while (andDecrement > i);
        woi woiVar = woi.a;
        if (andDecrement <= 0) {
            fy1 fy1VarM = qgl.M(ayc.J(ja3Var));
            try {
                if (!b(fy1VarM)) {
                    while (true) {
                        int andDecrement2 = atomicIntegerFieldUpdater.getAndDecrement(this);
                        if (andDecrement2 <= i) {
                            if (andDecrement2 > 0) {
                                fy1VarM.u(woiVar, this.t);
                                break;
                            }
                            if (b(fy1VarM)) {
                                break;
                            }
                        }
                    }
                }
                Object objT = fy1VarM.t();
                jc3 jc3Var = jc3.q;
                if (objT != jc3Var) {
                    objT = woiVar;
                }
                if (objT == jc3Var) {
                    return objT;
                }
            } catch (Throwable th) {
                fy1VarM.E();
                throw th;
            }
        }
        return woiVar;
    }

    public final boolean b(u0j u0jVar) {
        Object objA;
        Unsafe unsafe;
        p8e p8eVar = this;
        Unsafe unsafe2 = gf0.a;
        long j = z;
        s8e s8eVar = (s8e) unsafe2.getObjectVolatile(p8eVar, j);
        long andIncrement = v.getAndIncrement(p8eVar);
        n8e n8eVar = n8e.z;
        long j2 = andIncrement / ((long) r8e.f);
        loop0: while (true) {
            objA = g23.a(s8eVar, j2, n8eVar);
            if (ul8.G(objA)) {
                break;
            }
            r5e r5eVarE = ul8.E(objA);
            while (true) {
                r5e r5eVar = (r5e) gf0.a.getObjectVolatile(p8eVar, j);
                if (r5eVar.v >= r5eVarE.v) {
                    p8eVar = this;
                    break loop0;
                }
                if (!r5eVarE.j()) {
                    break;
                }
                do {
                    unsafe = gf0.a;
                    p8eVar = this;
                    if (unsafe.compareAndSwapObject(p8eVar, z, r5eVar, r5eVarE)) {
                        if (!r5eVar.f()) {
                            break loop0;
                        }
                        r5eVar.e();
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(p8eVar, j) == r5eVar);
                if (r5eVarE.f()) {
                    r5eVarE.e();
                }
            }
            p8eVar = this;
        }
        s8e s8eVar2 = (s8e) ul8.E(objA);
        AtomicReferenceArray atomicReferenceArray = s8eVar2.y;
        int i = (int) (andIncrement % ((long) r8e.f));
        while (!atomicReferenceArray.compareAndSet(i, null, u0jVar)) {
            if (atomicReferenceArray.get(i) != null) {
                mu5 mu5Var = r8e.b;
                mu5 mu5Var2 = r8e.c;
                while (!atomicReferenceArray.compareAndSet(i, mu5Var, mu5Var2)) {
                    if (atomicReferenceArray.get(i) != mu5Var) {
                        return false;
                    }
                }
                ((ey1) u0jVar).u(woi.a, p8eVar.t);
                return true;
            }
        }
        u0jVar.b(s8eVar2, i);
        return true;
    }

    public final void d() {
        Unsafe unsafe;
        long j;
        int intVolatile;
        int i;
        Object objA;
        boolean z2;
        Unsafe unsafe2;
        do {
            int andIncrement = w.getAndIncrement(this);
            int i2 = this.q;
            if (andIncrement >= i2) {
                do {
                    unsafe = gf0.a;
                    j = x;
                    intVolatile = unsafe.getIntVolatile(this, j);
                    i = this.q;
                    if (intVolatile <= i) {
                        break;
                    }
                } while (!unsafe.compareAndSwapInt(this, j, intVolatile, i));
                ds.r(bjb.n("The number of released permits cannot be greater than ", i2));
                return;
            }
            if (andIncrement >= 0) {
                return;
            }
            Unsafe unsafe3 = gf0.a;
            long j2 = y;
            s8e s8eVar = (s8e) unsafe3.getObjectVolatile(this, j2);
            long andIncrement2 = u.getAndIncrement(this);
            long j3 = andIncrement2 / ((long) r8e.f);
            o8e o8eVar = o8e.z;
            while (true) {
                objA = g23.a(s8eVar, j3, o8eVar);
                if (ul8.G(objA)) {
                    break;
                }
                r5e r5eVarE = ul8.E(objA);
                while (true) {
                    r5e r5eVar = (r5e) gf0.a.getObjectVolatile(this, j2);
                    if (r5eVar.v >= r5eVarE.v) {
                        break;
                    }
                    if (r5eVarE.j()) {
                        do {
                            unsafe2 = gf0.a;
                            if (unsafe2.compareAndSwapObject(this, y, r5eVar, r5eVarE)) {
                                if (!r5eVar.f()) {
                                    break;
                                }
                                r5eVar.e();
                                break;
                            }
                        } while (unsafe2.getObjectVolatile(this, j2) == r5eVar);
                        if (r5eVarE.f()) {
                            r5eVarE.e();
                        }
                    }
                }
            }
            s8e s8eVar2 = (s8e) ul8.E(objA);
            AtomicReferenceArray atomicReferenceArray = s8eVar2.y;
            s8eVar2.b();
            z2 = false;
            if (s8eVar2.v <= j3) {
                int i3 = (int) (andIncrement2 % ((long) r8e.f));
                Object andSet = atomicReferenceArray.getAndSet(i3, r8e.b);
                if (andSet == null) {
                    int i4 = r8e.a;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= i4) {
                            mu5 mu5Var = r8e.b;
                            mu5 mu5Var2 = r8e.d;
                            do {
                                if (atomicReferenceArray.compareAndSet(i3, mu5Var, mu5Var2)) {
                                    z2 = true;
                                    break;
                                }
                            } while (atomicReferenceArray.get(i3) == mu5Var);
                            z2 = !z2;
                            break;
                        }
                        if (atomicReferenceArray.get(i3) == r8e.c) {
                            z2 = true;
                            break;
                        }
                        i5++;
                    }
                } else if (andSet != r8e.e) {
                    boolean z3 = andSet instanceof ey1;
                    woi woiVar = woi.a;
                    if (z3) {
                        ey1 ey1Var = (ey1) andSet;
                        mu5 mu5VarH = ey1Var.h(woiVar, this.t);
                        if (mu5VarH != null) {
                            ey1Var.D(mu5VarH);
                            z2 = true;
                            break;
                            break;
                        }
                    } else if (!(andSet instanceof k6e)) {
                        qp3.i("unexpected: ", andSet);
                        return;
                    } else if (((k6e) andSet).h(this, woiVar) == 0) {
                        z2 = true;
                        break;
                        break;
                    }
                }
            }
        } while (!z2);
    }
}
