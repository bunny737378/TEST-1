package defpackage;

/* JADX INFO: loaded from: classes.dex */
final class fh7 extends wr9 {
    public final vt5 q;

    public fh7(vt5 vt5Var) {
        this.q = vt5Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        nh7 nh7Var = new nh7();
        nh7Var.G = this.q;
        return nh7Var;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        ((nh7) rr9Var).G = this.q;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof fh7) {
            return this.q == ((fh7) obj).q;
        }
        return false;
    }

    public final int hashCode() {
        return this.q.hashCode();
    }
}
