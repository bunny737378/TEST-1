package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class vqb implements id7 {
    public static final vqb a = new vqb();
    public static final id7 b = rn3.C(y47.a);
    public static final k9e c = zsk.h("PricingPhase", new i9e[0], new wva((byte) 23));

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        k9e k9eVar = c;
        h13 h13VarC = jv3Var.c(k9eVar);
        xbb xbbVar = null;
        d1d d1dVar = null;
        Integer num = null;
        sqb sqbVar = null;
        while (true) {
            int iK = h13VarC.k(k9eVar);
            if (iK == -1) {
                xbbVar.getClass();
                d1dVar.getClass();
                sqbVar.getClass();
                uqb uqbVar = new uqb(xbbVar, d1dVar, num, sqbVar);
                h13VarC.a(k9eVar);
                return uqbVar;
            }
            if (iK == 0) {
                xbbVar = (xbb) h13VarC.s(k9eVar, 0, dcb.a, null);
            } else if (iK == 1) {
                d1dVar = (d1d) h13VarC.s(k9eVar, 1, f1d.a, null);
            } else if (iK == 2) {
                num = (Integer) h13VarC.s(k9eVar, 2, b, null);
            } else {
                if (iK != 3) {
                    ds.r(bjb.n("Unexpected index: ", iK));
                    return null;
                }
                sqbVar = (sqb) h13VarC.s(k9eVar, 3, tqb.a, null);
            }
        }
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        uqb uqbVar = (uqb) obj;
        uqbVar.getClass();
        k9e k9eVar = c;
        i13 i13VarC = yp4Var.c(k9eVar);
        i13VarC.o(k9eVar, 0, dcb.a, uqbVar.q);
        i13VarC.o(k9eVar, 1, f1d.a, uqbVar.t);
        i13VarC.o(k9eVar, 2, b, uqbVar.u);
        i13VarC.o(k9eVar, 3, tqb.a, uqbVar.v);
        i13VarC.a(k9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return c;
    }
}
