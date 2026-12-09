package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cuf extends wr9 {
    public final znd q;
    public final et5 t;

    public cuf(znd zndVar, et5 et5Var) {
        this.q = zndVar;
        this.t = et5Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        return new duf(this.q, this.t);
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        duf dufVar = (duf) rr9Var;
        dufVar.G.setValue(this.q);
        dufVar.H.setValue(this.t);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof cuf)) {
            return false;
        }
        cuf cufVar = (cuf) obj;
        return cufVar.t == this.t && cufVar.q == this.q;
    }

    public final int hashCode() {
        return this.q.hashCode() + (this.t.hashCode() * 31);
    }
}
