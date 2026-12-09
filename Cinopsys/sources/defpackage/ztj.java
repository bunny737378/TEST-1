package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ztj implements sv5 {
    public static final ztj a;
    private static final i9e descriptor;

    static {
        ztj ztjVar = new ztj();
        a = ztjVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrPerson", ztjVar, 11);
        zlbVar.l("id", true);
        zlbVar.l("ids", true);
        zlbVar.l("name", true);
        zlbVar.l("biography", true);
        zlbVar.l("birthday", true);
        zlbVar.l("deathday", true);
        zlbVar.l("place_of_birth", true);
        zlbVar.l("known_for_department", true);
        zlbVar.l("profile_path", true);
        zlbVar.l("homepage", true);
        zlbVar.l("gender", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C(hg8.a);
        id7 id7VarC2 = rn3.C(tkj.a);
        ocg ocgVar = ocg.a;
        return new id7[]{id7VarC, id7VarC2, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(y47.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Integer num = null;
        String str = null;
        boolean z = true;
        String str2 = null;
        int i = 0;
        Long l = null;
        vkj vkjVar = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    l = (Long) h13VarC.y(i9eVar, 0, hg8.a, l);
                    i |= 1;
                    break;
                case 1:
                    vkjVar = (vkj) h13VarC.y(i9eVar, 1, tkj.a, vkjVar);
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
                    str7 = (String) h13VarC.y(i9eVar, 6, ocg.a, str7);
                    i |= 64;
                    break;
                case 7:
                    str8 = (String) h13VarC.y(i9eVar, 7, ocg.a, str8);
                    i |= 128;
                    break;
                case 8:
                    str2 = (String) h13VarC.y(i9eVar, 8, ocg.a, str2);
                    i |= 256;
                    break;
                case 9:
                    str = (String) h13VarC.y(i9eVar, 9, ocg.a, str);
                    i |= 512;
                    break;
                case 10:
                    num = (Integer) h13VarC.y(i9eVar, 10, y47.a, num);
                    i |= 1024;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
            z = z;
        }
        h13VarC.a(i9eVar);
        return new buj(i, l, vkjVar, str3, str4, str5, str6, str7, str8, str2, str, num);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        buj bujVar = (buj) obj;
        bujVar.getClass();
        Integer num = bujVar.k;
        String str = bujVar.j;
        String str2 = bujVar.i;
        String str3 = bujVar.h;
        String str4 = bujVar.g;
        String str5 = bujVar.f;
        String str6 = bujVar.e;
        String str7 = bujVar.d;
        String str8 = bujVar.c;
        vkj vkjVar = bujVar.b;
        Long l = bujVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 0, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || vkjVar != null) {
            i13VarC.z(i9eVar, 1, tkj.a, vkjVar);
        }
        if (i13VarC.f(i9eVar) || str8 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str8);
        }
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str7);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 6, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 7, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 8, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 9, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 10, y47.a, num);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
