package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class pzc implements sv5 {
    public static final pzc a;
    private static final i9e descriptor;

    static {
        pzc pzcVar = new pzc();
        a = pzcVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.common.ReceiptInfo", pzcVar, 14);
        zlbVar.l("productIDs", false);
        zlbVar.l("purchaseTime", true);
        zlbVar.l("presentedOfferingContext", true);
        zlbVar.l("price", true);
        zlbVar.l("formattedPrice", true);
        zlbVar.l("currency", true);
        zlbVar.l("period", true);
        zlbVar.l("pricingPhases", true);
        zlbVar.l("replacementMode", true);
        zlbVar.l("platformProductIds", true);
        zlbVar.l("sdkOriginated", true);
        zlbVar.l("storeUserID", true);
        zlbVar.l("marketplace", true);
        zlbVar.l("duration", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = rzc.o;
        ocg ocgVar = ocg.a;
        return new id7[]{zj7VarArr[0].getValue(), rn3.C(hg8.a), rn3.C(iqb.a), rn3.C(te4.a), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(dcb.a), rn3.C((id7) zj7VarArr[7].getValue()), rn3.C(m9d.a), zj7VarArr[9].getValue(), al1.a, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = rzc.o;
        String str = null;
        String str2 = null;
        List list = null;
        l9d l9dVar = null;
        String str3 = null;
        List list2 = null;
        int i = 0;
        List list3 = null;
        Long l = null;
        hqb hqbVar = null;
        Double d = null;
        String str4 = null;
        String str5 = null;
        xbb xbbVar = null;
        boolean z = true;
        boolean z2 = false;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    str2 = str2;
                    str = str;
                    break;
                case 0:
                    list3 = (List) h13VarC.s(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list3);
                    i |= 1;
                    str2 = str2;
                    str = str;
                    break;
                case 1:
                    str = str;
                    l = (Long) h13VarC.y(i9eVar, 1, hg8.a, l);
                    i |= 2;
                    list3 = list3;
                    str = str;
                    break;
                case 2:
                    hqbVar = (hqb) h13VarC.y(i9eVar, 2, iqb.a, hqbVar);
                    i |= 4;
                    list3 = list3;
                    l = l;
                    break;
                case 3:
                    d = (Double) h13VarC.y(i9eVar, 3, te4.a, d);
                    i |= 8;
                    list3 = list3;
                    l = l;
                    break;
                case 4:
                    str4 = (String) h13VarC.y(i9eVar, 4, ocg.a, str4);
                    i |= 16;
                    list3 = list3;
                    l = l;
                    break;
                case 5:
                    str5 = (String) h13VarC.y(i9eVar, 5, ocg.a, str5);
                    i |= 32;
                    list3 = list3;
                    l = l;
                    break;
                case 6:
                    xbbVar = (xbb) h13VarC.y(i9eVar, 6, dcb.a, xbbVar);
                    i |= 64;
                    list3 = list3;
                    l = l;
                    break;
                case 7:
                    list2 = (List) h13VarC.y(i9eVar, 7, (id7) zj7VarArr[7].getValue(), list2);
                    i |= 128;
                    list3 = list3;
                    l = l;
                    break;
                case 8:
                    l9dVar = (l9d) h13VarC.y(i9eVar, 8, m9d.a, l9dVar);
                    i |= 256;
                    list3 = list3;
                    l = l;
                    break;
                case 9:
                    list = (List) h13VarC.s(i9eVar, 9, (id7) zj7VarArr[9].getValue(), list);
                    i |= 512;
                    list3 = list3;
                    l = l;
                    break;
                case 10:
                    z2 = h13VarC.z(i9eVar, 10);
                    i |= 1024;
                    list3 = list3;
                    break;
                case 11:
                    str2 = (String) h13VarC.y(i9eVar, 11, ocg.a, str2);
                    i |= 2048;
                    list3 = list3;
                    l = l;
                    break;
                case 12:
                    str = (String) h13VarC.y(i9eVar, 12, ocg.a, str);
                    i |= 4096;
                    list3 = list3;
                    l = l;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    str3 = (String) h13VarC.y(i9eVar, 13, ocg.a, str3);
                    i |= 8192;
                    list3 = list3;
                    l = l;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        String str6 = str2;
        h13VarC.a(i9eVar);
        return new rzc(i, list3, l, hqbVar, d, str4, str5, xbbVar, list2, l9dVar, list, z2, str6, str, str3);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        String str;
        String str2;
        rzc rzcVar = (rzc) obj;
        rzcVar.getClass();
        String str3 = rzcVar.n;
        String str4 = rzcVar.m;
        String str5 = rzcVar.l;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = rzc.o;
        id7 id7Var = (id7) zj7VarArr[0].getValue();
        List list = rzcVar.a;
        boolean z = rzcVar.k;
        List list2 = rzcVar.j;
        l9d l9dVar = rzcVar.i;
        List list3 = rzcVar.h;
        String str6 = rzcVar.f;
        String str7 = rzcVar.e;
        Double d = rzcVar.d;
        hqb hqbVar = rzcVar.c;
        Long l = rzcVar.b;
        xbb xbbVar = rzcVar.g;
        i13VarC.o(i9eVar, 0, id7Var, list);
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 1, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || hqbVar != null) {
            i13VarC.z(i9eVar, 2, iqb.a, hqbVar);
        }
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 3, te4.a, d);
        }
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str7);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || xbbVar != null) {
            i13VarC.z(i9eVar, 6, dcb.a, xbbVar);
        }
        if (i13VarC.f(i9eVar) || list3 != null) {
            i13VarC.z(i9eVar, 7, (id7) zj7VarArr[7].getValue(), list3);
        }
        if (i13VarC.f(i9eVar) || l9dVar != null) {
            i13VarC.z(i9eVar, 8, m9d.a, l9dVar);
        }
        if (i13VarC.f(i9eVar) || !e77.i(list2, mp4.q)) {
            i13VarC.o(i9eVar, 9, (id7) zj7VarArr[9].getValue(), list2);
        }
        if (i13VarC.f(i9eVar) || z) {
            i13VarC.n(i9eVar, 10, z);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 11, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 12, ocg.a, str4);
        }
        if (!i13VarC.f(i9eVar)) {
            String str8 = null;
            if (xbbVar != null && (str2 = xbbVar.u) != null && str2.length() != 0) {
                str8 = str2;
            }
            str = str3;
            if (!e77.i(str, str8)) {
            }
            i13VarC.a(i9eVar);
        }
        str = str3;
        i13VarC.z(i9eVar, 13, ocg.a, str);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
