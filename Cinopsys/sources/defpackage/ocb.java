package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ocb implements sv5 {
    public static final ocb a;
    private static final i9e descriptor;

    static {
        ocb ocbVar = new ocb();
        a = ocbVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.common.remoteconfig.PersistedRemoteConfigurationState", ocbVar, 6);
        zlbVar.l("domain", false);
        zlbVar.l("manifest", false);
        zlbVar.l("activeTopics", true);
        zlbVar.l("prefetchBlobs", true);
        zlbVar.l("topics", true);
        zlbVar.l("lastRefreshTime", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = qcb.g;
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, ocgVar, zj7VarArr[2].getValue(), zj7VarArr[3].getValue(), zj7VarArr[4].getValue(), rn3.C(hg8.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = qcb.g;
        boolean z = true;
        int i = 0;
        String strO = null;
        String strO2 = null;
        List list = null;
        List list2 = null;
        Map map = null;
        Long l = null;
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
                    list = (List) h13VarC.s(i9eVar, 2, (id7) zj7VarArr[2].getValue(), list);
                    i |= 4;
                    break;
                case 3:
                    list2 = (List) h13VarC.s(i9eVar, 3, (id7) zj7VarArr[3].getValue(), list2);
                    i |= 8;
                    break;
                case 4:
                    map = (Map) h13VarC.s(i9eVar, 4, (id7) zj7VarArr[4].getValue(), map);
                    i |= 16;
                    break;
                case 5:
                    l = (Long) h13VarC.y(i9eVar, 5, hg8.a, l);
                    i |= 32;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new qcb(i, strO, strO2, list, list2, map, l);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        qcb qcbVar = (qcb) obj;
        qcbVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = qcb.g;
        String str = qcbVar.a;
        Long l = qcbVar.f;
        Map map = qcbVar.e;
        List list = qcbVar.d;
        List list2 = qcbVar.c;
        i13VarC.w(i9eVar, 0, str);
        i13VarC.w(i9eVar, 1, qcbVar.b);
        boolean zF = i13VarC.f(i9eVar);
        mp4 mp4Var = mp4.q;
        if (zF || !e77.i(list2, mp4Var)) {
            i13VarC.o(i9eVar, 2, (id7) zj7VarArr[2].getValue(), list2);
        }
        if (i13VarC.f(i9eVar) || !e77.i(list, mp4Var)) {
            i13VarC.o(i9eVar, 3, (id7) zj7VarArr[3].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || !e77.i(map, np4.q)) {
            i13VarC.o(i9eVar, 4, (id7) zj7VarArr[4].getValue(), map);
        }
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 5, hg8.a, l);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
