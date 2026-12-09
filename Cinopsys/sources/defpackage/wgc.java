package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class wgc implements sv5 {
    public static final wgc a;
    private static final i9e descriptor;

    static {
        wgc wgcVar = new wgc();
        a = wgcVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.common.workflows.PublishedWorkflow", wgcVar, 9);
        zlbVar.l("id", false);
        zlbVar.l("display_name", false);
        zlbVar.l("initial_step_id", false);
        zlbVar.l("initial_trigger", true);
        zlbVar.l("steps", false);
        zlbVar.l("screens", false);
        zlbVar.l("metadata", true);
        zlbVar.l("hash", true);
        zlbVar.l("single_step_fallback_id", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = ygc.j;
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, ocgVar, ocgVar, rn3.C(cfk.f), zj7VarArr[4].getValue(), zj7VarArr[5].getValue(), ub7.a, rn3.C(ocgVar), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = ygc.j;
        String str = null;
        boolean z = true;
        String str2 = null;
        int i = 0;
        String strO = null;
        String strO2 = null;
        String strO3 = null;
        bfk bfkVar = null;
        Map map = null;
        Map map2 = null;
        Map map3 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strO = h13VarC.o(i9eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    strO2 = h13VarC.o(i9eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    strO3 = h13VarC.o(i9eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    bfkVar = (bfk) h13VarC.y(i9eVar, 3, cfk.f, bfkVar);
                    i |= 8;
                    break;
                case 4:
                    map = (Map) h13VarC.s(i9eVar, 4, (id7) zj7VarArr[4].getValue(), map);
                    i |= 16;
                    break;
                case 5:
                    map2 = (Map) h13VarC.s(i9eVar, 5, (id7) zj7VarArr[5].getValue(), map2);
                    i |= 32;
                    break;
                case 6:
                    map3 = (Map) h13VarC.s(i9eVar, 6, ub7.a, map3);
                    i |= 64;
                    break;
                case 7:
                    str2 = (String) h13VarC.y(i9eVar, 7, ocg.a, str2);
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
        return new ygc(i, strO, strO2, strO3, bfkVar, map, map2, map3, str2, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ygc ygcVar = (ygc) obj;
        ygcVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = ygc.j;
        String str = ygcVar.a;
        String str2 = ygcVar.i;
        String str3 = ygcVar.h;
        Map map = ygcVar.g;
        bfk bfkVar = ygcVar.d;
        i13VarC.w(i9eVar, 0, str);
        i13VarC.w(i9eVar, 1, ygcVar.b);
        i13VarC.w(i9eVar, 2, ygcVar.c);
        if (i13VarC.f(i9eVar) || bfkVar != null) {
            i13VarC.z(i9eVar, 3, cfk.f, bfkVar);
        }
        i13VarC.o(i9eVar, 4, (id7) zj7VarArr[4].getValue(), ygcVar.e);
        i13VarC.o(i9eVar, 5, (id7) zj7VarArr[5].getValue(), ygcVar.f);
        if (i13VarC.f(i9eVar) || !e77.i(map, np4.q)) {
            i13VarC.o(i9eVar, 6, ub7.a, map);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 7, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 8, ocg.a, str2);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
