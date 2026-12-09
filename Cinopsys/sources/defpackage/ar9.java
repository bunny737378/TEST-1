package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ar9 implements sv5 {
    public static final ar9 a;
    private static final i9e descriptor;

    static {
        ar9 ar9Var = new ar9();
        a = ar9Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.moderation.ModerationReportAuthor", ar9Var, 4);
        zlbVar.l("username", true);
        zlbVar.l("name", true);
        zlbVar.l("slug", true);
        zlbVar.l("profileUrl", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar)};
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
                str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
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
        return new cr9(str, i, str2, str3, str4);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        cr9 cr9Var = (cr9) obj;
        cr9Var.getClass();
        String str = cr9Var.d;
        String str2 = cr9Var.c;
        String str3 = cr9Var.b;
        String str4 = cr9Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
