package defpackage;

/* JADX INFO: loaded from: classes.dex */
final class ac5 extends wr9 {
    public final b84 q;
    public final float t;

    public ac5(b84 b84Var, float f) {
        this.q = b84Var;
        this.t = f;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        bc5 bc5Var = new bc5();
        bc5Var.G = this.q;
        bc5Var.H = this.t;
        return bc5Var;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        bc5 bc5Var = (bc5) rr9Var;
        bc5Var.G = this.q;
        bc5Var.H = this.t;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ac5)) {
            return false;
        }
        ac5 ac5Var = (ac5) obj;
        return this.q == ac5Var.q && this.t == ac5Var.t;
    }

    public final int hashCode() {
        return Float.hashCode(this.t) + (this.q.hashCode() * 31);
    }
}
