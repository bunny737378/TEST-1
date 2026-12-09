package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class r1b extends wr9 {
    public final q1b q;

    public r1b(q1b q1bVar) {
        this.q = q1bVar;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        t1b t1bVar = new t1b();
        t1bVar.G = this.q;
        return t1bVar;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        ((t1b) rr9Var).G = this.q;
    }

    public final boolean equals(Object obj) {
        r1b r1bVar = obj instanceof r1b ? (r1b) obj : null;
        if (r1bVar == null) {
            return false;
        }
        return e77.i(this.q, r1bVar.q);
    }

    public final int hashCode() {
        return this.q.hashCode();
    }
}
