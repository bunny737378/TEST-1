package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class jqe extends rr9 implements qh7, nh4, s13 {
    public eqe G;

    @Override // defpackage.nh4
    public final void M0(ei7 ei7Var) {
        ei7Var.a();
        eqe eqeVar = this.G;
        f56 f56VarQ = rn3.Q(this);
        p3a p3aVar = eqeVar.z;
        int iH = eqeVar.y.h();
        if (eqeVar.B != iH) {
            int i = p3aVar.b;
            for (int i2 = 1; i2 < i; i2++) {
                Object objH = p3aVar.h(i2);
                int i3 = i2 - 1;
                while (i3 >= 0) {
                    rg7 rg7Var = (rg7) objH;
                    moe moeVar = (moe) ((rg7) p3aVar.h(i3));
                    moe moeVar2 = (moe) rg7Var;
                    if (Float.compare((moeVar.m() == 0.0f && moeVar.g() == null) ? -1.0f : moeVar.m(), (moeVar2.m() == 0.0f && moeVar2.g() == null) ? -1.0f : moeVar2.m()) <= 0) {
                        break;
                    }
                    p3aVar.p(i3 + 1, p3aVar.h(i3));
                    i3--;
                }
                p3aVar.p(i3 + 1, objH);
            }
            eqeVar.B = iH;
        }
        Object[] objArr = p3aVar.a;
        int i4 = p3aVar.b;
        for (int i5 = 0; i5 < i4; i5++) {
            ((moe) ((rg7) objArr[i5])).b(ei7Var, f56VarQ);
        }
    }

    @Override // defpackage.qh7
    public final xa9 c(ab9 ab9Var, sa9 sa9Var, long j) {
        lib libVarI = sa9Var.I(j);
        return ab9Var.a0(libVarI.q, libVarI.t, np4.q, new yh1(ab9Var, this, libVarI, (byte) 13));
    }

    @Override // defpackage.rr9
    public final void l1() {
        this.G.getClass();
    }

    @Override // defpackage.rr9
    public final void m1() {
        this.G.getClass();
    }
}
