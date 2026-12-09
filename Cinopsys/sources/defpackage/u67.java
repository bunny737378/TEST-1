package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class u67 extends wr9 {
    public final y67 q;

    public u67(y67 y67Var) {
        this.q = y67Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        v67 v67Var = new v67();
        v67Var.G = this.q;
        v67Var.H = true;
        return v67Var;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        v67 v67Var = (v67) rr9Var;
        v67Var.G = this.q;
        v67Var.H = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        u67 u67Var = obj instanceof u67 ? (u67) obj : null;
        return u67Var != null && this.q == u67Var.q;
    }

    public final int hashCode() {
        return (this.q.hashCode() * 31) + 1231;
    }
}
