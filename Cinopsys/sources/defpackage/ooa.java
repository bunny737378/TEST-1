package defpackage;

/* JADX INFO: loaded from: classes.dex */
final class ooa extends wr9 {
    public final gt5 q;

    public ooa(gt5 gt5Var) {
        this.q = gt5Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        qoa qoaVar = new qoa();
        qoaVar.G = this.q;
        return qoaVar;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        ((qoa) rr9Var).G = this.q;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ooa) {
            return this.q == ((ooa) obj).q;
        }
        return false;
    }

    public final int hashCode() {
        return this.q.hashCode();
    }
}
