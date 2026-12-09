package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class et7 implements sv5 {
    public static final et7 a;
    private static final i9e descriptor;

    static {
        et7 et7Var = new et7();
        a = et7Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.database.backup.LikedListBackup", et7Var, 12);
        zlbVar.l("listBackendId", true);
        zlbVar.l("listTraktId", true);
        zlbVar.l("ownerSlug", false);
        zlbVar.l("ownerUsername", true);
        zlbVar.l("listName", false);
        zlbVar.l("listSlug", true);
        zlbVar.l("description", true);
        zlbVar.l("privacy", true);
        zlbVar.l("itemCount", false);
        zlbVar.l("likedAt", false);
        zlbVar.l("listUpdatedAt", true);
        zlbVar.l("posterUrls", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = gt7.m;
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        y47 y47Var = y47.a;
        return new id7[]{id7VarC, rn3.C(y47Var), ocgVar, rn3.C(ocgVar), ocgVar, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), y47Var, ocgVar, rn3.C(ocgVar), rn3.C((id7) zj7VarArr[11].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = gt7.m;
        List list = null;
        String str = null;
        boolean z = true;
        String str2 = null;
        int i = 0;
        String str3 = null;
        Integer num = null;
        String strO = null;
        String str4 = null;
        String strO2 = null;
        String str5 = null;
        String str6 = null;
        int iT = 0;
        String strO3 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    str3 = (String) h13VarC.y(i9eVar, 0, ocg.a, str3);
                    i |= 1;
                    break;
                case 1:
                    num = (Integer) h13VarC.y(i9eVar, 1, y47.a, num);
                    i |= 2;
                    break;
                case 2:
                    strO = h13VarC.o(i9eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    str4 = (String) h13VarC.y(i9eVar, 3, ocg.a, str4);
                    i |= 8;
                    break;
                case 4:
                    strO2 = h13VarC.o(i9eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    str5 = (String) h13VarC.y(i9eVar, 5, ocg.a, str5);
                    i |= 32;
                    break;
                case 6:
                    str6 = (String) h13VarC.y(i9eVar, 6, ocg.a, str6);
                    i |= 64;
                    break;
                case 7:
                    str2 = (String) h13VarC.y(i9eVar, 7, ocg.a, str2);
                    i |= 128;
                    break;
                case 8:
                    iT = h13VarC.t(i9eVar, 8);
                    i |= 256;
                    break;
                case 9:
                    strO3 = h13VarC.o(i9eVar, 9);
                    i |= 512;
                    break;
                case 10:
                    str = (String) h13VarC.y(i9eVar, 10, ocg.a, str);
                    i |= 1024;
                    break;
                case 11:
                    list = (List) h13VarC.y(i9eVar, 11, (id7) zj7VarArr[11].getValue(), list);
                    i |= 2048;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
            zj7VarArr = zj7VarArr;
        }
        h13VarC.a(i9eVar);
        return new gt7(i, str3, num, strO, str4, strO2, str5, str6, str2, iT, strO3, str, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        gt7 gt7Var = (gt7) obj;
        gt7Var.getClass();
        Integer num = gt7Var.b;
        String str = gt7Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = gt7.m;
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 1, y47.a, num);
        }
        String str2 = gt7Var.c;
        List list = gt7Var.l;
        String str3 = gt7Var.k;
        String str4 = gt7Var.h;
        String str5 = gt7Var.g;
        String str6 = gt7Var.f;
        String str7 = gt7Var.d;
        i13VarC.w(i9eVar, 2, str2);
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str7);
        }
        i13VarC.w(i9eVar, 4, gt7Var.e);
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 6, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 7, ocg.a, str4);
        }
        i13VarC.v(8, gt7Var.i, i9eVar);
        i13VarC.w(i9eVar, 9, gt7Var.j);
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 10, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 11, (id7) zj7VarArr[11].getValue(), list);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
