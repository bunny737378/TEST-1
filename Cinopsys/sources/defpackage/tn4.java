package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tn4 implements on4 {
    public gv6 b;
    public vmb c;
    public Float d;
    public vx5 a = tx5.a;
    public int e = 1;

    @Override // defpackage.on4
    public final on4 a() {
        tn4 tn4Var = new tn4();
        tn4Var.a = this.a;
        tn4Var.b = this.b;
        tn4Var.c = this.c;
        tn4Var.d = this.d;
        tn4Var.e = this.e;
        return tn4Var;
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
        return "EmittableImage(modifier=" + this.a + ", provider=" + this.b + ", colorFilterParams=" + this.c + ", alpha=" + this.d + ", contentScale=" + ((Object) t73.a(this.e)) + ')';
    }
}
