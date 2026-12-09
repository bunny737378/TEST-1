package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class soa extends wr9 {
    public final gt5 q;

    public soa(gt5 gt5Var) {
        this.q = gt5Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        toa toaVar = new toa();
        toaVar.G = this.q;
        return toaVar;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        ((toa) rr9Var).G = this.q;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof soa) {
            return this.q == ((soa) obj).q;
        }
        return false;
    }

    public final int hashCode() {
        return this.q.hashCode();
    }
}
