package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class p1 extends bki {
    public static final Unsafe h;
    public static final long i;
    public static final long j;
    public static final long k;
    public static final long l;
    public static final long m;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new n1());
            }
            try {
                j = unsafe.objectFieldOffset(t1.class.getDeclaredField("u"));
                i = unsafe.objectFieldOffset(t1.class.getDeclaredField("t"));
                k = unsafe.objectFieldOffset(t1.class.getDeclaredField("q"));
                l = unsafe.objectFieldOffset(r1.class.getDeclaredField("a"));
                m = unsafe.objectFieldOffset(r1.class.getDeclaredField("b"));
                h = unsafe;
            } catch (NoSuchFieldException e) {
                w46.n(e);
            }
        } catch (PrivilegedActionException e2) {
            fn2.h("Could not initialize intrinsics", e2.getCause());
        }
    }

    @Override // defpackage.bki
    public final r1 A(i1 i1Var) {
        r1 r1Var;
        r1 r1Var2 = r1.c;
        do {
            r1Var = i1Var.u;
            if (r1Var2 == r1Var) {
                break;
            }
        } while (!k(i1Var, r1Var, r1Var2));
        return r1Var;
    }

    @Override // defpackage.bki
    public final void S(r1 r1Var, r1 r1Var2) {
        h.putObject(r1Var, m, r1Var2);
    }

    @Override // defpackage.bki
    public final void T(r1 r1Var, Thread thread) {
        h.putObject(r1Var, l, thread);
    }

    @Override // defpackage.bki
    public final boolean i(i1 i1Var, d1 d1Var, d1 d1Var2) {
        while (true) {
            Unsafe unsafe = h;
            long j2 = i;
            i1 i1Var2 = i1Var;
            d1 d1Var3 = d1Var;
            d1 d1Var4 = d1Var2;
            if (unsafe.compareAndSwapObject(i1Var2, j2, d1Var3, d1Var4)) {
                return true;
            }
            if (unsafe.getObject(i1Var2, j2) != d1Var3) {
                return false;
            }
            i1Var = i1Var2;
            d1Var = d1Var3;
            d1Var2 = d1Var4;
        }
    }

    @Override // defpackage.bki
    public final boolean j(t1 t1Var, Object obj, Object obj2) {
        while (true) {
            Unsafe unsafe = h;
            long j2 = k;
            t1 t1Var2 = t1Var;
            Object obj3 = obj;
            Object obj4 = obj2;
            if (unsafe.compareAndSwapObject(t1Var2, j2, obj3, obj4)) {
                return true;
            }
            if (unsafe.getObject(t1Var2, j2) != obj3) {
                return false;
            }
            t1Var = t1Var2;
            obj = obj3;
            obj2 = obj4;
        }
    }

    @Override // defpackage.bki
    public final boolean k(t1 t1Var, r1 r1Var, r1 r1Var2) {
        while (true) {
            Unsafe unsafe = h;
            long j2 = j;
            t1 t1Var2 = t1Var;
            r1 r1Var3 = r1Var;
            r1 r1Var4 = r1Var2;
            if (unsafe.compareAndSwapObject(t1Var2, j2, r1Var3, r1Var4)) {
                return true;
            }
            if (unsafe.getObject(t1Var2, j2) != r1Var3) {
                return false;
            }
            t1Var = t1Var2;
            r1Var = r1Var3;
            r1Var2 = r1Var4;
        }
    }

    @Override // defpackage.bki
    public final d1 z(i1 i1Var) {
        d1 d1Var;
        d1 d1Var2 = d1.d;
        do {
            d1Var = i1Var.t;
            if (d1Var2 == d1Var) {
                break;
            }
        } while (!i(i1Var, d1Var, d1Var2));
        return d1Var;
    }
}
