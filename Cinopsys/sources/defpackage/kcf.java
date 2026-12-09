package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kcf implements sv5 {
    public static final kcf a;
    private static final i9e descriptor;

    static {
        kcf kcfVar = new kcf();
        a = kcfVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.SimklListItemsResponse", kcfVar, 6);
        zlbVar.l("added", true);
        zlbVar.l("updated", true);
        zlbVar.l("existing", true);
        zlbVar.l("deleted", true);
        zlbVar.l("not_found", true);
        zlbVar.l("wrong_type", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = mcf.g;
        y47 y47Var = y47.a;
        return new id7[]{rn3.C(y47Var), rn3.C(y47Var), rn3.C(y47Var), rn3.C(y47Var), rn3.C((id7) zj7VarArr[4].getValue()), rn3.C((id7) zj7VarArr[5].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = mcf.g;
        boolean z = true;
        int i = 0;
        Integer num = null;
        Integer num2 = null;
        Integer num3 = null;
        Integer num4 = null;
        List list = null;
        List list2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    num = (Integer) h13VarC.y(i9eVar, 0, y47.a, num);
                    i |= 1;
                    break;
                case 1:
                    num2 = (Integer) h13VarC.y(i9eVar, 1, y47.a, num2);
                    i |= 2;
                    break;
                case 2:
                    num3 = (Integer) h13VarC.y(i9eVar, 2, y47.a, num3);
                    i |= 4;
                    break;
                case 3:
                    num4 = (Integer) h13VarC.y(i9eVar, 3, y47.a, num4);
                    i |= 8;
                    break;
                case 4:
                    list = (List) h13VarC.y(i9eVar, 4, (id7) zj7VarArr[4].getValue(), list);
                    i |= 16;
                    break;
                case 5:
                    list2 = (List) h13VarC.y(i9eVar, 5, (id7) zj7VarArr[5].getValue(), list2);
                    i |= 32;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new mcf(i, num, num2, num3, num4, list, list2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        mcf mcfVar = (mcf) obj;
        mcfVar.getClass();
        List list = mcfVar.f;
        List list2 = mcfVar.e;
        Integer num = mcfVar.d;
        Integer num2 = mcfVar.c;
        Integer num3 = mcfVar.b;
        Integer num4 = mcfVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = mcf.g;
        if (i13VarC.f(i9eVar) || num4 != null) {
            i13VarC.z(i9eVar, 0, y47.a, num4);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 1, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 2, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 3, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || list2 != null) {
            i13VarC.z(i9eVar, 4, (id7) zj7VarArr[4].getValue(), list2);
        }
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 5, (id7) zj7VarArr[5].getValue(), list);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
