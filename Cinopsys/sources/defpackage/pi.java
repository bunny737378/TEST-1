package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class pi extends wr9 {
    public final ut5 q;

    public pi(ut5 ut5Var) {
        this.q = ut5Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        return new ri(this.q);
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        ((ri) rr9Var).I = this.q;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof pi) {
            return this.q == ((pi) obj).q;
        }
        return false;
    }

    public final int hashCode() {
        return this.q.hashCode();
    }
}
