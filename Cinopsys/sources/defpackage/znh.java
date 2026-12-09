package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class znh implements sv5 {
    public static final znh a;
    private static final i9e descriptor;

    static {
        znh znhVar = new znh();
        a = znhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.tmdb.TmdbWatchProvidersResponse", znhVar, 2);
        zlbVar.l("id", true);
        zlbVar.l("results", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(y47.a), rn3.C((id7) boh.c[1].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = boh.c;
        boolean z = true;
        int i = 0;
        Integer num = null;
        Map map = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                num = (Integer) h13VarC.y(i9eVar, 0, y47.a, num);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                map = (Map) h13VarC.y(i9eVar, 1, (id7) zj7VarArr[1].getValue(), map);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new boh(i, num, map);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        boh bohVar = (boh) obj;
        bohVar.getClass();
        Map map = bohVar.b;
        Integer num = bohVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = boh.c;
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 0, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || map != null) {
            i13VarC.z(i9eVar, 1, (id7) zj7VarArr[1].getValue(), map);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
