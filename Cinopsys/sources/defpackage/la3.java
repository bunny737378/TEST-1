package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public abstract class la3 extends bd1 {
    public final yb3 t;
    public transient ja3 u;

    public la3(ja3 ja3Var) {
        this(ja3Var, ja3Var != null ? ja3Var.s() : null);
    }

    @Override // defpackage.ja3
    public yb3 s() {
        yb3 yb3Var = this.t;
        yb3Var.getClass();
        return yb3Var;
    }

    @Override // defpackage.bd1
    public final void y() {
        Unsafe unsafe;
        long j;
        ja3 ja3Var = this.u;
        if (ja3Var != null && ja3Var != this) {
            wb3 wb3VarR = s().R(xe8.L);
            wb3VarR.getClass();
            nc4 nc4Var = (nc4) ja3Var;
            do {
                unsafe = gf0.a;
                j = nc4.z;
            } while (unsafe.getObjectVolatile(nc4Var, j) == oc4.b);
            Object objectVolatile = unsafe.getObjectVolatile(nc4Var, j);
            fy1 fy1Var = objectVolatile instanceof fy1 ? (fy1) objectVolatile : null;
            if (fy1Var != null) {
                fy1Var.p();
            }
        }
        this.u = uv2.t;
    }

    public la3(ja3 ja3Var, yb3 yb3Var) {
        super(ja3Var);
        this.t = yb3Var;
    }
}
