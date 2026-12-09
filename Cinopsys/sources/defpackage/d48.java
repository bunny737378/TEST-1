package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d48 implements sv5 {
    public static final d48 a;
    private static final i9e descriptor;

    static {
        d48 d48Var = new d48();
        a = d48Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.ListItemsNotFound", d48Var, 5);
        zlbVar.l("movies", true);
        zlbVar.l("shows", true);
        zlbVar.l("seasons", true);
        zlbVar.l("episodes", true);
        zlbVar.l("people", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = f48.f;
        return new id7[]{rn3.C((id7) zj7VarArr[0].getValue()), rn3.C((id7) zj7VarArr[1].getValue()), rn3.C((id7) zj7VarArr[2].getValue()), rn3.C((id7) zj7VarArr[3].getValue()), rn3.C((id7) zj7VarArr[4].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = f48.f;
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
        return new f48(i, list, list2, list3, list4, list5);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        f48 f48Var = (f48) obj;
        f48Var.getClass();
        List list = f48Var.e;
        List list2 = f48Var.d;
        List list3 = f48Var.c;
        List list4 = f48Var.b;
        List list5 = f48Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = f48.f;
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
