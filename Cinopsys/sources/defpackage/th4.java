package defpackage;

/* JADX INFO: loaded from: classes.dex */
final class th4 extends wr9 {
    public final gt5 q;

    public th4(gt5 gt5Var) {
        this.q = gt5Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        uh4 uh4Var = new uh4();
        uh4Var.G = this.q;
        return uh4Var;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        ((uh4) rr9Var).G = this.q;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof th4) {
            return this.q == ((th4) obj).q;
        }
        return false;
    }

    public final int hashCode() {
        return this.q.hashCode();
    }
}
