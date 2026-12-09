package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class o13 implements kra, wb3 {
    public static final bg2 t = new bg2(1);
    public final uu5 q;

    public o13(uu5 uu5Var) {
        this.q = uu5Var;
    }

    @Override // defpackage.yb3
    public final Object B(ut5 ut5Var, Object obj) {
        return ut5Var.p(obj, this);
    }

    @Override // defpackage.kra
    public final List D(Integer num) {
        return this.q.M();
    }

    @Override // defpackage.yb3
    public final /* bridge */ yb3 E(xb3 xb3Var) {
        return i53.D(this, xb3Var);
    }

    @Override // defpackage.yb3
    public final /* bridge */ yb3 O(yb3 yb3Var) {
        return i53.G(this, yb3Var);
    }

    @Override // defpackage.yb3
    public final /* bridge */ wb3 R(xb3 xb3Var) {
        return i53.u(this, xb3Var);
    }

    @Override // defpackage.kra
    public final boolean S() {
        return this.q.D;
    }

    @Override // defpackage.wb3
    public final xb3 getKey() {
        return t;
    }
}
