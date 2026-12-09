package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wn4 implements on4 {
    public float b;
    public vx5 a = tx5.a;
    public ym2 c = g4c.a;
    public ym2 d = g4c.b;

    @Override // defpackage.on4
    public final on4 a() {
        wn4 wn4Var = new wn4();
        wn4Var.a = this.a;
        wn4Var.b = this.b;
        wn4Var.c = this.c;
        wn4Var.d = this.d;
        return wn4Var;
    }

    @Override // defpackage.on4
    public final vx5 b() {
        return this.a;
    }

    @Override // defpackage.on4
    public final void c(vx5 vx5Var) {
        this.a = vx5Var;
    }

    public final String toString() {
        return "EmittableLinearProgressIndicator(modifier=" + this.a + ", progress=" + this.b + ", indeterminate=false, color=" + this.c + ", backgroundColor=" + this.d + ')';
    }
}
