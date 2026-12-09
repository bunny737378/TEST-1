package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zyh implements sv5 {
    public static final zyh a;
    private static final i9e descriptor;

    static {
        zyh zyhVar = new zyh();
        a = zyhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktImages", zyhVar, 7);
        zlbVar.l("fanart", true);
        zlbVar.l("poster", true);
        zlbVar.l("logo", true);
        zlbVar.l("banner", true);
        zlbVar.l("thumb", true);
        zlbVar.l("clearart", true);
        zlbVar.l("screenshot", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = bzh.h;
        return new id7[]{rn3.C((id7) zj7VarArr[0].getValue()), rn3.C((id7) zj7VarArr[1].getValue()), rn3.C((id7) zj7VarArr[2].getValue()), rn3.C((id7) zj7VarArr[3].getValue()), rn3.C((id7) zj7VarArr[4].getValue()), rn3.C((id7) zj7VarArr[5].getValue()), rn3.C((id7) zj7VarArr[6].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = bzh.h;
        Object obj = null;
        boolean z = true;
        int i = 0;
        List list = null;
        List list2 = null;
        List list3 = null;
        List list4 = null;
        List list5 = null;
        List list6 = null;
        List list7 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    list = (List) h13VarC.y(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list);
                    i |= 1;
                    break;
                case 1:
                    list2 = (List) h13VarC.y(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list2);
                    i |= 2;
                    break;
                case 2:
                    list3 = (List) h13VarC.y(i9eVar, 2, (id7) zj7VarArr[2].getValue(), list3);
                    i |= 4;
                    break;
                case 3:
                    list4 = (List) h13VarC.y(i9eVar, 3, (id7) zj7VarArr[3].getValue(), list4);
                    i |= 8;
                    break;
                case 4:
                    list5 = (List) h13VarC.y(i9eVar, 4, (id7) zj7VarArr[4].getValue(), list5);
                    i |= 16;
                    break;
                case 5:
                    list6 = (List) h13VarC.y(i9eVar, 5, (id7) zj7VarArr[5].getValue(), list6);
                    i |= 32;
                    break;
                case 6:
                    list7 = (List) h13VarC.y(i9eVar, 6, (id7) zj7VarArr[6].getValue(), list7);
                    i |= 64;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new bzh(i, list, list2, list3, list4, list5, list6, list7);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        bzh bzhVar = (bzh) obj;
        bzhVar.getClass();
        List list = bzhVar.g;
        List list2 = bzhVar.f;
        List list3 = bzhVar.e;
        List list4 = bzhVar.d;
        List list5 = bzhVar.c;
        List list6 = bzhVar.b;
        List list7 = bzhVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = bzh.h;
        if (i13VarC.f(i9eVar) || list7 != null) {
            i13VarC.z(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list7);
        }
        if (i13VarC.f(i9eVar) || list6 != null) {
            i13VarC.z(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list6);
        }
        if (i13VarC.f(i9eVar) || list5 != null) {
            i13VarC.z(i9eVar, 2, (id7) zj7VarArr[2].getValue(), list5);
        }
        if (i13VarC.f(i9eVar) || list4 != null) {
            i13VarC.z(i9eVar, 3, (id7) zj7VarArr[3].getValue(), list4);
        }
        if (i13VarC.f(i9eVar) || list3 != null) {
            i13VarC.z(i9eVar, 4, (id7) zj7VarArr[4].getValue(), list3);
        }
        if (i13VarC.f(i9eVar) || list2 != null) {
            i13VarC.z(i9eVar, 5, (id7) zj7VarArr[5].getValue(), list2);
        }
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 6, (id7) zj7VarArr[6].getValue(), list);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
