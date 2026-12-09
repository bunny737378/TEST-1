package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lfa implements sv5 {
    public static final lfa a;
    private static final i9e descriptor;

    static {
        lfa lfaVar = new lfa();
        a = lfaVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.NoteRequest", lfaVar, 6);
        zlbVar.l("notes", false);
        zlbVar.l("movie", true);
        zlbVar.l("show", true);
        zlbVar.l("season", true);
        zlbVar.l("episode", true);
        zlbVar.l("person", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        gea geaVar = gea.a;
        return new id7[]{ocg.a, rn3.C(geaVar), rn3.C(geaVar), rn3.C(ofa.a), rn3.C(dea.a), rn3.C(geaVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String strO = null;
        iea ieaVar = null;
        iea ieaVar2 = null;
        qfa qfaVar = null;
        fea feaVar = null;
        iea ieaVar3 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strO = h13VarC.o(i9eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    ieaVar = (iea) h13VarC.y(i9eVar, 1, gea.a, ieaVar);
                    i |= 2;
                    break;
                case 2:
                    ieaVar2 = (iea) h13VarC.y(i9eVar, 2, gea.a, ieaVar2);
                    i |= 4;
                    break;
                case 3:
                    qfaVar = (qfa) h13VarC.y(i9eVar, 3, ofa.a, qfaVar);
                    i |= 8;
                    break;
                case 4:
                    feaVar = (fea) h13VarC.y(i9eVar, 4, dea.a, feaVar);
                    i |= 16;
                    break;
                case 5:
                    ieaVar3 = (iea) h13VarC.y(i9eVar, 5, gea.a, ieaVar3);
                    i |= 32;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new nfa(i, strO, ieaVar, ieaVar2, qfaVar, feaVar, ieaVar3);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        nfa nfaVar = (nfa) obj;
        nfaVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = nfaVar.a;
        iea ieaVar = nfaVar.f;
        fea feaVar = nfaVar.e;
        qfa qfaVar = nfaVar.d;
        iea ieaVar2 = nfaVar.c;
        iea ieaVar3 = nfaVar.b;
        i13VarC.w(i9eVar, 0, str);
        if (i13VarC.f(i9eVar) || ieaVar3 != null) {
            i13VarC.z(i9eVar, 1, gea.a, ieaVar3);
        }
        if (i13VarC.f(i9eVar) || ieaVar2 != null) {
            i13VarC.z(i9eVar, 2, gea.a, ieaVar2);
        }
        if (i13VarC.f(i9eVar) || qfaVar != null) {
            i13VarC.z(i9eVar, 3, ofa.a, qfaVar);
        }
        if (i13VarC.f(i9eVar) || feaVar != null) {
            i13VarC.z(i9eVar, 4, dea.a, feaVar);
        }
        if (i13VarC.f(i9eVar) || ieaVar != null) {
            i13VarC.z(i9eVar, 5, gea.a, ieaVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
