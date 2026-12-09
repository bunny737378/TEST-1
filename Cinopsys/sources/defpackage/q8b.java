package defpackage;

import java.net.URL;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q8b implements sv5 {
    public static final q8b a;
    private static final i9e descriptor;

    static {
        q8b q8bVar = new q8b();
        a = q8bVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.PaywallData", q8bVar, 9);
        zlbVar.l("id", true);
        zlbVar.l("template_name", false);
        zlbVar.l("config", false);
        zlbVar.l("asset_base_url", false);
        zlbVar.l("revision", true);
        zlbVar.l("localized_strings", false);
        zlbVar.l("localized_strings_by_tier", true);
        zlbVar.l("zero_decimal_place_countries", true);
        zlbVar.l("default_locale", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = q9b.j;
        ocg ocgVar = ocg.a;
        return new id7[]{rn3.C(ocgVar), ocgVar, s8b.a, qli.a, y47.a, zj7VarArr[5].getValue(), zj7VarArr[6].getValue(), h46.a, rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = q9b.j;
        String str = null;
        boolean z = true;
        List list = null;
        int i = 0;
        String str2 = null;
        String strO = null;
        g9b g9bVar = null;
        URL url = null;
        int iT = 0;
        Map map = null;
        Map map2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str2 = (String) h13VarC.y(i9eVar, 0, ocg.a, str2);
                    i |= 1;
                    break;
                case 1:
                    strO = h13VarC.o(i9eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    g9bVar = (g9b) h13VarC.s(i9eVar, 2, s8b.a, g9bVar);
                    i |= 4;
                    break;
                case 3:
                    url = (URL) h13VarC.s(i9eVar, 3, qli.a, url);
                    i |= 8;
                    break;
                case 4:
                    iT = h13VarC.t(i9eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    map = (Map) h13VarC.s(i9eVar, 5, (id7) zj7VarArr[5].getValue(), map);
                    i |= 32;
                    break;
                case 6:
                    map2 = (Map) h13VarC.s(i9eVar, 6, (id7) zj7VarArr[6].getValue(), map2);
                    i |= 64;
                    break;
                case 7:
                    list = (List) h13VarC.s(i9eVar, 7, h46.a, list);
                    i |= 128;
                    break;
                case 8:
                    str = (String) h13VarC.y(i9eVar, 8, ocg.a, str);
                    i |= 256;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new q9b(i, str2, strO, g9bVar, url, iT, map, map2, list, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        q9b q9bVar = (q9b) obj;
        q9bVar.getClass();
        String str = q9bVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = q9b.j;
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str);
        }
        String str2 = q9bVar.b;
        String str3 = q9bVar.i;
        List list = q9bVar.h;
        Map map = q9bVar.g;
        int i = q9bVar.e;
        i13VarC.w(i9eVar, 1, str2);
        i13VarC.o(i9eVar, 2, s8b.a, q9bVar.c);
        i13VarC.o(i9eVar, 3, qli.a, q9bVar.d);
        if (i13VarC.f(i9eVar) || i != 0) {
            i13VarC.v(4, i, i9eVar);
        }
        i13VarC.o(i9eVar, 5, (id7) zj7VarArr[5].getValue(), q9bVar.f);
        if (i13VarC.f(i9eVar) || !e77.i(map, np4.q)) {
            i13VarC.o(i9eVar, 6, (id7) zj7VarArr[6].getValue(), map);
        }
        if (i13VarC.f(i9eVar) || !e77.i(list, mp4.q)) {
            i13VarC.o(i9eVar, 7, h46.a, list);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 8, ocg.a, str3);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
