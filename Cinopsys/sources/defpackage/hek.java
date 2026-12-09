package defpackage;

import java.net.URL;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hek implements sv5 {
    public static final hek a;
    private static final i9e descriptor;

    static {
        hek hekVar = new hek();
        a = hekVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.common.workflows.WorkflowScreen", hekVar, 15);
        zlbVar.l("name", true);
        zlbVar.l("template_name", false);
        zlbVar.l("revision", true);
        zlbVar.l("asset_base_url", false);
        zlbVar.l("components_config", false);
        zlbVar.l("components_localizations", false);
        zlbVar.l("default_locale", true);
        zlbVar.l("config", true);
        zlbVar.l("offering_identifier", true);
        zlbVar.l("zero_decimal_place_countries", true);
        zlbVar.l("exit_offers", true);
        zlbVar.l("play_store_product_change_mode", true);
        zlbVar.l("automatically_scale_font_size", true);
        zlbVar.l("state_declarations", true);
        zlbVar.l("components_video_localizations", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = jek.p;
        ocg ocgVar = ocg.a;
        return new id7[]{rn3.C(ocgVar), ocgVar, y47.a, qli.a, uy2.a, zj7VarArr[5].getValue(), lx3.a, sb7.a, rn3.C(ocgVar), h46.a, rn3.C(e15.a), rn3.C(atb.c), al1.a, rn3.C(k5g.a), fe8.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = jek.p;
        Map map = null;
        Map map2 = null;
        zsb zsbVar = null;
        g15 g15Var = null;
        boolean z = true;
        pb7 pb7Var = null;
        int i = 0;
        String str = null;
        String str2 = null;
        List list = null;
        URL url = null;
        wy2 wy2Var = null;
        Map map3 = null;
        String str3 = null;
        String strO = null;
        int iT = 0;
        boolean z2 = false;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    map = map;
                    break;
                case 0:
                    str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                    i |= 1;
                    z = z;
                    map = map;
                    break;
                case 1:
                    strO = h13VarC.o(i9eVar, 1);
                    i |= 2;
                    z = z;
                    break;
                case 2:
                    iT = h13VarC.t(i9eVar, 2);
                    i |= 4;
                    z = z;
                    break;
                case 3:
                    url = (URL) h13VarC.s(i9eVar, 3, qli.a, url);
                    i |= 8;
                    z = z;
                    str = str;
                    break;
                case 4:
                    wy2Var = (wy2) h13VarC.s(i9eVar, 4, uy2.a, wy2Var);
                    i |= 16;
                    z = z;
                    str = str;
                    break;
                case 5:
                    map3 = (Map) h13VarC.s(i9eVar, 5, (id7) zj7VarArr[5].getValue(), map3);
                    i |= 32;
                    z = z;
                    str = str;
                    break;
                case 6:
                    od8 od8Var = (od8) h13VarC.s(i9eVar, 6, lx3.a, str3 != null ? new od8(str3) : null);
                    str3 = od8Var != null ? od8Var.a : null;
                    i |= 64;
                    z = z;
                    str = str;
                    break;
                case 7:
                    pb7Var = (pb7) h13VarC.s(i9eVar, 7, sb7.a, pb7Var);
                    i |= 128;
                    z = z;
                    str = str;
                    break;
                case 8:
                    str2 = (String) h13VarC.y(i9eVar, 8, ocg.a, str2);
                    i |= 256;
                    z = z;
                    str = str;
                    break;
                case 9:
                    list = (List) h13VarC.s(i9eVar, 9, h46.a, list);
                    i |= 512;
                    z = z;
                    str = str;
                    break;
                case 10:
                    g15Var = (g15) h13VarC.y(i9eVar, 10, e15.a, g15Var);
                    i |= 1024;
                    z = z;
                    str = str;
                    break;
                case 11:
                    zsbVar = (zsb) h13VarC.y(i9eVar, 11, atb.c, zsbVar);
                    i |= 2048;
                    z = z;
                    str = str;
                    break;
                case 12:
                    z2 = h13VarC.z(i9eVar, 12);
                    i |= 4096;
                    z = z;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    map2 = (Map) h13VarC.y(i9eVar, 13, k5g.a, map2);
                    i |= 8192;
                    z = z;
                    str = str;
                    break;
                case 14:
                    map = (Map) h13VarC.s(i9eVar, 14, fe8.a, map);
                    i |= 16384;
                    z = z;
                    str = str;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new jek(i, str, strO, iT, url, wy2Var, map3, str3, pb7Var, str2, list, g15Var, zsbVar, z2, map2, map);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0075  */
    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        jek jekVar = (jek) obj;
        jekVar.getClass();
        Map map = jekVar.o;
        String str = jekVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = jek.p;
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str);
        }
        String str2 = jekVar.b;
        Map map2 = jekVar.n;
        boolean z = jekVar.m;
        zsb zsbVar = jekVar.l;
        g15 g15Var = jekVar.k;
        List list = jekVar.j;
        String str3 = jekVar.i;
        pb7 pb7Var = jekVar.h;
        String str4 = jekVar.g;
        int i = jekVar.c;
        i13VarC.w(i9eVar, 1, str2);
        if (i13VarC.f(i9eVar) || i != 0) {
            i13VarC.v(2, i, i9eVar);
        }
        i13VarC.o(i9eVar, 3, qli.a, jekVar.d);
        i13VarC.o(i9eVar, 4, uy2.a, jekVar.e);
        i13VarC.o(i9eVar, 5, (id7) zj7VarArr[5].getValue(), jekVar.f);
        if (i13VarC.f(i9eVar)) {
            i13VarC.o(i9eVar, 6, lx3.a, new od8(str4));
        } else {
            lx3 lx3Var = lx3.a;
            if (!e77.i(str4, "en")) {
                i13VarC.o(i9eVar, 6, lx3.a, new od8(str4));
            }
        }
        boolean zF = i13VarC.f(i9eVar);
        np4 np4Var = np4.q;
        if (zF || !e77.i(pb7Var, new pb7(np4Var))) {
            i13VarC.o(i9eVar, 7, sb7.a, pb7Var);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 8, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || !e77.i(list, mp4.q)) {
            i13VarC.o(i9eVar, 9, h46.a, list);
        }
        if (i13VarC.f(i9eVar) || g15Var != null) {
            i13VarC.z(i9eVar, 10, e15.a, g15Var);
        }
        if (i13VarC.f(i9eVar) || zsbVar != null) {
            i13VarC.z(i9eVar, 11, atb.c, zsbVar);
        }
        if (i13VarC.f(i9eVar) || !z) {
            i13VarC.n(i9eVar, 12, z);
        }
        if (i13VarC.f(i9eVar) || map2 != null) {
            i13VarC.z(i9eVar, 13, k5g.a, map2);
        }
        if (i13VarC.f(i9eVar) || !e77.i(map, np4Var)) {
            i13VarC.o(i9eVar, 14, fe8.a, map);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
