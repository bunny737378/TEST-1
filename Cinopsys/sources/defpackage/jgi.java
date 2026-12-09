package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jgi {
    public final zji a;
    public final f4b b = tl8.B(null);
    public final /* synthetic */ qgi c;

    public jgi(qgi qgiVar, zji zjiVar, String str) {
        this.c = qgiVar;
        this.a = zjiVar;
    }

    public final igi a(gt5 gt5Var, gt5 gt5Var2) {
        return b(gt5Var, null, null, gt5Var2);
    }

    public final igi b(gt5 gt5Var, Object obj, j30 j30Var, gt5 gt5Var2) {
        igi igiVarD = d();
        qgi qgiVar = this.c;
        if (igiVarD == null) {
            Object objJ = gt5Var2.j(qgiVar.a.q());
            Object objJ2 = gt5Var2.j(qgiVar.a.q());
            zji zjiVar = this.a;
            j30 j30Var2 = (j30) zjiVar.a.j(objJ2);
            j30Var2.d();
            ngi ngiVar = new ngi(qgiVar, objJ, j30Var2, zjiVar);
            igiVarD = new igi(this, ngiVar, gt5Var, gt5Var2);
            this.b.setValue(igiVarD);
            qgiVar.i.add(ngiVar);
        }
        igiVarD.u = gt5Var2;
        igiVarD.t = gt5Var;
        igiVarD.b(qgiVar.f(), obj, j30Var);
        return igiVarD;
    }

    public final igi d() {
        return (igi) this.b.getValue();
    }

    public final void e() {
        igi igiVarD = d();
        if (igiVarD != null) {
            ngi ngiVar = igiVarD.q;
            gt5 gt5Var = igiVarD.u;
            qgi qgiVar = this.c;
            ngiVar.g(gt5Var.j(qgiVar.f().b()), igiVarD.u.j(qgiVar.f().d()), (id5) igiVarD.t.j(qgiVar.f()));
        }
    }
}
