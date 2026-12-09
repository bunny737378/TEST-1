package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class cn7 implements bn7 {
    public final /* synthetic */ u2b a;
    public final /* synthetic */ boolean b;

    public cn7(u2b u2bVar, boolean z) {
        this.a = u2bVar;
        this.b = z;
    }

    @Override // defpackage.bn7
    public final int a() {
        u2b u2bVar = this.a;
        return (int) (u2bVar.l().e == dsa.q ? u2bVar.l().i() & 4294967295L : u2bVar.l().i() >> 32);
    }

    @Override // defpackage.bn7
    public final Object b(int i, fl0 fl0Var) {
        Object objU = u2b.u(this.a, i, fl0Var);
        return objU == jc3.q ? objU : woi.a;
    }

    @Override // defpackage.bn7
    public final float c() {
        return xg7.g0(this.a);
    }

    @Override // defpackage.bn7
    public final int d() {
        u2b u2bVar = this.a;
        return (-u2bVar.l().f) + u2bVar.l().d;
    }

    @Override // defpackage.bn7
    public final float e() {
        u2b u2bVar = this.a;
        return w2b.a(u2bVar.l(), u2bVar.m());
    }

    @Override // defpackage.bn7
    public final zk2 f() {
        boolean z = this.b;
        u2b u2bVar = this.a;
        return z ? new zk2(u2bVar.m(), 1) : new zk2(1, u2bVar.m());
    }
}
