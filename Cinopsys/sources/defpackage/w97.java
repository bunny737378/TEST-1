package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public class w97 extends da7 implements u97 {
    public final boolean v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w97(u97 u97Var) {
        super(true);
        boolean z = true;
        d0(u97Var);
        Unsafe unsafe = gf0.a;
        long j = da7.t;
        z92 z92Var = (z92) unsafe.getObjectVolatile(this, j);
        aa2 aa2Var = z92Var instanceof aa2 ? (aa2) z92Var : null;
        if (aa2Var == null) {
            z = false;
            break;
        }
        da7 da7VarL = aa2Var.l();
        while (!da7VarL.X()) {
            z92 z92Var2 = (z92) gf0.a.getObjectVolatile(da7VarL, j);
            aa2 aa2Var2 = z92Var2 instanceof aa2 ? (aa2) z92Var2 : null;
            if (aa2Var2 == null) {
                z = false;
                break;
            }
            da7VarL = aa2Var2.l();
        }
        this.v = z;
    }

    @Override // defpackage.da7
    public final boolean X() {
        return this.v;
    }

    @Override // defpackage.da7
    public final boolean Y() {
        return true;
    }

    public final boolean s0() {
        return g0(woi.a);
    }
}
