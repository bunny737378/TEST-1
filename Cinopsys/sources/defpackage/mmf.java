package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mmf implements sv5 {
    public static final mmf a;
    private static final i9e descriptor;

    static {
        mmf mmfVar = new mmf();
        a = mmfVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.content.SimklSeasonDto", mmfVar, 6);
        zlbVar.l("number", false);
        zlbVar.l("title", true);
        zlbVar.l("overview", true);
        zlbVar.l("poster", true);
        zlbVar.l("episodes_count", true);
        zlbVar.l("episodes", true);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = omf.g;
        y47 y47Var = y47.a;
        ocg ocgVar = ocg.a;
        return new id7[]{y47Var, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(y47Var), zj7VarArr[5].getValue()};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = omf.g;
        boolean z = true;
        int i = 0;
        int iT = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        Integer num = null;
        List list = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    iT = h13VarC.t(i9eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                    i |= 2;
                    break;
                case 2:
                    str2 = (String) h13VarC.y(i9eVar, 2, ocg.a, str2);
                    i |= 4;
                    break;
                case 3:
                    str3 = (String) h13VarC.y(i9eVar, 3, ocg.a, str3);
                    i |= 8;
                    break;
                case 4:
                    num = (Integer) h13VarC.y(i9eVar, 4, y47.a, num);
                    i |= 16;
                    break;
                case 5:
                    list = (List) h13VarC.s(i9eVar, 5, (id7) zj7VarArr[5].getValue(), list);
                    i |= 32;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new omf(i, iT, str, str2, str3, num, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        omf omfVar = (omf) obj;
        omfVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = omf.g;
        int i = omfVar.a;
        List list = omfVar.f;
        Integer num = omfVar.e;
        String str = omfVar.d;
        String str2 = omfVar.c;
        String str3 = omfVar.b;
        i13VarC.v(0, i, i9eVar);
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 4, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || !e77.i(list, mp4.q)) {
            i13VarC.o(i9eVar, 5, (id7) zj7VarArr[5].getValue(), list);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
