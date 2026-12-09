package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rt7 implements sv5 {
    public static final rt7 a;
    private static final i9e descriptor;

    static {
        rt7 rt7Var = new rt7();
        a = rt7Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.ui.navigation.LikedListsKey", rt7Var, 2);
        zlbVar.l("userSlug", false);
        zlbVar.l("displayName", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String strO = null;
        String str = null;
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
                str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new tt7(i, strO, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        tt7 tt7Var = (tt7) obj;
        tt7Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = tt7Var.a;
        String str2 = tt7Var.b;
        i13VarC.w(i9eVar, 0, str);
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str2);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
