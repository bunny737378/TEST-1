package defpackage;

/* JADX INFO: loaded from: classes.dex */
final class cj1 extends wr9 {
    public final gt5 q;

    public cj1(gt5 gt5Var) {
        this.q = gt5Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        return new dj1(this.q);
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        dj1 dj1Var = (dj1) rr9Var;
        gt5 gt5Var = this.q;
        dj1Var.G = gt5Var;
        bf3.h0(dj1Var, gt5Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof cj1) {
            return this.q == ((cj1) obj).q;
        }
        return false;
    }

    public final int hashCode() {
        return this.q.hashCode();
    }
}
