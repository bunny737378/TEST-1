package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m8f implements sv5 {
    public static final m8f a;
    private static final i9e descriptor;

    static {
        m8f m8fVar = new m8f();
        a = m8fVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.SimklCustomListsResponse", m8fVar, 3);
        zlbVar.l("error", true);
        zlbVar.l("pagination", true);
        zlbVar.l("lists", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(ocg.a), rn3.C(ucf.a), rn3.C((id7) o8f.d[2].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = o8f.d;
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
        return new o8f(i, str, wcfVar, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        o8f o8fVar = (o8f) obj;
        o8fVar.getClass();
        List list = o8fVar.c;
        wcf wcfVar = o8fVar.b;
        String str = o8fVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = o8f.d;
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
