package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class rmd extends up6 {
    public final pmd q;
    public final byte[] t;
    public final qq6 u;
    public final zo6 v;
    public final ku5 w;
    public final ku5 x;
    public final qa6 y;
    public final yb3 z;

    public rmd(pmd pmdVar, byte[] bArr, up6 up6Var) {
        this.q = pmdVar;
        this.t = bArr;
        this.u = up6Var.e();
        this.v = up6Var.f();
        this.w = up6Var.c();
        this.x = up6Var.d();
        this.y = up6Var.a();
        this.z = up6Var.i();
    }

    @Override // defpackage.up6
    public final ln6 N() {
        return this.q;
    }

    @Override // defpackage.po6
    public final qa6 a() {
        return this.y;
    }

    @Override // defpackage.up6
    public final zs1 b() {
        byte[] bArr = this.t;
        int length = bArr.length;
        ep1 ep1Var = new ep1();
        ep1Var.y(length, bArr);
        return new n1g(ep1Var);
    }

    @Override // defpackage.up6
    public final ku5 c() {
        return this.w;
    }

    @Override // defpackage.up6
    public final ku5 d() {
        return this.x;
    }

    @Override // defpackage.up6
    public final qq6 e() {
        return this.u;
    }

    @Override // defpackage.up6
    public final zo6 f() {
        return this.v;
    }

    @Override // defpackage.hc3
    public final yb3 i() {
        return this.z;
    }
}
