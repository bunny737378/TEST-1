package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gf9 implements sv5 {
    public static final gf9 a;
    private static final i9e descriptor;

    static {
        gf9 gf9Var = new gf9();
        a = gf9Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.data.content.model.MediaPerson", gf9Var, 6);
        zlbVar.l("id", false);
        zlbVar.l("name", false);
        zlbVar.l("character", true);
        zlbVar.l("avatarUrl", true);
        zlbVar.l("job", true);
        zlbVar.l("tmdbId", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, ocgVar, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(y47.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String strO = null;
        String strO2 = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        Integer num = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strO = h13VarC.o(i9eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    strO2 = h13VarC.o(i9eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    str = (String) h13VarC.y(i9eVar, 2, ocg.a, str);
                    i |= 4;
                    break;
                case 3:
                    str2 = (String) h13VarC.y(i9eVar, 3, ocg.a, str2);
                    i |= 8;
                    break;
                case 4:
                    str3 = (String) h13VarC.y(i9eVar, 4, ocg.a, str3);
                    i |= 16;
                    break;
                case 5:
                    num = (Integer) h13VarC.y(i9eVar, 5, y47.a, num);
                    i |= 32;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new if9(i, strO, strO2, str, str2, str3, num);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        if9 if9Var = (if9) obj;
        if9Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = if9Var.a;
        Integer num = if9Var.f;
        String str2 = if9Var.e;
        String str3 = if9Var.d;
        String str4 = if9Var.c;
        i13VarC.w(i9eVar, 0, str);
        i13VarC.w(i9eVar, 1, if9Var.b);
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 5, y47.a, num);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
