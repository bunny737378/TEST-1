package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sbf implements sv5 {
    public static final sbf a;
    private static final i9e descriptor;

    static {
        sbf sbfVar = new sbf();
        a = sbfVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.SimklListItemRatings", sbfVar, 1);
        zlbVar.l("simkl", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(bcf.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        dcf dcfVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    qp3.d(iK);
                    return null;
                }
                dcfVar = (dcf) h13VarC.y(i9eVar, 0, bcf.a, dcfVar);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new ubf(i, dcfVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ubf ubfVar = (ubf) obj;
        ubfVar.getClass();
        dcf dcfVar = ubfVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || dcfVar != null) {
            i13VarC.z(i9eVar, 0, bcf.a, dcfVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
