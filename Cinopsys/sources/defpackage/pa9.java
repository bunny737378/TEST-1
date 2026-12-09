package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pa9 implements sv5 {
    public static final pa9 a;
    private static final i9e descriptor;

    static {
        pa9 pa9Var = new pa9();
        a = pa9Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistWriteShow", pa9Var, 6);
        zlbVar.l("ids", false);
        zlbVar.l("seasons", true);
        zlbVar.l("watched_at", true);
        zlbVar.l("rating", true);
        zlbVar.l("rated_at", true);
        zlbVar.l("on_hold", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C((id7) ra9.g[1].getValue());
        ocg ocgVar = ocg.a;
        return new id7[]{aa9.a, id7VarC, rn3.C(ocgVar), rn3.C(j39.a), rn3.C(ocgVar), rn3.C(al1.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = ra9.g;
        boolean z = true;
        int i = 0;
        ca9 ca9Var = null;
        List list = null;
        String str = null;
        Double d = null;
        String str2 = null;
        Boolean bool = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    ca9Var = (ca9) h13VarC.s(i9eVar, 0, aa9.a, ca9Var);
                    i |= 1;
                    break;
                case 1:
                    list = (List) h13VarC.y(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list);
                    i |= 2;
                    break;
                case 2:
                    str = (String) h13VarC.y(i9eVar, 2, ocg.a, str);
                    i |= 4;
                    break;
                case 3:
                    d = (Double) h13VarC.y(i9eVar, 3, j39.a, d);
                    i |= 8;
                    break;
                case 4:
                    str2 = (String) h13VarC.y(i9eVar, 4, ocg.a, str2);
                    i |= 16;
                    break;
                case 5:
                    bool = (Boolean) h13VarC.y(i9eVar, 5, al1.a, bool);
                    i |= 32;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new ra9(i, ca9Var, list, str, d, str2, bool);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ra9 ra9Var = (ra9) obj;
        ra9Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = ra9.g;
        aa9 aa9Var = aa9.a;
        ca9 ca9Var = ra9Var.a;
        Boolean bool = ra9Var.f;
        String str = ra9Var.e;
        Double d = ra9Var.d;
        String str2 = ra9Var.c;
        List list = ra9Var.b;
        i13VarC.o(i9eVar, 0, aa9Var, ca9Var);
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 3, j39.a, d);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 5, al1.a, bool);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
