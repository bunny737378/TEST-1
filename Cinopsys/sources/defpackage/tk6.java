package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tk6 extends wr9 {
    public final pg1 q;

    public tk6(pg1 pg1Var) {
        this.q = pg1Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        uk6 uk6Var = new uk6();
        uk6Var.G = this.q;
        return uk6Var;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        ((uk6) rr9Var).G = this.q;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        tk6 tk6Var = obj instanceof tk6 ? (tk6) obj : null;
        if (tk6Var == null) {
            return false;
        }
        return this.q.equals(tk6Var.q);
    }

    public final int hashCode() {
        return Float.hashCode(this.q.a);
    }
}
