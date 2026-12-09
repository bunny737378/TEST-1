package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qjj implements sv5 {
    public static final qjj a;
    private static final i9e descriptor;

    static {
        qjj qjjVar = new qjj();
        a = qjjVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrFlag", qjjVar, 2);
        zlbVar.l("value", true);
        zlbVar.l("favorite_updated_at", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(al1.a), rn3.C(ocg.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        Boolean bool = null;
        String str = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                bool = (Boolean) h13VarC.y(i9eVar, 0, al1.a, bool);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new sjj(i, bool, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        sjj sjjVar = (sjj) obj;
        sjjVar.getClass();
        String str = sjjVar.b;
        Boolean bool = sjjVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 0, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
