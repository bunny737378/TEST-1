package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wk2 implements sv5 {
    public static final wk2 a;
    private static final i9e descriptor;

    static {
        wk2 wk2Var = new wk2();
        a = wk2Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.CollectedShowItem", wk2Var, 4);
        zlbVar.l("last_collected_at", true);
        zlbVar.l("last_updated_at", true);
        zlbVar.l("show", false);
        zlbVar.l("seasons", true);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = yk2.e;
        ocg ocgVar = ocg.a;
        return new id7[]{rn3.C(ocgVar), rn3.C(ocgVar), fai.a, zj7VarArr[3].getValue()};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = yk2.e;
        boolean z = true;
        int i = 0;
        String str = null;
        String str2 = null;
        hai haiVar = null;
        List list = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                i |= 1;
            } else if (iK == 1) {
                str2 = (String) h13VarC.y(i9eVar, 1, ocg.a, str2);
                i |= 2;
            } else if (iK == 2) {
                haiVar = (hai) h13VarC.s(i9eVar, 2, fai.a, haiVar);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                list = (List) h13VarC.s(i9eVar, 3, (id7) zj7VarArr[3].getValue(), list);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new yk2(i, str, str2, haiVar, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        yk2 yk2Var = (yk2) obj;
        yk2Var.getClass();
        String str = yk2Var.b;
        String str2 = yk2Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = yk2.e;
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str);
        }
        fai faiVar = fai.a;
        hai haiVar = yk2Var.c;
        List list = yk2Var.d;
        i13VarC.o(i9eVar, 2, faiVar, haiVar);
        if (i13VarC.f(i9eVar) || !e77.i(list, mp4.q)) {
            i13VarC.o(i9eVar, 3, (id7) zj7VarArr[3].getValue(), list);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
