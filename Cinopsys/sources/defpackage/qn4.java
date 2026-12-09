package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qn4 implements on4 {
    public vx5 a = tx5.a;
    public ym2 b = g4c.a;

    @Override // defpackage.on4
    public final on4 a() {
        qn4 qn4Var = new qn4();
        qn4Var.a = this.a;
        qn4Var.b = this.b;
        return qn4Var;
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
        return "EmittableCircularProgressIndicator(modifier=" + this.a + ", color=" + this.b + ')';
    }
}
