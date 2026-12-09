package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k04 implements sv5 {
    public static final k04 a;
    private static final i9e descriptor;

    static {
        k04 k04Var = new k04();
        a = k04Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.database.entity.DeleteListPayload", k04Var, 3);
        zlbVar.l("localId", false);
        zlbVar.l("backendId", false);
        zlbVar.l("slug", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, ocgVar, ocgVar};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String strO = null;
        String strO2 = null;
        String strO3 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                strO = h13VarC.o(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                strO2 = h13VarC.o(i9eVar, 1);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                strO3 = h13VarC.o(i9eVar, 2);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new m04(i, strO, strO2, strO3);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        m04 m04Var = (m04) obj;
        m04Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.w(i9eVar, 0, m04Var.a);
        i13VarC.w(i9eVar, 1, m04Var.b);
        i13VarC.w(i9eVar, 2, m04Var.c);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
