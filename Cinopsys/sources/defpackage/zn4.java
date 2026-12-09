package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zn4 implements on4 {
    public vx5 a = tx5.a;

    @Override // defpackage.on4
    public final on4 a() {
        zn4 zn4Var = new zn4();
        zn4Var.a = this.a;
        return zn4Var;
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
        return "EmittableSpacer(modifier=" + this.a + ')';
    }
}
