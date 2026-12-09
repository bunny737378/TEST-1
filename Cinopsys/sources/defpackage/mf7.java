package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mf7 implements ff8 {
    public final cvg q;

    public mf7(String str) {
        this.q = new cvg(new bf0(str, (byte) 28));
    }

    @Override // defpackage.ff8
    public final boolean a() {
        return k().a();
    }

    @Override // defpackage.ff8
    public final boolean b() {
        return k().b();
    }

    @Override // defpackage.ff8
    public final boolean c() {
        return k().c();
    }

    @Override // defpackage.ff8
    public final boolean d() {
        return k().d();
    }

    @Override // defpackage.ff8
    public final boolean e() {
        return k().e();
    }

    @Override // defpackage.ff8
    public final void f(String str, Throwable th) {
        k().f(str, th);
    }

    @Override // defpackage.ff8
    public final void g(String str, Throwable th) {
        k().g(str, th);
    }

    @Override // defpackage.ff8
    public final void h(String str) {
        k().h(str);
    }

    @Override // defpackage.ff8
    public final void i(String str) {
        k().i(str);
    }

    public final ff8 k() {
        return (ff8) this.q.getValue();
    }
}
