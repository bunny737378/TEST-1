package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public abstract class h23 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater q;
    public static final /* synthetic */ long t;
    public static final /* synthetic */ long u;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        Unsafe unsafe = gf0.a;
        t = unsafe.objectFieldOffset(h23.class.getDeclaredField("_next$volatile"));
        q = AtomicReferenceFieldUpdater.newUpdater(h23.class, Object.class, "_prev$volatile");
        u = unsafe.objectFieldOffset(h23.class.getDeclaredField("_prev$volatile"));
    }

    public h23(r5e r5eVar) {
        this._prev$volatile = r5eVar;
    }

    public final void b() {
        gf0.a.putObjectVolatile(this, u, (Object) null);
    }

    public final h23 c() {
        Object objectVolatile = gf0.a.getObjectVolatile(this, t);
        if (objectVolatile == g23.a) {
            return null;
        }
        return (h23) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        Unsafe unsafe;
        Object objectVolatile;
        h23 h23VarC;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = gf0.a;
            long j = u;
            h23 h23Var = (h23) unsafe2.getObjectVolatile(this, j);
            while (h23Var != null && h23Var.d()) {
                h23Var = (h23) gf0.a.getObjectVolatile(h23Var, j);
            }
            h23 h23VarC2 = c();
            h23VarC2.getClass();
            while (h23VarC2.d() && (h23VarC = h23VarC2.c()) != null) {
                h23VarC2 = h23VarC;
            }
            do {
                unsafe = gf0.a;
                objectVolatile = unsafe.getObjectVolatile(h23VarC2, j);
            } while (!fk2.A(h23VarC2, objectVolatile, ((h23) objectVolatile) == null ? null : h23Var));
            if (h23Var != null) {
                unsafe.putObjectVolatile(h23Var, t, h23VarC2);
            }
            if (!h23VarC2.d() || h23VarC2.c() == null) {
                if (h23Var == null || !h23Var.d()) {
                    return;
                }
            }
        }
    }
}
