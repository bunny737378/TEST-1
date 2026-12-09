package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f3i implements sv5 {
    public static final f3i a;
    private static final i9e descriptor;

    static {
        f3i f3iVar = new f3i();
        a = f3iVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktPerson", f3iVar, 12);
        zlbVar.l("name", false);
        zlbVar.l("ids", false);
        zlbVar.l("biography", true);
        zlbVar.l("birthday", true);
        zlbVar.l("death", true);
        zlbVar.l("birthplace", true);
        zlbVar.l("homepage", true);
        zlbVar.l("gender", true);
        zlbVar.l("known_for_department", true);
        zlbVar.l("updated_at", true);
        zlbVar.l("social_ids", true);
        zlbVar.l("images", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, wyh.a, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(aci.a), rn3.C(i3i.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        k3i k3iVar = null;
        cci cciVar = null;
        String str = null;
        boolean z = true;
        String str2 = null;
        int i = 0;
        String strO = null;
        yyh yyhVar = null;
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
                    i |= 1;
                    strO = h13VarC.o(i9eVar, 0);
                    z = z;
                    continue;
                case 1:
                    yyhVar = (yyh) h13VarC.s(i9eVar, 1, wyh.a, yyhVar);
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
                    cciVar = (cci) h13VarC.y(i9eVar, 10, aci.a, cciVar);
                    i |= 1024;
                    break;
                case 11:
                    k3iVar = (k3i) h13VarC.y(i9eVar, 11, i3i.a, k3iVar);
                    i |= 2048;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
            z = z;
            strO = strO;
        }
        h13VarC.a(i9eVar);
        return new h3i(i, strO, yyhVar, str3, str4, str5, str6, str7, str8, str2, str, cciVar, k3iVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        h3i h3iVar = (h3i) obj;
        h3iVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = h3iVar.a;
        k3i k3iVar = h3iVar.l;
        cci cciVar = h3iVar.k;
        String str2 = h3iVar.j;
        String str3 = h3iVar.i;
        String str4 = h3iVar.h;
        String str5 = h3iVar.g;
        String str6 = h3iVar.f;
        String str7 = h3iVar.e;
        String str8 = h3iVar.d;
        String str9 = h3iVar.c;
        i13VarC.w(i9eVar, 0, str);
        i13VarC.o(i9eVar, 1, wyh.a, h3iVar.b);
        if (i13VarC.f(i9eVar) || str9 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str9);
        }
        if (i13VarC.f(i9eVar) || str8 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str8);
        }
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str7);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 6, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 7, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 8, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 9, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || cciVar != null) {
            i13VarC.z(i9eVar, 10, aci.a, cciVar);
        }
        if (i13VarC.f(i9eVar) || k3iVar != null) {
            i13VarC.z(i9eVar, 11, i3i.a, k3iVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
