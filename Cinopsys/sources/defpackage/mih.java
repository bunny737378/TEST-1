package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mih implements sv5 {
    public static final mih a;
    private static final i9e descriptor;

    static {
        mih mihVar = new mih();
        a = mihVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.tmdb.TmdbGenreListResponse", mihVar, 1);
        zlbVar.l("genres", false);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{oih.b[0].getValue()};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = oih.b;
        boolean z = true;
        int i = 0;
        List list = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    qp3.d(iK);
                    return null;
                }
                list = (List) h13VarC.s(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new oih(i, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        oih oihVar = (oih) obj;
        oihVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.o(i9eVar, 0, (id7) oih.b[0].getValue(), oihVar.a);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
