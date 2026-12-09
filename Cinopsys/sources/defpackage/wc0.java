package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class wc0 extends wr9 implements z7e {
    public final boolean q;
    public final gt5 t;

    public wc0(gt5 gt5Var, boolean z) {
        this.q = z;
        this.t = gt5Var;
    }

    @Override // defpackage.z7e
    public final w7e a1() {
        w7e w7eVar = new w7e();
        w7eVar.u = this.q;
        this.t.j(w7eVar);
        return w7eVar;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        return new va3(this.q, false, this.t);
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        va3 va3Var = (va3) rr9Var;
        va3Var.G = this.q;
        va3Var.I = this.t;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wc0)) {
            return false;
        }
        wc0 wc0Var = (wc0) obj;
        return this.q == wc0Var.q && this.t == wc0Var.t;
    }

    public final int hashCode() {
        return this.t.hashCode() + (Boolean.hashCode(this.q) * 31);
    }
}
