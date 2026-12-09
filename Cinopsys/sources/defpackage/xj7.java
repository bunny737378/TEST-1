package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xj7 extends wr9 {
    public final float q;
    public final boolean t;

    public xj7(float f, boolean z) {
        this.q = f;
        this.t = z;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        yj7 yj7Var = new yj7();
        yj7Var.G = this.q;
        yj7Var.H = this.t;
        return yj7Var;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        yj7 yj7Var = (yj7) rr9Var;
        yj7Var.G = this.q;
        yj7Var.H = this.t;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        xj7 xj7Var = obj instanceof xj7 ? (xj7) obj : null;
        return xj7Var != null && this.q == xj7Var.q && this.t == xj7Var.t;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.t) + (Float.hashCode(this.q) * 31);
    }
}
