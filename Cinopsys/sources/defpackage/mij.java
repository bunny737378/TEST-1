package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mij implements sv5 {
    public static final mij a;
    private static final i9e descriptor;

    static {
        mij mijVar = new mij();
        a = mijVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrEpisodeBrief", mijVar, 3);
        zlbVar.l("season_number", true);
        zlbVar.l("number", true);
        zlbVar.l("air_date", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        y47 y47Var = y47.a;
        return new id7[]{rn3.C(y47Var), rn3.C(y47Var), rn3.C(ocg.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        Integer num = null;
        Integer num2 = null;
        String str = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                num = (Integer) h13VarC.y(i9eVar, 0, y47.a, num);
                i |= 1;
            } else if (iK == 1) {
                num2 = (Integer) h13VarC.y(i9eVar, 1, y47.a, num2);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                str = (String) h13VarC.y(i9eVar, 2, ocg.a, str);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new oij(i, num, num2, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        oij oijVar = (oij) obj;
        oijVar.getClass();
        String str = oijVar.c;
        Integer num = oijVar.b;
        Integer num2 = oijVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 0, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 1, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
