package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jn7 implements xu1 {
    public final /* synthetic */ p1a a;
    public final oj8 b = new oj8((byte) 17, false);

    public jn7(am7 am7Var) {
        this.a = dbg.j(am7Var, 6);
    }

    public final void b(vjk vjkVar, float f, wn7 wn7Var) {
        oj8 oj8Var = this.b;
        oj8Var.t = wn7Var;
        oj8Var.u = vjkVar;
        this.a.j(oj8Var, f);
    }

    @Override // defpackage.xu1
    public final int[] c() {
        return this.a.l;
    }

    @Override // defpackage.xu1
    public final int[] d() {
        return this.a.k;
    }

    @Override // defpackage.xu1
    public final boolean f() {
        return this.a.f();
    }

    @Override // defpackage.xu1
    public final void h() {
        this.a.h();
    }

    @Override // defpackage.xu1
    public final void a() {
    }
}
