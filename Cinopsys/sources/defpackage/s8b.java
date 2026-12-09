package defpackage;

import java.net.URL;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s8b implements sv5 {
    public static final s8b a;
    private static final i9e descriptor;

    static {
        s8b s8bVar = new s8b();
        a = s8bVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.PaywallData.Configuration", s8bVar, 13);
        zlbVar.l("packages", true);
        zlbVar.l("default_package", true);
        zlbVar.l("images_webp", true);
        zlbVar.l("images", true);
        zlbVar.l("images_by_tier", true);
        zlbVar.l("blurred_background_image", true);
        zlbVar.l("display_restore_purchases", true);
        zlbVar.l("tos_url", true);
        zlbVar.l("privacy_url", true);
        zlbVar.l("colors", false);
        zlbVar.l("colors_by_tier", true);
        zlbVar.l("tiers", true);
        zlbVar.l("default_tier", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = g9b.n;
        ocg ocgVar = ocg.a;
        a9b a9bVar = a9b.a;
        al1 al1Var = al1.a;
        xra xraVar = xra.a;
        return new id7[]{zj7VarArr[0].getValue(), rn3.C(ocgVar), rn3.C(a9bVar), rn3.C(a9bVar), rn3.C((id7) zj7VarArr[4].getValue()), al1Var, al1Var, rn3.C(xraVar), rn3.C(xraVar), t8b.a, rn3.C((id7) zj7VarArr[10].getValue()), rn3.C((id7) zj7VarArr[11].getValue()), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = g9b.n;
        List list = null;
        Map map = null;
        v8b v8bVar = null;
        URL url = null;
        String str = null;
        URL url2 = null;
        int i = 0;
        List list2 = null;
        String str2 = null;
        c9b c9bVar = null;
        c9b c9bVar2 = null;
        Map map2 = null;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = true;
        while (z3) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z2 = z2;
                    z3 = false;
                    z2 = z2;
                    break;
                case 0:
                    list2 = (List) h13VarC.s(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list2);
                    i |= 1;
                    z = z;
                    z2 = z2;
                    break;
                case 1:
                    str2 = (String) h13VarC.y(i9eVar, 1, ocg.a, str2);
                    i |= 2;
                    z = z;
                    z2 = z2;
                    break;
                case 2:
                    c9bVar = (c9b) h13VarC.y(i9eVar, 2, a9b.a, c9bVar);
                    i |= 4;
                    z = z;
                    z2 = z2;
                    break;
                case 3:
                    c9bVar2 = (c9b) h13VarC.y(i9eVar, 3, a9b.a, c9bVar2);
                    i |= 8;
                    z = z;
                    z2 = z2;
                    break;
                case 4:
                    map2 = (Map) h13VarC.y(i9eVar, 4, (id7) zj7VarArr[4].getValue(), map2);
                    i |= 16;
                    z = z;
                    z2 = z2;
                    break;
                case 5:
                    z = h13VarC.z(i9eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    z2 = h13VarC.z(i9eVar, 6);
                    i |= 64;
                    z = z;
                    break;
                case 7:
                    url2 = (URL) h13VarC.y(i9eVar, 7, xra.a, url2);
                    i |= 128;
                    z = z;
                    z2 = z2;
                    break;
                case 8:
                    url = (URL) h13VarC.y(i9eVar, 8, xra.a, url);
                    i |= 256;
                    z = z;
                    z2 = z2;
                    break;
                case 9:
                    v8bVar = (v8b) h13VarC.s(i9eVar, 9, t8b.a, v8bVar);
                    i |= 512;
                    z = z;
                    z2 = z2;
                    break;
                case 10:
                    map = (Map) h13VarC.y(i9eVar, 10, (id7) zj7VarArr[10].getValue(), map);
                    i |= 1024;
                    z = z;
                    z2 = z2;
                    break;
                case 11:
                    list = (List) h13VarC.y(i9eVar, 11, (id7) zj7VarArr[11].getValue(), list);
                    i |= 2048;
                    z = z;
                    z2 = z2;
                    break;
                case 12:
                    str = (String) h13VarC.y(i9eVar, 12, ocg.a, str);
                    i |= 4096;
                    z = z;
                    z2 = z2;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new g9b(i, list2, str2, c9bVar, c9bVar2, map2, z, z2, url2, url, v8bVar, map, list, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        g9b g9bVar = (g9b) obj;
        g9bVar.getClass();
        URL url = g9bVar.i;
        URL url2 = g9bVar.h;
        boolean z = g9bVar.g;
        boolean z2 = g9bVar.f;
        Map map = g9bVar.e;
        c9b c9bVar = g9bVar.d;
        c9b c9bVar2 = g9bVar.c;
        String str = g9bVar.b;
        List list = g9bVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = g9b.n;
        if (i13VarC.f(i9eVar) || !e77.i(list, mp4.q)) {
            i13VarC.o(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || c9bVar2 != null) {
            i13VarC.z(i9eVar, 2, a9b.a, c9bVar2);
        }
        if (i13VarC.f(i9eVar) || c9bVar != null) {
            i13VarC.z(i9eVar, 3, a9b.a, c9bVar);
        }
        if (i13VarC.f(i9eVar) || map != null) {
            i13VarC.z(i9eVar, 4, (id7) zj7VarArr[4].getValue(), map);
        }
        if (i13VarC.f(i9eVar) || z2) {
            i13VarC.n(i9eVar, 5, z2);
        }
        if (i13VarC.f(i9eVar) || !z) {
            i13VarC.n(i9eVar, 6, z);
        }
        if (i13VarC.f(i9eVar) || url2 != null) {
            i13VarC.z(i9eVar, 7, xra.a, url2);
        }
        if (i13VarC.f(i9eVar) || url != null) {
            i13VarC.z(i9eVar, 8, xra.a, url);
        }
        t8b t8bVar = t8b.a;
        v8b v8bVar = g9bVar.j;
        String str2 = g9bVar.m;
        List list2 = g9bVar.l;
        Map map2 = g9bVar.k;
        i13VarC.o(i9eVar, 9, t8bVar, v8bVar);
        if (i13VarC.f(i9eVar) || map2 != null) {
            i13VarC.z(i9eVar, 10, (id7) zj7VarArr[10].getValue(), map2);
        }
        if (i13VarC.f(i9eVar) || list2 != null) {
            i13VarC.z(i9eVar, 11, (id7) zj7VarArr[11].getValue(), list2);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 12, ocg.a, str2);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
