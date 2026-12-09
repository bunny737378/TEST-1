package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class scj implements sv5 {
    public static final scj a;
    private static final i9e descriptor;

    static {
        scj scjVar = new scj();
        a = scjVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrCollection", scjVar, 4);
        zlbVar.l("id", true);
        zlbVar.l("name", true);
        zlbVar.l("overview", true);
        zlbVar.l("parts", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = ucj.e;
        id7 id7VarC = rn3.C(hg8.a);
        ocg ocgVar = ocg.a;
        return new id7[]{id7VarC, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C((id7) zj7VarArr[3].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = ucj.e;
        boolean z = true;
        int i = 0;
        Long l = null;
        String str = null;
        String str2 = null;
        List list = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                l = (Long) h13VarC.y(i9eVar, 0, hg8.a, l);
                i |= 1;
            } else if (iK == 1) {
                str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                i |= 2;
            } else if (iK == 2) {
                str2 = (String) h13VarC.y(i9eVar, 2, ocg.a, str2);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                list = (List) h13VarC.y(i9eVar, 3, (id7) zj7VarArr[3].getValue(), list);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new ucj(i, l, str, str2, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ucj ucjVar = (ucj) obj;
        ucjVar.getClass();
        List list = ucjVar.d;
        String str = ucjVar.c;
        String str2 = ucjVar.b;
        Long l = ucjVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = ucj.e;
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 0, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 3, (id7) zj7VarArr[3].getValue(), list);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
