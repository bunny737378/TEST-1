package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class io7 implements bn7 {
    public final /* synthetic */ ml7 a;

    public io7(ml7 ml7Var) {
        this.a = ml7Var;
    }

    @Override // defpackage.bn7
    public final int a() {
        ml7 ml7Var = this.a;
        return (int) (ml7Var.h().t == dsa.q ? ml7Var.h().i() & 4294967295L : ml7Var.h().i() >> 32);
    }

    @Override // defpackage.bn7
    public final Object b(int i, fl0 fl0Var) {
        Object objK = ml7.k(this.a, i, fl0Var);
        return objK == jc3.q ? objK : woi.a;
    }

    @Override // defpackage.bn7
    public final float c() {
        ml7 ml7Var = this.a;
        return (((c4b) ml7Var.c.b).h() * 500) + ((c4b) ml7Var.c.c).h();
    }

    @Override // defpackage.bn7
    public final int d() {
        ml7 ml7Var = this.a;
        return (-ml7Var.h().q) + ml7Var.h().u;
    }

    @Override // defpackage.bn7
    public final float e() {
        ml7 ml7Var = this.a;
        int iH = (((c4b) ml7Var.c.b).h() * 500) + ((c4b) ml7Var.c.c).h();
        return ml7Var.d() ? iH + 100.0f : iH;
    }

    @Override // defpackage.bn7
    public final zk2 f() {
        return new zk2(-1, -1);
    }
}
