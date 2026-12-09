package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class z27 extends wr9 {
    public final e9k q;

    public z27(e9k e9kVar) {
        this.q = e9kVar;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        return new b37(this.q);
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        b37 b37Var = (b37) rr9Var;
        e9k e9kVar = b37Var.I;
        e9k e9kVar2 = this.q;
        if (e77.i(e9kVar2, e9kVar)) {
            return;
        }
        b37Var.I = e9kVar2;
        b37Var.u1();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof z27) {
            return e77.i(((z27) obj).q, this.q);
        }
        return false;
    }

    public final int hashCode() {
        return this.q.hashCode();
    }
}
