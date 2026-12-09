package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class k4b extends wr9 {
    public final c4b q;
    public final c4b t;

    public k4b(c4b c4bVar, c4b c4bVar2) {
        this.q = c4bVar;
        this.t = c4bVar2;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        l4b l4bVar = new l4b();
        l4bVar.G = 1.0f;
        l4bVar.H = this.q;
        l4bVar.I = this.t;
        return l4bVar;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        l4b l4bVar = (l4b) rr9Var;
        l4bVar.G = 1.0f;
        l4bVar.H = this.q;
        l4bVar.I = this.t;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k4b)) {
            return false;
        }
        k4b k4bVar = (k4b) obj;
        return e77.i(this.q, k4bVar.q) && e77.i(this.t, k4bVar.t);
    }

    public final int hashCode() {
        c4b c4bVar = this.q;
        int iHashCode = (c4bVar != null ? c4bVar.hashCode() : 0) * 31;
        c4b c4bVar2 = this.t;
        return ((iHashCode + (c4bVar2 != null ? c4bVar2.hashCode() : 0)) * 31) + 1065353216;
    }
}
