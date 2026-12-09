package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class ll6 extends wr9 {
    public final c3a q;

    public ll6(c3a c3aVar) {
        this.q = c3aVar;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        pl6 pl6Var = new pl6();
        pl6Var.G = this.q;
        return pl6Var;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        pl6 pl6Var = (pl6) rr9Var;
        c3a c3aVar = pl6Var.G;
        c3a c3aVar2 = this.q;
        if (e77.i(c3aVar, c3aVar2)) {
            return;
        }
        pl6Var.v1();
        pl6Var.G = c3aVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ll6) && e77.i(((ll6) obj).q, this.q);
    }

    public final int hashCode() {
        return this.q.hashCode() * 31;
    }
}
