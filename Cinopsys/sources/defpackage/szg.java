package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class szg extends wr9 {
    public final ut5 q;

    public szg(ut5 ut5Var) {
        this.q = ut5Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        return new uzg(this.q);
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        ((uzg) rr9Var).I = this.q;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof szg) {
            return this.q == ((szg) obj).q;
        }
        return false;
    }

    public final int hashCode() {
        ut5 ut5Var = this.q;
        if (ut5Var != null) {
            return ut5Var.hashCode();
        }
        return 0;
    }
}
