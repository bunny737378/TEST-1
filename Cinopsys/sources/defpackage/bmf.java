package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bmf implements sv5 {
    public static final bmf a;
    private static final i9e descriptor;

    static {
        bmf bmfVar = new bmf();
        a = bmfVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.SimklRevokeRequest", bmfVar, 2);
        zlbVar.l("client_id", false);
        zlbVar.l("token", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, ocgVar};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String strO = null;
        String strO2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                strO = h13VarC.o(i9eVar, 0);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                strO2 = h13VarC.o(i9eVar, 1);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new dmf(i, strO, strO2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        dmf dmfVar = (dmf) obj;
        dmfVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.w(i9eVar, 0, dmfVar.a);
        i13VarC.w(i9eVar, 1, dmfVar.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
