package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class do1 extends wr9 {
    public final ez q;

    public do1(ez ezVar) {
        this.q = ezVar;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        return new fo1(this.q);
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        fo1 fo1Var = (fo1) rr9Var;
        ez ezVar = this.q;
        fo1Var.G = ezVar;
        if (fo1Var.F) {
            ezVar.j(fo1Var.H);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof do1) {
            return this.q == ((do1) obj).q;
        }
        return false;
    }

    public final int hashCode() {
        return this.q.hashCode();
    }
}
