package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vnb implements sv5 {
    public static final vnb a;
    private static final i9e descriptor;

    static {
        vnb vnbVar = new vnb();
        a = vnbVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.PostMedia", vnbVar, 5);
        zlbVar.l("movies", true);
        zlbVar.l("shows", true);
        zlbVar.l("seasons", true);
        zlbVar.l("episodes", true);
        zlbVar.l("ids", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = xnb.f;
        return new id7[]{rn3.C((id7) zj7VarArr[0].getValue()), rn3.C((id7) zj7VarArr[1].getValue()), rn3.C((id7) zj7VarArr[2].getValue()), rn3.C((id7) zj7VarArr[3].getValue()), rn3.C((id7) zj7VarArr[4].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = xnb.f;
        boolean z = true;
        int i = 0;
        List list = null;
        List list2 = null;
        List list3 = null;
        List list4 = null;
        List list5 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                list = (List) h13VarC.y(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list);
                i |= 1;
            } else if (iK == 1) {
                list2 = (List) h13VarC.y(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list2);
                i |= 2;
            } else if (iK == 2) {
                list3 = (List) h13VarC.y(i9eVar, 2, (id7) zj7VarArr[2].getValue(), list3);
                i |= 4;
            } else if (iK == 3) {
                list4 = (List) h13VarC.y(i9eVar, 3, (id7) zj7VarArr[3].getValue(), list4);
                i |= 8;
            } else {
                if (iK != 4) {
                    qp3.d(iK);
                    return null;
                }
                list5 = (List) h13VarC.y(i9eVar, 4, (id7) zj7VarArr[4].getValue(), list5);
                i |= 16;
            }
        }
        h13VarC.a(i9eVar);
        return new xnb(i, list, list2, list3, list4, list5);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        xnb xnbVar = (xnb) obj;
        xnbVar.getClass();
        List list = xnbVar.e;
        List list2 = xnbVar.d;
        List list3 = xnbVar.c;
        List list4 = xnbVar.b;
        List list5 = xnbVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = xnb.f;
        if (i13VarC.f(i9eVar) || list5 != null) {
            i13VarC.z(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list5);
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
