package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ko7 implements zl7 {
    public final fp7 a;

    public ko7(fp7 fp7Var) {
        this.a = fp7Var;
    }

    @Override // defpackage.zl7
    public final boolean a() {
        return !this.a.h().n.isEmpty();
    }

    @Override // defpackage.zl7
    public final int b() {
        return this.a.h().m;
    }

    @Override // defpackage.zl7
    public final int c() {
        return ((ap7) ql2.S0(this.a.h().n)).a;
    }

    @Override // defpackage.zl7
    public final int d() {
        int i;
        fp7 fp7Var = this.a;
        if (fp7Var.h().n.isEmpty()) {
            return 0;
        }
        yo7 yo7VarH = fp7Var.h();
        yo7 yo7Var = zo7.a;
        dsa dsaVar = yo7VarH.v;
        long j = yo7VarH.o;
        int i2 = (int) (dsaVar == dsa.q ? j & 4294967295L : j >> 32);
        int iA = zo7.a(fp7Var.h());
        if (iA == 0 || (i = i2 / iA) < 1) {
            return 1;
        }
        return i;
    }

    @Override // defpackage.zl7
    public final int e() {
        return ((c4b) this.a.c.d).h();
    }
}
