package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class hrd extends wr9 {
    public final lqd q;
    public final boolean t;

    public hrd(lqd lqdVar, boolean z) {
        this.q = lqdVar;
        this.t = z;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        fqd fqdVar = new fqd();
        fqdVar.G = this.q;
        fqdVar.H = this.t;
        return fqdVar;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        fqd fqdVar = (fqd) rr9Var;
        fqdVar.G = this.q;
        fqdVar.H = this.t;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hrd)) {
            return false;
        }
        hrd hrdVar = (hrd) obj;
        return e77.i(this.q, hrdVar.q) && this.t == hrdVar.t;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.t) + (((this.q.hashCode() * 31) + 1237) * 31);
    }
}
