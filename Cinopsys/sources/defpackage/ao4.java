package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ao4 implements on4 {
    public s5h b;
    public String a = "";
    public int c = Integer.MAX_VALUE;
    public vx5 d = tx5.a;

    @Override // defpackage.on4
    public final on4 a() {
        ao4 ao4Var = new ao4();
        ao4Var.d = this.d;
        ao4Var.a = this.a;
        ao4Var.b = this.b;
        ao4Var.c = this.c;
        return ao4Var;
    }

    @Override // defpackage.on4
    public final vx5 b() {
        return this.d;
    }

    @Override // defpackage.on4
    public final void c(vx5 vx5Var) {
        this.d = vx5Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EmittableText(");
        sb.append(this.a);
        sb.append(", style=");
        sb.append(this.b);
        sb.append(", modifier=");
        sb.append(this.d);
        sb.append(", maxLines=");
        return cg5.o(sb, this.c, ')');
    }
}
