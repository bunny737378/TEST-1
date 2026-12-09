package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class sy6 implements jq3, m9h, sa3 {
    public final ry6 a;
    public final ty6 b;

    public sy6(ry6 ry6Var, ty6 ty6Var) {
        this.a = ry6Var;
        this.b = ty6Var;
    }

    @Override // defpackage.fgk
    public final Integer A() {
        return this.a.a.b;
    }

    @Override // defpackage.jq3
    public final void B(Integer num) {
        this.a.c = num;
    }

    @Override // defpackage.m9h
    public final void C(Integer num) {
        this.b.a = num;
    }

    @Override // defpackage.m9h
    public final Integer D() {
        return this.b.e;
    }

    @Override // defpackage.m9h
    public final void F(Integer num) {
        this.b.e = num;
    }

    @Override // defpackage.jq3
    public final void G(Integer num) {
        this.a.d = num;
    }

    @Override // defpackage.sa3
    public final Object a() {
        return new sy6(this.a.a(), this.b.a());
    }

    @Override // defpackage.m9h
    public final Integer b() {
        return this.b.a;
    }

    @Override // defpackage.m9h
    public final void c(fv3 fv3Var) {
        this.b.c(fv3Var);
    }

    @Override // defpackage.m9h
    public final en d() {
        return this.b.c;
    }

    @Override // defpackage.m9h
    public final void g(Integer num) {
        this.b.b = num;
    }

    @Override // defpackage.m9h
    public final void h(Integer num) {
        this.b.f = num;
    }

    @Override // defpackage.fgk
    public final void i(Integer num) {
        this.a.a.b = num;
    }

    @Override // defpackage.m9h
    public final Integer j() {
        return this.b.d;
    }

    @Override // defpackage.m9h
    public final void m(Integer num) {
        this.b.d = num;
    }

    @Override // defpackage.fgk
    public final Integer n() {
        return this.a.a.a;
    }

    @Override // defpackage.jq3
    public final Integer o() {
        return this.a.c;
    }

    @Override // defpackage.m9h
    public final fv3 p() {
        return this.b.p();
    }

    @Override // defpackage.m9h
    public final Integer q() {
        return this.b.f;
    }

    @Override // defpackage.m9h
    public final Integer s() {
        return this.b.b;
    }

    @Override // defpackage.jq3
    public final Integer t() {
        return this.a.b;
    }

    @Override // defpackage.jq3
    public final void u(Integer num) {
        this.a.b = num;
    }

    @Override // defpackage.m9h
    public final void v(en enVar) {
        this.b.c = enVar;
    }

    @Override // defpackage.jq3
    public final Integer w() {
        return this.a.d;
    }

    @Override // defpackage.fgk
    public final void x(Integer num) {
        this.a.a.a = num;
    }
}
