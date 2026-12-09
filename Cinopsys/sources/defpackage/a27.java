package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class a27 extends qg8 {
    @Override // defpackage.og8
    public final int B0(vm vmVar) {
        ug8 ug8Var = this.M.M.Z.q;
        ug8Var.getClass();
        di7 di7Var = ug8Var.K;
        if (!ug8Var.C) {
            gi7 gi7Var = ug8Var.x;
            if (gi7Var.d == yh7.t) {
                di7Var.f = true;
                if (di7Var.b) {
                    gi7Var.f = true;
                    gi7Var.g = true;
                }
            } else {
                di7Var.g = true;
            }
        }
        a27 a27Var = ug8Var.k().x0;
        Boolean boolValueOf = a27Var != null ? Boolean.valueOf(a27Var.G) : null;
        a27 a27Var2 = ug8Var.k().x0;
        if (a27Var2 != null) {
            a27Var2.G = true;
        }
        ug8Var.R();
        a27 a27Var3 = ug8Var.k().x0;
        if (a27Var3 != null) {
            a27Var3.G = boolValueOf != null ? boolValueOf.booleanValue() : false;
        }
        Integer num = (Integer) di7Var.i.get(vmVar);
        int iIntValue = num != null ? num.intValue() : Integer.MIN_VALUE;
        this.R.g(iIntValue, vmVar);
        return iIntValue;
    }

    @Override // defpackage.sa9
    public final int D(int i) {
        return this.M.M.u().w0(i);
    }

    @Override // defpackage.sa9
    public final lib I(long j) {
        w0(j);
        gca gcaVar = this.M;
        h4a h4aVarA = gcaVar.M.A();
        Object[] objArr = h4aVarA.q;
        int i = h4aVarA.u;
        for (int i2 = 0; i2 < i; i2++) {
            ug8 ug8Var = ((ci7) objArr[i2]).Z.q;
            ug8Var.getClass();
            ug8Var.B = ai7.u;
        }
        ci7 ci7Var = gcaVar.M;
        j1(ci7Var.P.b(this, ci7Var.m(), j));
        return this;
    }

    @Override // defpackage.sa9
    public final int d(int i) {
        return this.M.M.u().v0(i);
    }

    @Override // defpackage.sa9
    public final int e0(int i) {
        return this.M.M.u().A0(i);
    }

    @Override // defpackage.qg8
    public final void e1() {
        ug8 ug8Var = this.M.M.Z.q;
        ug8Var.getClass();
        ug8Var.I0();
    }

    @Override // defpackage.sa9
    public final int u(int i) {
        return this.M.M.u().B0(i);
    }
}
