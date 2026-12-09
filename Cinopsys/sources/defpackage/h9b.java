package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h9b implements sv5 {
    public static final h9b a;
    private static final i9e descriptor;

    static {
        h9b h9bVar = new h9b();
        a = h9bVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.PaywallData.LocalizedConfiguration", h9bVar, 12);
        zlbVar.l("title", false);
        zlbVar.l("subtitle", true);
        zlbVar.l("call_to_action", false);
        zlbVar.l("call_to_action_with_intro_offer", true);
        zlbVar.l("call_to_action_with_multiple_intro_offers", true);
        zlbVar.l("offer_details", true);
        zlbVar.l("offer_details_with_intro_offer", true);
        zlbVar.l("offer_details_with_multiple_intro_offers", true);
        zlbVar.l("offer_name", true);
        zlbVar.l("features", true);
        zlbVar.l("tier_name", true);
        zlbVar.l("offer_overrides", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = p9b.m;
        ocg ocgVar = ocg.a;
        vp4 vp4Var = vp4.a;
        return new id7[]{ocgVar, rn3.C(vp4Var), ocgVar, rn3.C(vp4Var), rn3.C(vp4Var), rn3.C(vp4Var), rn3.C(vp4Var), rn3.C(vp4Var), rn3.C(vp4Var), zj7VarArr[9].getValue(), rn3.C(vp4Var), zj7VarArr[11].getValue()};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = p9b.m;
        Map map = null;
        String str = null;
        List list = null;
        String str2 = null;
        boolean z = true;
        String str3 = null;
        int i = 0;
        String strO = null;
        String str4 = null;
        String strO2 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    i |= 1;
                    strO = h13VarC.o(i9eVar, 0);
                    z = z;
                    break;
                case 1:
                    str4 = (String) h13VarC.y(i9eVar, 1, vp4.a, str4);
                    i |= 2;
                    z = z;
                    strO = strO;
                    break;
                case 2:
                    strO2 = h13VarC.o(i9eVar, 2);
                    i |= 4;
                    z = z;
                    break;
                case 3:
                    str5 = (String) h13VarC.y(i9eVar, 3, vp4.a, str5);
                    i |= 8;
                    z = z;
                    strO = strO;
                    break;
                case 4:
                    str6 = (String) h13VarC.y(i9eVar, 4, vp4.a, str6);
                    i |= 16;
                    z = z;
                    strO = strO;
                    break;
                case 5:
                    str7 = (String) h13VarC.y(i9eVar, 5, vp4.a, str7);
                    i |= 32;
                    z = z;
                    strO = strO;
                    break;
                case 6:
                    str8 = (String) h13VarC.y(i9eVar, 6, vp4.a, str8);
                    i |= 64;
                    z = z;
                    strO = strO;
                    break;
                case 7:
                    str3 = (String) h13VarC.y(i9eVar, 7, vp4.a, str3);
                    i |= 128;
                    z = z;
                    strO = strO;
                    break;
                case 8:
                    str2 = (String) h13VarC.y(i9eVar, 8, vp4.a, str2);
                    i |= 256;
                    z = z;
                    strO = strO;
                    break;
                case 9:
                    list = (List) h13VarC.s(i9eVar, 9, (id7) zj7VarArr[9].getValue(), list);
                    i |= 512;
                    z = z;
                    strO = strO;
                    break;
                case 10:
                    str = (String) h13VarC.y(i9eVar, 10, vp4.a, str);
                    i |= 1024;
                    z = z;
                    strO = strO;
                    break;
                case 11:
                    map = (Map) h13VarC.s(i9eVar, 11, (id7) zj7VarArr[11].getValue(), map);
                    i |= 2048;
                    z = z;
                    strO = strO;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new p9b(i, strO, str4, strO2, str5, str6, str7, str8, str3, str2, list, str, map);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        p9b p9bVar = (p9b) obj;
        p9bVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = p9b.m;
        String str = p9bVar.a;
        Map map = p9bVar.l;
        String str2 = p9bVar.k;
        List list = p9bVar.j;
        String str3 = p9bVar.i;
        String str4 = p9bVar.h;
        String str5 = p9bVar.g;
        String str6 = p9bVar.f;
        String str7 = p9bVar.e;
        String str8 = p9bVar.d;
        String str9 = p9bVar.b;
        i13VarC.w(i9eVar, 0, str);
        if (i13VarC.f(i9eVar) || str9 != null) {
            i13VarC.z(i9eVar, 1, vp4.a, str9);
        }
        i13VarC.w(i9eVar, 2, p9bVar.c);
        if (i13VarC.f(i9eVar) || str8 != null) {
            i13VarC.z(i9eVar, 3, vp4.a, str8);
        }
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 4, vp4.a, str7);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 5, vp4.a, str6);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 6, vp4.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 7, vp4.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 8, vp4.a, str3);
        }
        if (i13VarC.f(i9eVar) || !e77.i(list, mp4.q)) {
            i13VarC.o(i9eVar, 9, (id7) zj7VarArr[9].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 10, vp4.a, str2);
        }
        if (i13VarC.f(i9eVar) || !e77.i(map, np4.q)) {
            i13VarC.o(i9eVar, 11, (id7) zj7VarArr[11].getValue(), map);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
