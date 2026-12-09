package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mh2 extends wr9 implements z7e {
    public final gt5 q;

    public mh2(gt5 gt5Var) {
        this.q = gt5Var;
    }

    @Override // defpackage.z7e
    public final w7e a1() {
        w7e w7eVar = new w7e();
        w7eVar.u = false;
        w7eVar.v = true;
        this.q.j(w7eVar);
        return w7eVar;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        return new va3(false, true, this.q);
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        ((va3) rr9Var).I = this.q;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof mh2) {
            return this.q == ((mh2) obj).q;
        }
        return false;
    }

    public final int hashCode() {
        return this.q.hashCode();
    }
}
