package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class f8h extends x97 {
    public static final /* synthetic */ long A = gf0.a.objectFieldOffset(f8h.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ int _state$volatile;
    public final Thread y = Thread.currentThread();
    public md4 z;

    public static void p(int i) {
        throw new IllegalStateException(bjb.n("Illegal state ", i));
    }

    @Override // defpackage.x97
    public final boolean m() {
        return true;
    }

    @Override // defpackage.x97
    public final void n(Throwable th) {
        while (true) {
            Unsafe unsafe = gf0.a;
            long j = A;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1 || intVolatile == 2 || intVolatile == 3) {
                    return;
                }
                p(intVolatile);
                throw null;
            }
            f8h f8hVar = this;
            if (unsafe.compareAndSwapInt(f8hVar, A, intVolatile, 2)) {
                f8hVar.y.interrupt();
                unsafe.putIntVolatile(f8hVar, j, 3);
                return;
            }
            this = f8hVar;
        }
    }

    public final void o() {
        f8h f8hVar;
        while (true) {
            Unsafe unsafe = gf0.a;
            long j = A;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == 0) {
                f8hVar = this;
                if (unsafe.compareAndSwapInt(f8hVar, j, intVolatile, 1)) {
                    md4 md4Var = f8hVar.z;
                    if (md4Var != null) {
                        md4Var.a();
                        return;
                    }
                    return;
                }
            } else {
                if (intVolatile != 2) {
                    if (intVolatile == 3) {
                        Thread.interrupted();
                        return;
                    } else {
                        p(intVolatile);
                        throw null;
                    }
                }
                f8hVar = this;
            }
            this = f8hVar;
        }
    }
}
