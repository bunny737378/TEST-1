package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mmh implements sv5 {
    public static final mmh a;
    private static final i9e descriptor;

    static {
        mmh mmhVar = new mmh();
        a = mmhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.tmdb.TmdbReviewsResponse", mmhVar, 3);
        zlbVar.l("page", true);
        zlbVar.l("results", true);
        zlbVar.l("total_pages", true);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = omh.d;
        y47 y47Var = y47.a;
        return new id7[]{y47Var, zj7VarArr[1].getValue(), y47Var};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = omh.d;
        boolean z = true;
        int i = 0;
        int iT = 0;
        int iT2 = 0;
        List list = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                iT = h13VarC.t(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                list = (List) h13VarC.s(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                iT2 = h13VarC.t(i9eVar, 2);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new omh(i, iT, list, iT2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        omh omhVar = (omh) obj;
        omhVar.getClass();
        int i = omhVar.c;
        List list = omhVar.b;
        int i2 = omhVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = omh.d;
        if (i13VarC.f(i9eVar) || i2 != 1) {
            i13VarC.v(0, i2, i9eVar);
        }
        if (i13VarC.f(i9eVar) || !e77.i(list, mp4.q)) {
            i13VarC.o(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || i != 1) {
            i13VarC.v(2, i, i9eVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
