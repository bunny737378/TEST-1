package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gn1 extends wr9 {
    public final vg8 q;
    public final ut5 t;

    public gn1(vg8 vg8Var, ut5 ut5Var) {
        this.q = vg8Var;
        this.t = ut5Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        return new in1(this.q, this.t);
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        in1 in1Var = (in1) rr9Var;
        in1Var.G = this.q;
        in1Var.H = this.t;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gn1)) {
            return false;
        }
        gn1 gn1Var = (gn1) obj;
        return gn1Var.q.equals(this.q) && gn1Var.t == this.t;
    }

    public final int hashCode() {
        return ((this.t.hashCode() + ((lyb.a.hashCode() + (this.q.hashCode() * 31)) * 31)) * 31) + 1237;
    }
}
