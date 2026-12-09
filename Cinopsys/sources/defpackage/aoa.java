package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class aoa extends e6a {
    public final boa h;
    public boolean i;

    public aoa(boa boaVar, coa coaVar) {
        super(coaVar, boaVar.b, 0);
        this.h = boaVar;
        this.i = true;
    }

    @Override // defpackage.e6a
    public final void c() {
        this.h.a();
    }

    @Override // defpackage.e6a
    public final void d() {
        this.h.b();
    }

    @Override // defpackage.e6a
    public final void e(b6a b6aVar) {
        this.h.c(new tu0(b6aVar));
    }

    @Override // defpackage.e6a
    public final void f(b6a b6aVar) {
        b6aVar.getClass();
        this.h.d(new tu0(b6aVar));
    }

    public final void j(boolean z) {
        this.i = z;
        i(z && this.h.b);
    }
}
