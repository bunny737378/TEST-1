package defpackage;

/* JADX INFO: loaded from: classes.dex */
final class fh0 extends wr9 {
    public final float q;
    public final boolean t;

    public fh0(float f, boolean z) {
        this.q = f;
        this.t = z;
        if (f > 0.0f) {
            return;
        }
        h17.a("aspectRatio " + f + " must be > 0");
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        gh0 gh0Var = new gh0();
        gh0Var.G = this.q;
        gh0Var.H = this.t;
        return gh0Var;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        gh0 gh0Var = (gh0) rr9Var;
        gh0Var.G = this.q;
        gh0Var.H = this.t;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        fh0 fh0Var = obj instanceof fh0 ? (fh0) obj : null;
        if (fh0Var == null || this.q != fh0Var.q) {
            return false;
        }
        return this.t == ((fh0) obj).t;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.t) + (Float.hashCode(this.q) * 31);
    }
}
