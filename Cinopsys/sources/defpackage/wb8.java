package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wb8 implements sv5 {
    public static final wb8 a;
    private static final i9e descriptor;

    static {
        wb8 wb8Var = new wb8();
        a = wb8Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.database.backup.LocalProfileBackup", wb8Var, 7);
        zlbVar.l("name", true);
        zlbVar.l("avatarBase64", true);
        zlbVar.l("avatarExtension", true);
        zlbVar.l("username", true);
        zlbVar.l("bio", true);
        zlbVar.l("avatarRecipe", true);
        zlbVar.l("serviceAvatars", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = yb8.h;
        ocg ocgVar = ocg.a;
        return new id7[]{rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C((id7) zj7VarArr[6].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = yb8.h;
        Object obj = null;
        boolean z = true;
        int i = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        List list = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                    i |= 1;
                    break;
                case 1:
                    str2 = (String) h13VarC.y(i9eVar, 1, ocg.a, str2);
                    i |= 2;
                    break;
                case 2:
                    str3 = (String) h13VarC.y(i9eVar, 2, ocg.a, str3);
                    i |= 4;
                    break;
                case 3:
                    str4 = (String) h13VarC.y(i9eVar, 3, ocg.a, str4);
                    i |= 8;
                    break;
                case 4:
                    str5 = (String) h13VarC.y(i9eVar, 4, ocg.a, str5);
                    i |= 16;
                    break;
                case 5:
                    str6 = (String) h13VarC.y(i9eVar, 5, ocg.a, str6);
                    i |= 32;
                    break;
                case 6:
                    list = (List) h13VarC.y(i9eVar, 6, (id7) zj7VarArr[6].getValue(), list);
                    i |= 64;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new yb8(i, str, str2, str3, str4, str5, str6, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        yb8 yb8Var = (yb8) obj;
        yb8Var.getClass();
        List list = yb8Var.g;
        String str = yb8Var.f;
        String str2 = yb8Var.e;
        String str3 = yb8Var.d;
        String str4 = yb8Var.c;
        String str5 = yb8Var.b;
        String str6 = yb8Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = yb8.h;
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 6, (id7) zj7VarArr[6].getValue(), list);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
