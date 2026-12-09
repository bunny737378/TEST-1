package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class ns4 extends wr9 {
    public final int q;
    public final s7g t;

    public ns4(int i, s7g s7gVar) {
        s7gVar.getClass();
        this.q = i;
        this.t = s7gVar;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        s7g s7gVar = this.t;
        s7gVar.getClass();
        os4 os4Var = new os4();
        os4Var.G = this.q;
        os4Var.H = s7gVar;
        os4Var.I = bf3.a(1.0f);
        return os4Var;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        os4 os4Var = (os4) rr9Var;
        os4Var.getClass();
        os4Var.G = this.q;
        s7g s7gVar = this.t;
        s7gVar.getClass();
        os4Var.H = s7gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ns4)) {
            return false;
        }
        ns4 ns4Var = (ns4) obj;
        return this.q == ns4Var.q && e77.i(this.t, ns4Var.t);
    }

    public final int hashCode() {
        return this.t.hashCode() + (Integer.hashCode(this.q) * 31);
    }

    public final String toString() {
        return "EntranceElement(index=" + this.q + ", state=" + this.t + ")";
    }
}
