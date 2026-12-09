package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class j4b extends wr9 {
    public final f5 q;

    public j4b(f5 f5Var) {
        this.q = f5Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        i4b i4bVar = new i4b();
        i4bVar.G = this.q;
        return i4bVar;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        i4b i4bVar = (i4b) rr9Var;
        i4bVar.G = this.q;
        leg.v0(i4bVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j4b) {
            return this.q == ((j4b) obj).q;
        }
        return false;
    }

    public final int hashCode() {
        return this.q.hashCode();
    }
}
