package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public class he8 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater q = AtomicReferenceFieldUpdater.newUpdater(he8.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater t;
    public static final /* synthetic */ long u;
    public static final /* synthetic */ long v;
    public static final /* synthetic */ long w;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = gf0.a;
        u = unsafe.objectFieldOffset(he8.class.getDeclaredField("_next$volatile"));
        t = AtomicReferenceFieldUpdater.newUpdater(he8.class, Object.class, "_prev$volatile");
        v = unsafe.objectFieldOffset(he8.class.getDeclaredField("_prev$volatile"));
        w = unsafe.objectFieldOffset(he8.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean e(he8 he8Var, int i) {
        he8 he8Var2;
        he8 he8Var3;
        while (true) {
            he8 he8VarJ = this.j();
            if (he8VarJ instanceof sw7) {
                return (((sw7) he8VarJ).x & i) == 0 && he8VarJ.e(he8Var, i);
            }
            Unsafe unsafe = gf0.a;
            unsafe.putObjectVolatile(he8Var, v, he8VarJ);
            long j = u;
            unsafe.putObjectVolatile(he8Var, j, this);
            while (true) {
                Unsafe unsafe2 = gf0.a;
                he8Var2 = this;
                he8Var3 = he8Var;
                if (unsafe2.compareAndSwapObject(he8VarJ, u, he8Var2, he8Var3)) {
                    he8Var3.g(he8Var2);
                    return true;
                }
                if (unsafe2.getObjectVolatile(he8VarJ, j) != he8Var2) {
                    break;
                }
                this = he8Var2;
                he8Var = he8Var3;
            }
            this = he8Var2;
            he8Var = he8Var3;
        }
    }

    public final he8 f() {
        he8 he8Var;
        Object objectVolatile;
        while (true) {
            Unsafe unsafe = gf0.a;
            long j = v;
            he8 he8Var2 = (he8) unsafe.getObjectVolatile(this, j);
            he8Var = he8Var2;
            while (true) {
                he8 he8Var3 = null;
                while (true) {
                    ee6.m(he8Var);
                    Unsafe unsafe2 = gf0.a;
                    objectVolatile = unsafe2.getObjectVolatile(he8Var, u);
                    if (objectVolatile == this) {
                        if (he8Var2 != he8Var && !ee6.v(this, he8Var2, he8Var)) {
                            break;
                        }
                        break;
                    }
                    if (k()) {
                        return null;
                    }
                    if (!(objectVolatile instanceof i5d)) {
                        objectVolatile.getClass();
                        he8Var3 = he8Var;
                        he8Var = (he8) objectVolatile;
                    } else {
                        if (he8Var3 != null) {
                            break;
                        }
                        ee6.m(he8Var);
                        he8Var = (he8) unsafe2.getObjectVolatile(he8Var, j);
                    }
                }
                if (!ee6.x(he8Var3, he8Var, ((i5d) objectVolatile).a)) {
                    break;
                }
                he8Var = he8Var3;
            }
        }
        return he8Var;
    }

    public final void g(he8 he8Var) {
        he8 he8Var2;
        while (true) {
            Unsafe unsafe = gf0.a;
            long j = v;
            he8 he8Var3 = (he8) unsafe.getObjectVolatile(he8Var, j);
            if (this.h() != he8Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = gf0.a;
                he8Var2 = this;
                he8 he8Var4 = he8Var;
                if (unsafe2.compareAndSwapObject(he8Var4, v, he8Var3, he8Var2)) {
                    if (he8Var2.k()) {
                        he8Var4.f();
                        return;
                    }
                    return;
                } else {
                    he8Var = he8Var4;
                    if (unsafe2.getObjectVolatile(he8Var4, j) != he8Var3) {
                        break;
                    } else {
                        this = he8Var2;
                    }
                }
            }
            this = he8Var2;
        }
    }

    public final Object h() {
        return gf0.a.getObjectVolatile(this, u);
    }

    public final he8 i() {
        Object objH = h();
        i5d i5dVar = objH instanceof i5d ? (i5d) objH : null;
        if (i5dVar != null) {
            return i5dVar.a;
        }
        objH.getClass();
        return (he8) objH;
    }

    public final he8 j() {
        he8 he8VarF = f();
        if (he8VarF != null) {
            return he8VarF;
        }
        Unsafe unsafe = gf0.a;
        long j = v;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        while (true) {
            he8 he8Var = (he8) objectVolatile;
            if (!he8Var.k()) {
                return he8Var;
            }
            objectVolatile = gf0.a.getObjectVolatile(he8Var, j);
        }
    }

    public boolean k() {
        return h() instanceof i5d;
    }

    public String toString() {
        return new on7(this) + '@' + bv3.x(this);
    }
}
