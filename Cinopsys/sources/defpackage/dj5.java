package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class dj5 extends wr9 {
    public final gt5 q;

    public dj5(gt5 gt5Var) {
        this.q = gt5Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        ej5 ej5Var = new ej5();
        ej5Var.G = this.q;
        return ej5Var;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        ((ej5) rr9Var).G = this.q;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof dj5) {
            return this.q == ((dj5) obj).q;
        }
        return false;
    }

    public final int hashCode() {
        return this.q.hashCode();
    }
}
