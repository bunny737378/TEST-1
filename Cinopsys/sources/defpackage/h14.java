package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class h14 extends wr9 {
    public final rz q;

    public h14(rz rzVar) {
        this.q = rzVar;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        vbd vbdVar = rpe.f;
        i14 i14Var = new i14();
        i14Var.I = this.q;
        i14Var.J = vbdVar;
        i14Var.K = nal.k;
        return i14Var;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        i14 i14Var = (i14) rr9Var;
        vbd vbdVar = rpe.f;
        rz rzVar = i14Var.I;
        rz rzVar2 = this.q;
        if (e77.i(rzVar, rzVar2) && vbdVar == i14Var.J) {
            return;
        }
        i14Var.I = rzVar2;
        i14Var.J = vbdVar;
        i14Var.K = new f05(rzVar2, i14Var.G);
        bf3.L(i14Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h14) {
            return e77.i(this.q, ((h14) obj).q);
        }
        return false;
    }

    public final int hashCode() {
        return rpe.f.hashCode() + (this.q.hashCode() * 31);
    }
}
