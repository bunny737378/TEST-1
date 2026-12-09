package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jh implements sv5 {
    public static final jh a;
    private static final i9e descriptor;

    static {
        jh jhVar = new jh();
        a = jhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.ui.navigation.AddFromListsKey", jhVar, 2);
        zlbVar.l("listLocalId", true);
        zlbVar.l("sharedListId", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{rn3.C(ocgVar), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        String str2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                str2 = (String) h13VarC.y(i9eVar, 1, ocg.a, str2);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new lh(i, str, str2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        lh lhVar = (lh) obj;
        lhVar.getClass();
        String str = lhVar.b;
        String str2 = lhVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str2);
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
