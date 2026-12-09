package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fx3 implements sa9 {
    public final /* synthetic */ byte q;
    public final sa9 t;
    public final Enum u;
    public final Enum v;

    public /* synthetic */ fx3(sa9 sa9Var, Enum r2, Enum r3, byte b) {
        this.q = b;
        this.t = sa9Var;
        this.u = r2;
        this.v = r3;
    }

    @Override // defpackage.sa9
    public final int D(int i) {
        switch (this.q) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.t.D(i);
    }

    @Override // defpackage.sa9
    public final lib I(long j) {
        byte b = this.q;
        Enum r1 = this.u;
        Enum r2 = this.v;
        sa9 sa9Var = this.t;
        switch (b) {
            case 0:
                b77 b77Var = (b77) r2;
                x67 x67Var = (x67) r1;
                b77 b77Var2 = b77.q;
                x67 x67Var2 = x67.t;
                if (b77Var == b77Var2) {
                    return new qf5(x67Var == x67Var2 ? sa9Var.D(g63.g(j)) : sa9Var.u(g63.g(j)), g63.c(j) ? g63.g(j) : 32767, (byte) 0);
                }
                return new qf5(g63.d(j) ? g63.h(j) : 32767, x67Var == x67Var2 ? sa9Var.d(g63.h(j)) : sa9Var.e0(g63.h(j)), (byte) 0);
            case 1:
                eb9 eb9Var = (eb9) r2;
                db9 db9Var = (db9) r1;
                eb9 eb9Var2 = eb9.q;
                db9 db9Var2 = db9.t;
                if (eb9Var == eb9Var2) {
                    return new qf5(db9Var == db9Var2 ? sa9Var.D(g63.g(j)) : sa9Var.u(g63.g(j)), g63.c(j) ? g63.g(j) : 32767, (byte) 1);
                }
                return new qf5(g63.d(j) ? g63.h(j) : 32767, db9Var == db9Var2 ? sa9Var.d(g63.h(j)) : sa9Var.e0(g63.h(j)), (byte) 1);
            default:
                kca kcaVar = (kca) r2;
                jca jcaVar = (jca) r1;
                kca kcaVar2 = kca.q;
                jca jcaVar2 = jca.t;
                if (kcaVar == kcaVar2) {
                    return new qf5(jcaVar == jcaVar2 ? sa9Var.D(g63.g(j)) : sa9Var.u(g63.g(j)), g63.c(j) ? g63.g(j) : 32767, (byte) 2);
                }
                return new qf5(g63.d(j) ? g63.h(j) : 32767, jcaVar == jcaVar2 ? sa9Var.d(g63.h(j)) : sa9Var.e0(g63.h(j)), (byte) 2);
        }
    }

    @Override // defpackage.sa9
    public final Object O() {
        switch (this.q) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.t.O();
    }

    @Override // defpackage.sa9
    public final int d(int i) {
        switch (this.q) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.t.d(i);
    }

    @Override // defpackage.sa9
    public final int e0(int i) {
        switch (this.q) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.t.e0(i);
    }

    @Override // defpackage.sa9
    public final int u(int i) {
        switch (this.q) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.t.u(i);
    }
}
