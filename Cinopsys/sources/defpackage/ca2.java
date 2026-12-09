package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ca2 extends wr9 {
    public final n3 q;

    public ca2(n3 n3Var) {
        this.q = n3Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        ba2 ba2Var = new ba2();
        ba2Var.G = this.q;
        return ba2Var;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        ba2 ba2Var = (ba2) rr9Var;
        ba2Var.G = this.q;
        leg.v0(ba2Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ca2) {
            return this.q == ((ca2) obj).q;
        }
        return false;
    }

    public final int hashCode() {
        return this.q.hashCode();
    }
}
