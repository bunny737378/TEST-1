package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class paf implements sv5 {
    public static final paf a;
    private static final i9e descriptor;

    static {
        paf pafVar = new paf();
        a = pafVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.sync.SimklHistoryShow", pafVar, 8);
        zlbVar.l("title", true);
        zlbVar.l("ids", false);
        zlbVar.l("use_tvdb_anime_seasons", true);
        zlbVar.l("seasons", true);
        zlbVar.l("memo", true);
        zlbVar.l("status", true);
        zlbVar.l("is_rewatch", true);
        zlbVar.l("rewatch_id", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = raf.i;
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        al1 al1Var = al1.a;
        return new id7[]{id7VarC, irf.a, rn3.C(al1Var), rn3.C((id7) zj7VarArr[3].getValue()), rn3.C(gff.a), rn3.C(ocgVar), rn3.C(al1Var), rn3.C(hg8.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = raf.i;
        Object obj = null;
        boolean z = true;
        Long l = null;
        String str = null;
        krf krfVar = null;
        Boolean bool = null;
        List list = null;
        iff iffVar = null;
        String str2 = null;
        Boolean bool2 = null;
        int i = 0;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                    i |= 1;
                    break;
                case 1:
                    krfVar = (krf) h13VarC.s(i9eVar, 1, irf.a, krfVar);
                    i |= 2;
                    break;
                case 2:
                    bool = (Boolean) h13VarC.y(i9eVar, 2, al1.a, bool);
                    i |= 4;
                    break;
                case 3:
                    list = (List) h13VarC.y(i9eVar, 3, (id7) zj7VarArr[3].getValue(), list);
                    i |= 8;
                    break;
                case 4:
                    iffVar = (iff) h13VarC.y(i9eVar, 4, gff.a, iffVar);
                    i |= 16;
                    break;
                case 5:
                    str2 = (String) h13VarC.y(i9eVar, 5, ocg.a, str2);
                    i |= 32;
                    break;
                case 6:
                    bool2 = (Boolean) h13VarC.y(i9eVar, 6, al1.a, bool2);
                    i |= 64;
                    break;
                case 7:
                    l = (Long) h13VarC.y(i9eVar, 7, hg8.a, l);
                    i |= 128;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new raf(i, str, krfVar, bool, list, iffVar, str2, bool2, l);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        raf rafVar = (raf) obj;
        rafVar.getClass();
        String str = rafVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = raf.i;
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str);
        }
        irf irfVar = irf.a;
        krf krfVar = rafVar.b;
        Long l = rafVar.h;
        Boolean bool = rafVar.g;
        String str2 = rafVar.f;
        iff iffVar = rafVar.e;
        List list = rafVar.d;
        Boolean bool2 = rafVar.c;
        i13VarC.o(i9eVar, 1, irfVar, krfVar);
        if (i13VarC.f(i9eVar) || bool2 != null) {
            i13VarC.z(i9eVar, 2, al1.a, bool2);
        }
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 3, (id7) zj7VarArr[3].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || iffVar != null) {
            i13VarC.z(i9eVar, 4, gff.a, iffVar);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 6, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 7, hg8.a, l);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
