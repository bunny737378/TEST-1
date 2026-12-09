package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class dj1 extends rr9 implements qh7, b8e {
    public gt5 G;

    public dj1(gt5 gt5Var) {
        this.G = gt5Var;
    }

    @Override // defpackage.b8e
    public final void Y0(l8e l8eVar) {
        fje fjeVar;
        boolean z;
        gca gcaVarP = rn3.P(this, 2);
        if (gcaVarP.h0) {
            fjeVar = gcaVarP.d0;
            z = gcaVarP.g0;
        } else {
            xcd xcdVar = ick.g;
            if (xcdVar == null) {
                ick.g = new xcd();
            } else {
                xcdVar.a();
            }
            xcd xcdVar2 = ick.g;
            xcdVar2.getClass();
            xcdVar2.K = gcaVarP.M.R;
            xcdVar2.I = d26.P(gcaVarP.u);
            syf syfVarR = xw2.r();
            gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
            syf syfVarU = xw2.u(syfVarR);
            try {
                this.G.j(xcdVar2);
                xw2.x(syfVarR, syfVarU, gt5VarE);
                fjeVar = xcdVar2.F;
                z = xcdVar2.G;
            } catch (Throwable th) {
                xw2.x(syfVarR, syfVarU, gt5VarE);
                throw th;
            }
        }
        if (z) {
            j8e.t(l8eVar, fjeVar);
        }
    }

    @Override // defpackage.qh7
    public final xa9 c(ab9 ab9Var, sa9 sa9Var, long j) {
        lib libVarI = sa9Var.I(j);
        return ab9Var.a0(libVarI.q, libVarI.t, np4.q, new ju0(libVarI, this, (byte) 2));
    }

    @Override // defpackage.rr9
    public final boolean i1() {
        return false;
    }

    @Override // defpackage.b8e
    public final boolean o() {
        return false;
    }

    public final String toString() {
        return "BlockGraphicsLayerModifier(block=" + this.G + ")";
    }
}
