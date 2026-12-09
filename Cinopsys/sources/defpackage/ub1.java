package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ub1 implements sv5 {
    public static final ub1 a;
    private static final i9e descriptor;

    static {
        ub1 ub1Var = new ub1();
        a = ub1Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.data.remote.config.BannerConfig", ub1Var, 9);
        zlbVar.l("enabled", true);
        zlbVar.l("id", true);
        zlbVar.l("url", true);
        zlbVar.l("icon", true);
        zlbVar.l("background_color", true);
        zlbVar.l("background_alpha", true);
        zlbVar.l("title", true);
        zlbVar.l("subtitle", true);
        zlbVar.l("dismissible", true);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = wb1.j;
        al1 al1Var = al1.a;
        ocg ocgVar = ocg.a;
        return new id7[]{al1Var, ocgVar, ocgVar, ocgVar, ocgVar, mg5.a, zj7VarArr[6].getValue(), zj7VarArr[7].getValue(), al1Var};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = wb1.j;
        Object obj = null;
        Map map = null;
        String strO = null;
        String strO2 = null;
        String strO3 = null;
        String strO4 = null;
        Map map2 = null;
        float fJ = 0.0f;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = true;
        while (z3) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z3 = false;
                    continue;
                case 0:
                    z = h13VarC.z(i9eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    strO = h13VarC.o(i9eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    strO2 = h13VarC.o(i9eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    strO3 = h13VarC.o(i9eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    strO4 = h13VarC.o(i9eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    fJ = h13VarC.j(i9eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    map2 = (Map) h13VarC.s(i9eVar, 6, (id7) zj7VarArr[6].getValue(), map2);
                    i |= 64;
                    break;
                case 7:
                    map = (Map) h13VarC.s(i9eVar, 7, (id7) zj7VarArr[7].getValue(), map);
                    i |= 128;
                    break;
                case 8:
                    z2 = h13VarC.z(i9eVar, 8);
                    i |= 256;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new wb1(i, z, strO, strO2, strO3, strO4, fJ, map2, map, z2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        wb1 wb1Var = (wb1) obj;
        wb1Var.getClass();
        boolean z = wb1Var.i;
        Map map = wb1Var.h;
        Map map2 = wb1Var.g;
        float f = wb1Var.f;
        String str = wb1Var.e;
        String str2 = wb1Var.d;
        String str3 = wb1Var.c;
        String str4 = wb1Var.b;
        boolean z2 = wb1Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = wb1.j;
        if (i13VarC.f(i9eVar) || !z2) {
            i13VarC.n(i9eVar, 0, z2);
        }
        if (i13VarC.f(i9eVar) || !e77.i(str4, "kofi_support_30012026")) {
            i13VarC.w(i9eVar, 1, str4);
        }
        if (i13VarC.f(i9eVar) || !e77.i(str3, "https://ko-fi.com/cinopsys")) {
            i13VarC.w(i9eVar, 2, str3);
        }
        if (i13VarC.f(i9eVar) || !e77.i(str2, "☕")) {
            i13VarC.w(i9eVar, 3, str2);
        }
        if (i13VarC.f(i9eVar) || !e77.i(str, "#29ABE0")) {
            i13VarC.w(i9eVar, 4, str);
        }
        if (i13VarC.f(i9eVar) || Float.compare(f, 0.15f) != 0) {
            i13VarC.E(i9eVar, 5, f);
        }
        boolean zF = i13VarC.f(i9eVar);
        np4 np4Var = np4.q;
        if (zF || !e77.i(map2, np4Var)) {
            i13VarC.o(i9eVar, 6, (id7) zj7VarArr[6].getValue(), map2);
        }
        if (i13VarC.f(i9eVar) || !e77.i(map, np4Var)) {
            i13VarC.o(i9eVar, 7, (id7) zj7VarArr[7].getValue(), map);
        }
        if (i13VarC.f(i9eVar) || z) {
            i13VarC.n(i9eVar, 8, z);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
