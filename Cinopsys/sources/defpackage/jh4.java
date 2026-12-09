package defpackage;

/* JADX INFO: loaded from: classes.dex */
final class jh4 extends wr9 {
    public final gt5 q;

    public jh4(gt5 gt5Var) {
        this.q = gt5Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        ih4 ih4Var = new ih4();
        ih4Var.G = this.q;
        return ih4Var;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        ((ih4) rr9Var).G = this.q;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof jh4) {
            return this.q == ((jh4) obj).q;
        }
        return false;
    }

    public final int hashCode() {
        return this.q.hashCode();
    }
}
