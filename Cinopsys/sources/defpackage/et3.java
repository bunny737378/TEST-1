package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class et3 implements jq3, m9h, xui, sa3 {
    public final ry6 a;
    public final ty6 b;
    public final vy6 c;
    public String d;

    public et3(ry6 ry6Var, ty6 ty6Var, vy6 vy6Var, String str) {
        this.a = ry6Var;
        this.b = ty6Var;
        this.c = vy6Var;
        this.d = str;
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

    @Override // defpackage.xui
    public final Boolean E() {
        return this.c.a;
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
        ry6 ry6VarA = this.a.a();
        ty6 ty6VarA = this.b.a();
        vy6 vy6Var = this.c;
        return new et3(ry6VarA, ty6VarA, new vy6(vy6Var.a, vy6Var.b, vy6Var.c, vy6Var.d), this.d);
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

    @Override // defpackage.xui
    public final Integer e() {
        return this.c.d;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof et3)) {
            return false;
        }
        et3 et3Var = (et3) obj;
        return et3Var.a.equals(this.a) && et3Var.b.equals(this.b) && et3Var.c.equals(this.c) && e77.i(et3Var.d, this.d);
    }

    @Override // defpackage.xui
    public final void f(Integer num) {
        this.c.d = num;
    }

    @Override // defpackage.m9h
    public final void g(Integer num) {
        this.b.b = num;
    }

    @Override // defpackage.m9h
    public final void h(Integer num) {
        this.b.f = num;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ this.b.hashCode()) ^ this.c.hashCode();
        String str = this.d;
        return iHashCode ^ (str != null ? str.hashCode() : 0);
    }

    @Override // defpackage.fgk
    public final void i(Integer num) {
        this.a.a.b = num;
    }

    @Override // defpackage.m9h
    public final Integer j() {
        return this.b.d;
    }

    @Override // defpackage.xui
    public final void k(Integer num) {
        this.c.c = num;
    }

    @Override // defpackage.xui
    public final void l(Integer num) {
        this.c.b = num;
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

    @Override // defpackage.xui
    public final void r(Boolean bool) {
        this.c.a = bool;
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

    @Override // defpackage.xui
    public final Integer y() {
        return this.c.b;
    }

    @Override // defpackage.xui
    public final Integer z() {
        return this.c.c;
    }
}
