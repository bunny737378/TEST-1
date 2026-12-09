package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gqf implements sv5 {
    public static final gqf a;
    private static final i9e descriptor;

    static {
        gqf gqfVar = new gqf();
        a = gqfVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.content.SimklTrendingRatings", gqfVar, 3);
        zlbVar.l("simkl", true);
        zlbVar.l("imdb", true);
        zlbVar.l("mal", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        skf skfVar = skf.a;
        return new id7[]{rn3.C(skfVar), rn3.C(skfVar), rn3.C(skfVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        wkf wkfVar = null;
        wkf wkfVar2 = null;
        wkf wkfVar3 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                wkfVar = (wkf) h13VarC.y(i9eVar, 0, skf.a, wkfVar);
                i |= 1;
            } else if (iK == 1) {
                wkfVar2 = (wkf) h13VarC.y(i9eVar, 1, skf.a, wkfVar2);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                wkfVar3 = (wkf) h13VarC.y(i9eVar, 2, skf.a, wkfVar3);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new iqf(i, wkfVar, wkfVar2, wkfVar3);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        iqf iqfVar = (iqf) obj;
        iqfVar.getClass();
        wkf wkfVar = iqfVar.c;
        wkf wkfVar2 = iqfVar.b;
        wkf wkfVar3 = iqfVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || wkfVar3 != null) {
            i13VarC.z(i9eVar, 0, skf.a, wkfVar3);
        }
        if (i13VarC.f(i9eVar) || wkfVar2 != null) {
            i13VarC.z(i9eVar, 1, skf.a, wkfVar2);
        }
        if (i13VarC.f(i9eVar) || wkfVar != null) {
            i13VarC.z(i9eVar, 2, skf.a, wkfVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
