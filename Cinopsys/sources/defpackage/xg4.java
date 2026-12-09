package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class xg4<T> extends wr9 {
    public final jr q;
    public final ut5 t;
    public final dsa u;

    public xg4(jr jrVar, ut5 ut5Var, dsa dsaVar) {
        this.q = jrVar;
        this.t = ut5Var;
        this.u = dsaVar;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        yg4 yg4Var = new yg4();
        yg4Var.G = this.q;
        yg4Var.H = this.t;
        yg4Var.I = this.u;
        return yg4Var;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        yg4 yg4Var = (yg4) rr9Var;
        jr jrVar = yg4Var.G;
        jr jrVar2 = this.q;
        boolean zI = e77.i(jrVar, jrVar2);
        yg4Var.G = jrVar2;
        yg4Var.H = this.t;
        yg4Var.I = this.u;
        if (zI) {
            return;
        }
        yg4Var.J = false;
        bf3.L(yg4Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof xg4) {
            xg4 xg4Var = (xg4) obj;
            if (this.q == xg4Var.q && this.t == xg4Var.t && this.u == xg4Var.u) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.u.hashCode() + ((this.t.hashCode() + (this.q.hashCode() * 31)) * 31);
    }
}
