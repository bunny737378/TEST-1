package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class p63 extends wr9 {
    public final gt5 q;

    public p63(gt5 gt5Var) {
        this.q = gt5Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        q63 q63Var = new q63();
        q63Var.I = this.q;
        return q63Var;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        q63 q63Var = (q63) rr9Var;
        gt5 gt5Var = q63Var.I;
        gt5 gt5Var2 = this.q;
        if (gt5Var2 != gt5Var) {
            q63Var.I = gt5Var2;
            q63Var.u1();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p63) && ((p63) obj).q == this.q;
    }

    public final int hashCode() {
        return this.q.hashCode();
    }
}
