package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dv3 implements w20 {
    public final ixi a;
    public final zji b;
    public final Object c;
    public final j30 d;
    public final j30 e;
    public final j30 f;
    public final Object g;
    public final long h;

    public dv3(ev3 ev3Var, zji zjiVar, Object obj, j30 j30Var) {
        ixi ixiVar = new ixi(ev3Var.a);
        this.a = ixiVar;
        this.b = zjiVar;
        this.c = obj;
        j30 j30Var2 = (j30) zjiVar.a.j(obj);
        this.d = j30Var2;
        this.e = v7h.P(j30Var);
        this.g = zjiVar.b.j(ixiVar.a(j30Var2, j30Var));
        j30 j30VarC = ixiVar.c;
        if (j30VarC == null) {
            j30VarC = j30Var2.c();
            ixiVar.c = j30VarC;
        }
        int iB = j30VarC.b();
        long jMax = 0;
        for (int i = 0; i < iB; i++) {
            j30Var2.getClass();
            jMax = Math.max(jMax, ixiVar.a.m(j30Var.a(i)));
        }
        this.h = jMax;
        j30 j30VarP = v7h.P(this.a.b(jMax, this.d, j30Var));
        this.f = j30VarP;
        int iB2 = j30VarP.b();
        for (int i2 = 0; i2 < iB2; i2++) {
            j30 j30Var3 = this.f;
            float fA = j30Var3.a(i2);
            float f = this.a.e;
            j30Var3.e(i2, zsk.t(fA, -f, f));
        }
    }

    @Override // defpackage.w20
    public final boolean b() {
        return false;
    }

    @Override // defpackage.w20
    public final long c() {
        return this.h;
    }

    @Override // defpackage.w20
    public final zji d() {
        return this.b;
    }

    @Override // defpackage.w20
    public final j30 e(long j) {
        if (f(j)) {
            return this.f;
        }
        return this.a.b(j, this.d, this.e);
    }

    @Override // defpackage.w20
    public final Object g(long j) {
        if (f(j)) {
            return this.g;
        }
        gt5 gt5Var = this.b.b;
        ixi ixiVar = this.a;
        j30 j30VarC = ixiVar.b;
        j30 j30Var = this.d;
        if (j30VarC == null) {
            j30VarC = j30Var.c();
            ixiVar.b = j30VarC;
        }
        int iB = j30VarC.b();
        int i = 0;
        while (true) {
            j30 j30Var2 = ixiVar.b;
            if (i >= iB) {
                if (j30Var2 != null) {
                    return gt5Var.j(j30Var2);
                }
                e77.X("valueVector");
                throw null;
            }
            if (j30Var2 == null) {
                e77.X("valueVector");
                throw null;
            }
            j30Var2.e(i, ixiVar.a.h(j30Var.a(i), this.e.a(i), j));
            i++;
        }
    }

    @Override // defpackage.w20
    public final Object h() {
        return this.g;
    }
}
