package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ixi {
    public final jg5 a;
    public j30 b;
    public j30 c;
    public j30 d;
    public final float e;

    public ixi(jg5 jg5Var) {
        this.a = jg5Var;
        this.e = jg5Var.b();
    }

    public final j30 a(j30 j30Var, j30 j30Var2) {
        j30 j30VarC = this.d;
        if (j30VarC == null) {
            j30VarC = j30Var.c();
            this.d = j30VarC;
        }
        int iB = j30VarC.b();
        int i = 0;
        while (true) {
            j30 j30Var3 = this.d;
            if (i >= iB) {
                if (j30Var3 != null) {
                    return j30Var3;
                }
                e77.X("targetVector");
                throw null;
            }
            if (j30Var3 == null) {
                e77.X("targetVector");
                throw null;
            }
            j30Var3.e(i, this.a.o(j30Var.a(i), j30Var2.a(i)));
            i++;
        }
    }

    public final j30 b(long j, j30 j30Var, j30 j30Var2) {
        j30 j30VarC = this.c;
        if (j30VarC == null) {
            j30VarC = j30Var.c();
            this.c = j30VarC;
        }
        int iB = j30VarC.b();
        int i = 0;
        while (true) {
            j30 j30Var3 = this.c;
            if (i >= iB) {
                if (j30Var3 != null) {
                    return j30Var3;
                }
                e77.X("velocityVector");
                throw null;
            }
            if (j30Var3 == null) {
                e77.X("velocityVector");
                throw null;
            }
            j30Var.getClass();
            j30Var3.e(i, this.a.f(j30Var2.a(i), j));
            i++;
        }
    }
}
