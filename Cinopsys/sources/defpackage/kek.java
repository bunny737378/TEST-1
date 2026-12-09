package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class kek implements sv5 {
    public static final kek a;
    private static final i9e descriptor;

    static {
        kek kekVar = new kek();
        a = kekVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.common.workflows.WorkflowStep", kekVar, 8);
        zlbVar.l("id", false);
        zlbVar.l("type", false);
        zlbVar.l("screen_id", true);
        zlbVar.l("param_values", true);
        zlbVar.l("triggers", true);
        zlbVar.l("outputs", true);
        zlbVar.l("trigger_actions", true);
        zlbVar.l("metadata", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = mek.i;
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, ocgVar, rn3.C(ocgVar), zj7VarArr[3].getValue(), zj7VarArr[4].getValue(), zj7VarArr[5].getValue(), zj7VarArr[6].getValue(), rn3.C(ab7.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = mek.i;
        Object obj = null;
        boolean z = true;
        wa7 wa7Var = null;
        String strO = null;
        String strO2 = null;
        String str = null;
        Map map = null;
        List list = null;
        Map map2 = null;
        Map map3 = null;
        int i = 0;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    strO = h13VarC.o(i9eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    strO2 = h13VarC.o(i9eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    str = (String) h13VarC.y(i9eVar, 2, ocg.a, str);
                    i |= 4;
                    break;
                case 3:
                    map = (Map) h13VarC.s(i9eVar, 3, (id7) zj7VarArr[3].getValue(), map);
                    i |= 8;
                    break;
                case 4:
                    list = (List) h13VarC.s(i9eVar, 4, (id7) zj7VarArr[4].getValue(), list);
                    i |= 16;
                    break;
                case 5:
                    map2 = (Map) h13VarC.s(i9eVar, 5, (id7) zj7VarArr[5].getValue(), map2);
                    i |= 32;
                    break;
                case 6:
                    map3 = (Map) h13VarC.s(i9eVar, 6, (id7) zj7VarArr[6].getValue(), map3);
                    i |= 64;
                    break;
                case 7:
                    wa7Var = (wa7) h13VarC.y(i9eVar, 7, ab7.a, wa7Var);
                    i |= 128;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new mek(i, strO, strO2, str, map, list, map2, map3, wa7Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        mek mekVar = (mek) obj;
        mekVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = mek.i;
        String str = mekVar.a;
        wa7 wa7Var = mekVar.h;
        Map map = mekVar.g;
        Map map2 = mekVar.f;
        List list = mekVar.e;
        Map map3 = mekVar.d;
        String str2 = mekVar.c;
        i13VarC.w(i9eVar, 0, str);
        i13VarC.w(i9eVar, 1, mekVar.b);
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str2);
        }
        boolean zF = i13VarC.f(i9eVar);
        np4 np4Var = np4.q;
        if (zF || !e77.i(map3, np4Var)) {
            i13VarC.o(i9eVar, 3, (id7) zj7VarArr[3].getValue(), map3);
        }
        if (i13VarC.f(i9eVar) || !e77.i(list, mp4.q)) {
            i13VarC.o(i9eVar, 4, (id7) zj7VarArr[4].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || !e77.i(map2, np4Var)) {
            i13VarC.o(i9eVar, 5, (id7) zj7VarArr[5].getValue(), map2);
        }
        if (i13VarC.f(i9eVar) || !e77.i(map, np4Var)) {
            i13VarC.o(i9eVar, 6, (id7) zj7VarArr[6].getValue(), map);
        }
        if (i13VarC.f(i9eVar) || wa7Var != null) {
            i13VarC.z(i9eVar, 7, ab7.a, wa7Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
