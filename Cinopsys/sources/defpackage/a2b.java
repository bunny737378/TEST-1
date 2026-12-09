package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class a2b implements zl7 {
    public final u2b a;
    public final int b;

    public a2b(u2b u2bVar, int i) {
        this.a = u2bVar;
        this.b = i;
    }

    @Override // defpackage.zl7
    public final boolean a() {
        return !this.a.l().a.isEmpty();
    }

    @Override // defpackage.zl7
    public final int b() {
        return this.a.m();
    }

    @Override // defpackage.zl7
    public final int c() {
        u2b u2bVar = this.a;
        return Math.min(u2bVar.m() - 1, ((bb9) ql2.S0(u2bVar.l().a)).a + this.b);
    }

    @Override // defpackage.zl7
    public final int d() {
        int i;
        u2b u2bVar = this.a;
        if (u2bVar.l().a.size() == 0) {
            return 0;
        }
        int iU = gk7.u(u2bVar.l());
        int i2 = u2bVar.l().b + u2bVar.l().c;
        if (i2 != 0 && (i = iU / i2) >= 1) {
            return i;
        }
        return 1;
    }

    @Override // defpackage.zl7
    public final int e() {
        return Math.max(0, this.a.f - this.b);
    }
}
