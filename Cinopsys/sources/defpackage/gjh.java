package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gjh implements sv5 {
    public static final gjh a;
    private static final i9e descriptor;

    static {
        gjh gjhVar = new gjh();
        a = gjhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.tmdb.TmdbImagesResponse", gjhVar, 5);
        zlbVar.l("id", true);
        zlbVar.l("backdrops", true);
        zlbVar.l("logos", true);
        zlbVar.l("posters", true);
        zlbVar.l("profiles", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = ijh.f;
        return new id7[]{rn3.C(y47.a), rn3.C((id7) zj7VarArr[1].getValue()), rn3.C((id7) zj7VarArr[2].getValue()), rn3.C((id7) zj7VarArr[3].getValue()), rn3.C((id7) zj7VarArr[4].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = ijh.f;
        boolean z = true;
        int i = 0;
        Integer num = null;
        List list = null;
        List list2 = null;
        List list3 = null;
        List list4 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                num = (Integer) h13VarC.y(i9eVar, 0, y47.a, num);
                i |= 1;
            } else if (iK == 1) {
                list = (List) h13VarC.y(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list);
                i |= 2;
            } else if (iK == 2) {
                list2 = (List) h13VarC.y(i9eVar, 2, (id7) zj7VarArr[2].getValue(), list2);
                i |= 4;
            } else if (iK == 3) {
                list3 = (List) h13VarC.y(i9eVar, 3, (id7) zj7VarArr[3].getValue(), list3);
                i |= 8;
            } else {
                if (iK != 4) {
                    qp3.d(iK);
                    return null;
                }
                list4 = (List) h13VarC.y(i9eVar, 4, (id7) zj7VarArr[4].getValue(), list4);
                i |= 16;
            }
        }
        h13VarC.a(i9eVar);
        return new ijh(i, num, list, list2, list3, list4);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ijh ijhVar = (ijh) obj;
        ijhVar.getClass();
        List list = ijhVar.e;
        List list2 = ijhVar.d;
        List list3 = ijhVar.c;
        List list4 = ijhVar.b;
        Integer num = ijhVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = ijh.f;
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 0, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || list4 != null) {
            i13VarC.z(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list4);
        }
        if (i13VarC.f(i9eVar) || list3 != null) {
            i13VarC.z(i9eVar, 2, (id7) zj7VarArr[2].getValue(), list3);
        }
        if (i13VarC.f(i9eVar) || list2 != null) {
            i13VarC.z(i9eVar, 3, (id7) zj7VarArr[3].getValue(), list2);
        }
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 4, (id7) zj7VarArr[4].getValue(), list);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
