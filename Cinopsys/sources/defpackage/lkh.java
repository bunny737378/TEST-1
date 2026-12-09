package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lkh implements sv5 {
    public static final lkh a;
    private static final i9e descriptor;

    static {
        lkh lkhVar = new lkh();
        a = lkhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.tmdb.TmdbPersonCombinedCreditsResponse", lkhVar, 3);
        zlbVar.l("id", true);
        zlbVar.l("cast", true);
        zlbVar.l("crew", true);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = nkh.d;
        return new id7[]{rn3.C(y47.a), zj7VarArr[1].getValue(), zj7VarArr[2].getValue()};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = nkh.d;
        boolean z = true;
        int i = 0;
        Integer num = null;
        List list = null;
        List list2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                num = (Integer) h13VarC.y(i9eVar, 0, y47.a, num);
                i |= 1;
            } else if (iK == 1) {
                list = (List) h13VarC.s(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                list2 = (List) h13VarC.s(i9eVar, 2, (id7) zj7VarArr[2].getValue(), list2);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new nkh(i, num, list, list2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        nkh nkhVar = (nkh) obj;
        nkhVar.getClass();
        List list = nkhVar.c;
        List list2 = nkhVar.b;
        Integer num = nkhVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = nkh.d;
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 0, y47.a, num);
        }
        boolean zF = i13VarC.f(i9eVar);
        mp4 mp4Var = mp4.q;
        if (zF || !e77.i(list2, mp4Var)) {
            i13VarC.o(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list2);
        }
        if (i13VarC.f(i9eVar) || !e77.i(list, mp4Var)) {
            i13VarC.o(i9eVar, 2, (id7) zj7VarArr[2].getValue(), list);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
