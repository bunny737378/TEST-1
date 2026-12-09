package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class oq<T> extends wr9 {
    public final jr q;
    public final dsa t;
    public final boolean u;
    public final qm1 v;

    public oq(jr jrVar, dsa dsaVar, boolean z, qm1 qm1Var) {
        this.q = jrVar;
        this.t = dsaVar;
        this.u = z;
        this.v = qm1Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        dr drVar = new dr(bn1.a, this.u, null, this.t);
        drVar.d0 = this.q;
        drVar.e0 = this.v;
        return drVar;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        boolean z;
        boolean z2;
        dr drVar = (dr) rr9Var;
        qm1 qm1Var = this.v;
        drVar.e0 = qm1Var;
        jr jrVar = drVar.d0;
        jr jrVar2 = this.q;
        if (e77.i(jrVar, jrVar2)) {
            z = false;
        } else {
            drVar.d0 = jrVar2;
            drVar.Q1(qm1Var);
            z = true;
        }
        dsa dsaVar = drVar.I;
        dsa dsaVar2 = this.t;
        if (dsaVar != dsaVar2) {
            drVar.I = dsaVar2;
            z2 = true;
        } else {
            z2 = z;
        }
        drVar.N1(drVar.J, this.u, null, dsaVar2, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof oq) {
            oq oqVar = (oq) obj;
            if (this.q == oqVar.q && this.t == oqVar.t && this.u == oqVar.u && e77.i(this.v, oqVar.v)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iD = tb2.d((this.t.hashCode() + (this.q.hashCode() * 31)) * 31, 28629151, this.u);
        qm1 qm1Var = this.v;
        return iD + (qm1Var != null ? qm1Var.hashCode() : 0);
    }
}
