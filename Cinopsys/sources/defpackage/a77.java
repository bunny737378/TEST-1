package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class a77 extends wr9 {
    public final y67 q;

    public a77(y67 y67Var) {
        this.q = y67Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        c77 c77Var = new c77();
        c77Var.G = this.q;
        c77Var.H = true;
        return c77Var;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        c77 c77Var = (c77) rr9Var;
        c77Var.G = this.q;
        c77Var.H = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        a77 a77Var = obj instanceof a77 ? (a77) obj : null;
        return a77Var != null && this.q == a77Var.q;
    }

    public final int hashCode() {
        return (this.q.hashCode() * 31) + 1231;
    }
}
