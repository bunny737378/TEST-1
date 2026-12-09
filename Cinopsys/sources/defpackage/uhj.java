package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class uhj implements sv5 {
    public static final uhj a;
    private static final i9e descriptor;

    static {
        uhj uhjVar = new uhj();
        a = uhjVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrDynamic", uhjVar, 5);
        zlbVar.l("source", true);
        zlbVar.l("mode", true);
        zlbVar.l("targets", true);
        zlbVar.l("summary", true);
        zlbVar.l("refresh", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = whj.f;
        return new id7[]{rn3.C(dij.a), rn3.C(ocg.a), rn3.C((id7) zj7VarArr[2].getValue()), rn3.C((id7) zj7VarArr[3].getValue()), rn3.C(aij.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = whj.f;
        boolean z = true;
        int i = 0;
        fij fijVar = null;
        String str = null;
        List list = null;
        List list2 = null;
        cij cijVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                fijVar = (fij) h13VarC.y(i9eVar, 0, dij.a, fijVar);
                i |= 1;
            } else if (iK == 1) {
                str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                i |= 2;
            } else if (iK == 2) {
                list = (List) h13VarC.y(i9eVar, 2, (id7) zj7VarArr[2].getValue(), list);
                i |= 4;
            } else if (iK == 3) {
                list2 = (List) h13VarC.y(i9eVar, 3, (id7) zj7VarArr[3].getValue(), list2);
                i |= 8;
            } else {
                if (iK != 4) {
                    qp3.d(iK);
                    return null;
                }
                cijVar = (cij) h13VarC.y(i9eVar, 4, aij.a, cijVar);
                i |= 16;
            }
        }
        h13VarC.a(i9eVar);
        return new whj(i, fijVar, str, list, list2, cijVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        whj whjVar = (whj) obj;
        whjVar.getClass();
        cij cijVar = whjVar.e;
        List list = whjVar.d;
        List list2 = whjVar.c;
        String str = whjVar.b;
        fij fijVar = whjVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = whj.f;
        if (i13VarC.f(i9eVar) || fijVar != null) {
            i13VarC.z(i9eVar, 0, dij.a, fijVar);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || list2 != null) {
            i13VarC.z(i9eVar, 2, (id7) zj7VarArr[2].getValue(), list2);
        }
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 3, (id7) zj7VarArr[3].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || cijVar != null) {
            i13VarC.z(i9eVar, 4, aij.a, cijVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
