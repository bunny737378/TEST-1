package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kt8 implements sv5 {
    public static final kt8 a;
    private static final i9e descriptor;

    static {
        kt8 kt8Var = new kt8();
        a = kt8Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistItemHistory", kt8Var, 6);
        zlbVar.l("type", true);
        zlbVar.l("provider", true);
        zlbVar.l("id", true);
        zlbVar.l("play_count", true);
        zlbVar.l("truncated", true);
        zlbVar.l("plays", true);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = mt8.g;
        ocg ocgVar = ocg.a;
        return new id7[]{rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), y47.a, al1.a, zj7VarArr[5].getValue()};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = mt8.g;
        boolean z = true;
        int i = 0;
        int iT = 0;
        boolean z2 = false;
        String str = null;
        String str2 = null;
        String str3 = null;
        List list = null;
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
                    str2 = (String) h13VarC.y(i9eVar, 1, ocg.a, str2);
                    i |= 2;
                    break;
                case 2:
                    str3 = (String) h13VarC.y(i9eVar, 2, ocg.a, str3);
                    i |= 4;
                    break;
                case 3:
                    iT = h13VarC.t(i9eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    z2 = h13VarC.z(i9eVar, 4);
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
        return new mt8(i, str, str2, str3, iT, z2, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        mt8 mt8Var = (mt8) obj;
        mt8Var.getClass();
        List list = mt8Var.f;
        boolean z = mt8Var.e;
        int i = mt8Var.d;
        String str = mt8Var.c;
        String str2 = mt8Var.b;
        String str3 = mt8Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = mt8.g;
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || i != 0) {
            i13VarC.v(3, i, i9eVar);
        }
        if (i13VarC.f(i9eVar) || z) {
            i13VarC.n(i9eVar, 4, z);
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
