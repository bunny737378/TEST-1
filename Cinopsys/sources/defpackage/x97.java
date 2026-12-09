package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public abstract class x97 extends he8 implements md4, qy6 {
    public da7 x;

    @Override // defpackage.md4
    public final void a() {
        x97 x97Var;
        Unsafe unsafe;
        long j;
        da7 da7VarL = l();
        while (true) {
            Object objA0 = da7VarL.a0();
            if (objA0 instanceof x97) {
                if (objA0 != this) {
                    return;
                }
                do {
                    unsafe = gf0.a;
                    j = da7.u;
                    if (unsafe.compareAndSwapObject(da7VarL, j, objA0, ea7.g)) {
                        return;
                    }
                } while (unsafe.getObjectVolatile(da7VarL, j) == objA0);
            } else {
                if (!(objA0 instanceof qy6) || ((qy6) objA0).d() == null) {
                    return;
                }
                while (true) {
                    Object objH = this.h();
                    if (objH instanceof i5d) {
                        return;
                    }
                    if (objH == this) {
                        return;
                    }
                    objH.getClass();
                    he8 he8Var = (he8) objH;
                    Unsafe unsafe2 = gf0.a;
                    long j2 = he8.w;
                    i5d i5dVar = (i5d) unsafe2.getObjectVolatile(he8Var, j2);
                    if (i5dVar == null) {
                        i5dVar = new i5d(he8Var);
                        unsafe2.putObjectVolatile(he8Var, j2, i5dVar);
                    }
                    i5d i5dVar2 = i5dVar;
                    while (true) {
                        Unsafe unsafe3 = gf0.a;
                        long j3 = he8.u;
                        x97Var = this;
                        if (unsafe3.compareAndSwapObject(x97Var, j3, objH, i5dVar2)) {
                            he8Var.f();
                            return;
                        } else if (unsafe3.getObjectVolatile(x97Var, j3) != objH) {
                            break;
                        } else {
                            this = x97Var;
                        }
                    }
                    this = x97Var;
                }
            }
        }
    }

    @Override // defpackage.qy6
    public final boolean c() {
        return true;
    }

    @Override // defpackage.qy6
    public final ica d() {
        return null;
    }

    public final da7 l() {
        da7 da7Var = this.x;
        if (da7Var != null) {
            return da7Var;
        }
        e77.X("job");
        throw null;
    }

    public boolean m() {
        return false;
    }

    public abstract void n(Throwable th);

    @Override // defpackage.he8
    public final String toString() {
        return getClass().getSimpleName() + '@' + bv3.x(this) + "[job@" + bv3.x(l()) + ']';
    }
}
