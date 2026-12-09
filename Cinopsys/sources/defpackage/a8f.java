package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a8f implements sv5 {
    public static final a8f a;
    private static final i9e descriptor;

    static {
        a8f a8fVar = new a8f();
        a = a8fVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.SimklCustomListDetailResponse", a8fVar, 3);
        zlbVar.l("error", true);
        zlbVar.l("pagination", true);
        zlbVar.l("items", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(ocg.a), rn3.C(ucf.a), rn3.C((id7) c8f.d[2].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = c8f.d;
        boolean z = true;
        int i = 0;
        String str = null;
        wcf wcfVar = null;
        List list = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                i |= 1;
            } else if (iK == 1) {
                wcfVar = (wcf) h13VarC.y(i9eVar, 1, ucf.a, wcfVar);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                list = (List) h13VarC.y(i9eVar, 2, (id7) zj7VarArr[2].getValue(), list);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new c8f(i, str, wcfVar, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        c8f c8fVar = (c8f) obj;
        c8fVar.getClass();
        List list = c8fVar.c;
        wcf wcfVar = c8fVar.b;
        String str = c8fVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = c8f.d;
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || wcfVar != null) {
            i13VarC.z(i9eVar, 1, ucf.a, wcfVar);
        }
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 2, (id7) zj7VarArr[2].getValue(), list);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
