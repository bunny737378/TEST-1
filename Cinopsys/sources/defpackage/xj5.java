package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class xj5 implements vj5 {
    public boolean a = true;
    public ck5 b;
    public ck5 c;
    public final ck5 d;
    public ck5 e;
    public final ck5 f;
    public final ck5 g;
    public final ck5 h;
    public final ck5 i;
    public gt5 j;
    public gt5 k;
    public b1d l;

    public xj5() {
        ck5 ck5Var = ck5.b;
        ck5 ck5Var2 = ck5.b;
        this.b = ck5Var2;
        this.c = ck5Var2;
        this.d = ck5Var2;
        this.e = ck5Var2;
        this.f = ck5Var2;
        this.g = ck5Var2;
        this.h = ck5Var2;
        this.i = ck5Var2;
        this.j = new fw4((byte) 20);
        this.k = new fw4((byte) 21);
        this.l = g.I;
    }

    @Override // defpackage.vj5
    public final void a(ck5 ck5Var) {
        this.c = ck5Var;
    }

    @Override // defpackage.vj5
    public final void b(ck5 ck5Var) {
        this.b = ck5Var;
    }

    @Override // defpackage.vj5
    public final boolean c() {
        return this.a;
    }

    @Override // defpackage.vj5
    public final void d(kj5 kj5Var) {
        this.j = kj5Var;
    }

    @Override // defpackage.vj5
    public final void e(boolean z) {
        this.a = z;
    }

    @Override // defpackage.vj5
    public final void f(b1d b1dVar) {
        this.l = b1dVar;
    }

    @Override // defpackage.vj5
    public final void g(kj5 kj5Var) {
        this.k = kj5Var;
    }

    @Override // defpackage.vj5
    public final void h(ck5 ck5Var) {
        this.e = ck5Var;
    }

    public final b1d i() {
        return this.l;
    }
}
