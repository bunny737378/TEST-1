package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class jgk implements t0, a4 {
    public final vc0 a;

    public jgk(vc0 vc0Var) {
        this.a = vc0Var;
    }

    @Override // defpackage.a4
    public final void g(je1 je1Var) {
        this.a.c(je1Var);
    }

    @Override // defpackage.t0
    public final vc0 h() {
        return this.a;
    }

    @Override // defpackage.t0
    public final t0 s() {
        return new jgk(new vc0((byte) 0));
    }
}
