package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class go1 extends wr9 {
    public final io1 q;

    public go1(io1 io1Var) {
        this.q = io1Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        return new jo1(this.q);
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        jo1 jo1Var = (jo1) rr9Var;
        io1 io1Var = jo1Var.G;
        if (io1Var != null) {
            io1Var.a.l(jo1Var);
        }
        io1 io1Var2 = this.q;
        if (io1Var2 != null) {
            io1Var2.a.b(jo1Var);
        }
        jo1Var.G = io1Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof go1) {
            return e77.i(this.q, ((go1) obj).q);
        }
        return false;
    }

    public final int hashCode() {
        return this.q.hashCode();
    }
}
