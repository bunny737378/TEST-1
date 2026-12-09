package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n4d implements sv5 {
    public static final n4d a;
    private static final i9e descriptor;

    static {
        n4d n4dVar = new n4d();
        a = n4dVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.common.remoteconfig.RemoteConfiguration", n4dVar, 8);
        zlbVar.l("domain", false);
        zlbVar.l("subdomains", true);
        zlbVar.l("app_uuid", true);
        zlbVar.l("manifest", false);
        zlbVar.l("active_topics", true);
        zlbVar.l("prefetch_blobs", true);
        zlbVar.l("topics", true);
        zlbVar.l("state_hash", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = r4d.i;
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, zj7VarArr[1].getValue(), rn3.C(ocgVar), ocgVar, zj7VarArr[4].getValue(), zj7VarArr[5].getValue(), zj7VarArr[6].getValue(), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = r4d.i;
        Object obj = null;
        boolean z = true;
        String str = null;
        String strO = null;
        List list = null;
        String str2 = null;
        String strO2 = null;
        List list2 = null;
        List list3 = null;
        Map map = null;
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
                    list = (List) h13VarC.s(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list);
                    i |= 2;
                    break;
                case 2:
                    str2 = (String) h13VarC.y(i9eVar, 2, ocg.a, str2);
                    i |= 4;
                    break;
                case 3:
                    strO2 = h13VarC.o(i9eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    list2 = (List) h13VarC.s(i9eVar, 4, (id7) zj7VarArr[4].getValue(), list2);
                    i |= 16;
                    break;
                case 5:
                    list3 = (List) h13VarC.s(i9eVar, 5, (id7) zj7VarArr[5].getValue(), list3);
                    i |= 32;
                    break;
                case 6:
                    map = (Map) h13VarC.s(i9eVar, 6, (id7) zj7VarArr[6].getValue(), map);
                    i |= 64;
                    break;
                case 7:
                    str = (String) h13VarC.y(i9eVar, 7, ocg.a, str);
                    i |= 128;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new r4d(i, strO, list, str2, strO2, list2, list3, map, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        r4d r4dVar = (r4d) obj;
        r4dVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = r4d.i;
        String str = r4dVar.a;
        String str2 = r4dVar.h;
        Map map = r4dVar.g;
        List list = r4dVar.f;
        List list2 = r4dVar.e;
        String str3 = r4dVar.c;
        List list3 = r4dVar.b;
        i13VarC.w(i9eVar, 0, str);
        boolean zF = i13VarC.f(i9eVar);
        mp4 mp4Var = mp4.q;
        if (zF || !e77.i(list3, mp4Var)) {
            i13VarC.o(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list3);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str3);
        }
        i13VarC.w(i9eVar, 3, r4dVar.d);
        if (i13VarC.f(i9eVar) || !e77.i(list2, mp4Var)) {
            i13VarC.o(i9eVar, 4, (id7) zj7VarArr[4].getValue(), list2);
        }
        if (i13VarC.f(i9eVar) || !e77.i(list, mp4Var)) {
            i13VarC.o(i9eVar, 5, (id7) zj7VarArr[5].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || !e77.i(map, np4.q)) {
            i13VarC.o(i9eVar, 6, (id7) zj7VarArr[6].getValue(), map);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 7, ocg.a, str2);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
