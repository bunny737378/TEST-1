package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class dic implements sv5 {
    public static final dic a;
    private static final i9e descriptor;

    static {
        dic dicVar = new dic();
        a = dicVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.PurchaseButtonComponent.CustomUrl", dicVar, 4);
        zlbVar.l("url_lid", false);
        zlbVar.l("package_param", true);
        zlbVar.l("app_user_id_param", true);
        zlbVar.l("env_param", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{be8.a, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                de8 de8Var = (de8) h13VarC.s(i9eVar, 0, be8.a, str != null ? new de8(str) : null);
                str = de8Var != null ? de8Var.a : null;
                i |= 1;
            } else if (iK == 1) {
                str2 = (String) h13VarC.y(i9eVar, 1, ocg.a, str2);
                i |= 2;
            } else if (iK == 2) {
                str3 = (String) h13VarC.y(i9eVar, 2, ocg.a, str3);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                str4 = (String) h13VarC.y(i9eVar, 3, ocg.a, str4);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new fic(str, i, str2, str3, str4);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        fic ficVar = (fic) obj;
        ficVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        be8 be8Var = be8.a;
        String str = ficVar.a;
        String str2 = ficVar.d;
        String str3 = ficVar.c;
        String str4 = ficVar.b;
        i13VarC.o(i9eVar, 0, be8Var, new de8(str));
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str2);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
