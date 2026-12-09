package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class v4a extends p8e implements t4a {
    public static final /* synthetic */ AtomicReferenceFieldUpdater A = AtomicReferenceFieldUpdater.newUpdater(v4a.class, Object.class, "owner$volatile");
    public static final /* synthetic */ long B = gf0.a.objectFieldOffset(v4a.class.getDeclaredField("owner$volatile"));
    private volatile /* synthetic */ Object owner$volatile;

    public v4a() {
        super(1);
        this.owner$volatile = w4a.a;
    }

    @Override // defpackage.t4a
    public final Object c(ja3 ja3Var) {
        boolean zF = f();
        woi woiVar = woi.a;
        if (!zF) {
            fy1 fy1VarM = qgl.M(ayc.J(ja3Var));
            try {
                u4a u4aVar = new u4a(this, fy1VarM);
                while (true) {
                    int andDecrement = p8e.w.getAndDecrement(this);
                    if (andDecrement <= this.q) {
                        if (andDecrement > 0) {
                            u4aVar.u(woiVar, this.t);
                            break;
                        }
                        if (b(u4aVar)) {
                            break;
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

    public final boolean e() {
        return Math.max(gf0.a.getIntVolatile(this, p8e.x), 0) == 0;
    }

    public final boolean f() {
        v4a v4aVar;
        while (true) {
            Unsafe unsafe = gf0.a;
            long j = p8e.x;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile > this.q) {
                while (true) {
                    Unsafe unsafe2 = gf0.a;
                    long j2 = p8e.x;
                    int intVolatile2 = unsafe2.getIntVolatile(this, j2);
                    int i = this.q;
                    if (intVolatile2 <= i) {
                        v4aVar = this;
                        break;
                    }
                    v4a v4aVar2 = this;
                    v4aVar = v4aVar2;
                    if (unsafe2.compareAndSwapInt(v4aVar2, j2, intVolatile2, i)) {
                        break;
                    }
                    this = v4aVar;
                }
            } else {
                v4aVar = this;
                if (intVolatile <= 0) {
                    return false;
                }
                if (unsafe.compareAndSwapInt(v4aVar, j, intVolatile, intVolatile - 1)) {
                    unsafe.putObjectVolatile(v4aVar, B, (Object) null);
                    return true;
                }
            }
            this = v4aVar;
        }
    }

    @Override // defpackage.t4a
    public final void g(Object obj) {
        while (this.e()) {
            Unsafe unsafe = gf0.a;
            long j = B;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            mu5 mu5Var = w4a.a;
            if (objectVolatile != mu5Var) {
                if (objectVolatile != obj && obj != null) {
                    w46.m("This mutex is locked by ", objectVolatile, ", but ", obj, " is expected");
                    return;
                }
                while (true) {
                    v4a v4aVar = this;
                    if (gf0.a.compareAndSwapObject(v4aVar, B, objectVolatile, mu5Var)) {
                        v4aVar.d();
                        return;
                    } else {
                        if (gf0.a.getObjectVolatile(v4aVar, j) != objectVolatile) {
                            this = v4aVar;
                            break;
                        }
                        this = v4aVar;
                    }
                }
            }
        }
        ds.r("This mutex is not locked");
    }

    public final String toString() {
        return "Mutex@" + bv3.x(this) + "[isLocked=" + e() + ",owner=" + gf0.a.getObjectVolatile(this, B) + ']';
    }
}
