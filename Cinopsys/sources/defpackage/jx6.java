package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class jx6 extends j2 implements mx6 {
    public final v2 q;
    public final int t;
    public final int u;

    public jx6(v2 v2Var, int i, int i2) {
        this.q = v2Var;
        this.t = i;
        i53.i(i, i2, v2Var.b());
        this.u = i2 - i;
    }

    @Override // defpackage.k0
    public final int b() {
        return this.u;
    }

    @Override // java.util.List
    public final Object get(int i) {
        i53.g(i, this.u);
        return this.q.get(this.t + i);
    }

    @Override // defpackage.j2, java.util.List
    public final jx6 subList(int i, int i2) {
        i53.i(i, i2, this.u);
        int i3 = this.t;
        return new jx6(this.q, i + i3, i3 + i2);
    }
}
