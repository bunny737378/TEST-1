package defpackage;

import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
public final class o1 extends h8e {
    public static final Unsafe k;
    public static final long l;
    public static final long m;
    public static final long n;
    public static final long o;
    public static final long p;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (SecurityException unused) {
                m1 m1Var = new m1();
                try {
                    unsafe = (Unsafe) Class.forName("java.security.AccessController").getMethod("doPrivileged", PrivilegedExceptionAction.class).invoke(null, m1Var);
                } catch (Exception unused2) {
                    unsafe = (Unsafe) m1Var.run();
                }
            }
            try {
                m = unsafe.objectFieldOffset(s1.class.getDeclaredField("u"));
                l = unsafe.objectFieldOffset(s1.class.getDeclaredField("t"));
                n = unsafe.objectFieldOffset(s1.class.getDeclaredField("q"));
                o = unsafe.objectFieldOffset(q1.class.getDeclaredField("a"));
                p = unsafe.objectFieldOffset(q1.class.getDeclaredField("b"));
                k = unsafe;
            } catch (NoSuchFieldException e) {
                w46.n(e);
            }
        } catch (Exception e2) {
            fn2.h("Could not initialize intrinsics", e2);
        }
    }

    @Override // defpackage.h8e
    public final c1 A(s1 s1Var) {
        c1 c1Var;
        c1 c1Var2 = c1.b;
        loop0: while (true) {
            c1Var = s1Var.t;
            if (c1Var2 == c1Var) {
                break;
            }
            Unsafe unsafe = k;
            long j = l;
            s1 s1Var2 = s1Var;
            while (!unsafe.compareAndSwapObject(s1Var2, j, c1Var, c1Var2)) {
                if (unsafe.getObject(s1Var2, j) != c1Var) {
                    s1Var = s1Var2;
                }
            }
            break loop0;
        }
        return c1Var;
    }

    @Override // defpackage.h8e
    public final q1 B(s1 s1Var) {
        q1 q1Var;
        q1 q1Var2 = q1.c;
        do {
            q1Var = s1Var.u;
            if (q1Var2 == q1Var) {
                break;
            }
        } while (!s(s1Var, q1Var, q1Var2));
        return q1Var;
    }

    @Override // defpackage.h8e
    public final void S(q1 q1Var, q1 q1Var2) {
        k.putObject(q1Var, p, q1Var2);
    }

    @Override // defpackage.h8e
    public final void T(q1 q1Var, Thread thread) {
        k.putObject(q1Var, o, thread);
    }

    @Override // defpackage.h8e
    public final boolean r(s1 s1Var, Object obj, Object obj2) {
        while (true) {
            Unsafe unsafe = k;
            long j = n;
            s1 s1Var2 = s1Var;
            Object obj3 = obj;
            Object obj4 = obj2;
            if (unsafe.compareAndSwapObject(s1Var2, j, obj3, obj4)) {
                return true;
            }
            if (unsafe.getObject(s1Var2, j) != obj3) {
                return false;
            }
            s1Var = s1Var2;
            obj = obj3;
            obj2 = obj4;
        }
    }

    @Override // defpackage.h8e
    public final boolean s(s1 s1Var, q1 q1Var, q1 q1Var2) {
        while (true) {
            Unsafe unsafe = k;
            long j = m;
            s1 s1Var2 = s1Var;
            q1 q1Var3 = q1Var;
            q1 q1Var4 = q1Var2;
            if (unsafe.compareAndSwapObject(s1Var2, j, q1Var3, q1Var4)) {
                return true;
            }
            if (unsafe.getObject(s1Var2, j) != q1Var3) {
                return false;
            }
            s1Var = s1Var2;
            q1Var = q1Var3;
            q1Var2 = q1Var4;
        }
    }
}
