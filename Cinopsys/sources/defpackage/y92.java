package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class y92 extends x97 {
    public final fy1 y;

    public y92(fy1 fy1Var) {
        this.y = fy1Var;
    }

    @Override // defpackage.x97
    public final boolean m() {
        return true;
    }

    @Override // defpackage.x97
    public final void n(Throwable th) {
        Unsafe unsafe;
        Unsafe unsafe2;
        da7 da7VarL = l();
        fy1 fy1Var = this.y;
        Throwable thR = fy1Var.r(da7VarL);
        if (fy1Var.A()) {
            nc4 nc4Var = (nc4) fy1Var.v;
            long j = nc4.z;
            loop0: while (true) {
                Object objectVolatile = gf0.a.getObjectVolatile(nc4Var, j);
                mu5 mu5Var = oc4.b;
                if (e77.i(objectVolatile, mu5Var)) {
                    do {
                        unsafe = gf0.a;
                        if (unsafe.compareAndSwapObject(nc4Var, nc4.z, mu5Var, thR)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(nc4Var, j) == mu5Var);
                } else {
                    if (objectVolatile instanceof Throwable) {
                        return;
                    }
                    do {
                        unsafe2 = gf0.a;
                        if (unsafe2.compareAndSwapObject(nc4Var, nc4.z, objectVolatile, (Object) null)) {
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(nc4Var, j) == objectVolatile);
                }
            }
        }
        fy1Var.a(thR);
        if (fy1Var.A()) {
            return;
        }
        fy1Var.p();
    }
}
