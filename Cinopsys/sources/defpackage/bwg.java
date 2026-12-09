package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bwg implements sv5 {
    public static final bwg a;
    private static final i9e descriptor;

    static {
        bwg bwgVar = new bwg();
        a = bwgVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.ui.navigation.TabLaunchArgs", bwgVar, 6);
        zlbVar.l("media", true);
        zlbVar.l("movieSubTab", true);
        zlbVar.l("showSubTab", true);
        zlbVar.l("expandShowBackendId", true);
        zlbVar.l("expandSeasonNumber", true);
        zlbVar.l("expandEpisodeNumber", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = dwg.g;
        id7 id7VarC = rn3.C((id7) zj7VarArr[0].getValue());
        id7 id7VarC2 = rn3.C((id7) zj7VarArr[1].getValue());
        id7 id7VarC3 = rn3.C((id7) zj7VarArr[2].getValue());
        id7 id7VarC4 = rn3.C(ocg.a);
        y47 y47Var = y47.a;
        return new id7[]{id7VarC, id7VarC2, id7VarC3, id7VarC4, rn3.C(y47Var), rn3.C(y47Var)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = dwg.g;
        boolean z = true;
        int i = 0;
        th9 th9Var = null;
        a1a a1aVar = null;
        i1f i1fVar = null;
        String str = null;
        Integer num = null;
        Integer num2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    th9Var = (th9) h13VarC.y(i9eVar, 0, (id7) zj7VarArr[0].getValue(), th9Var);
                    i |= 1;
                    break;
                case 1:
                    a1aVar = (a1a) h13VarC.y(i9eVar, 1, (id7) zj7VarArr[1].getValue(), a1aVar);
                    i |= 2;
                    break;
                case 2:
                    i1fVar = (i1f) h13VarC.y(i9eVar, 2, (id7) zj7VarArr[2].getValue(), i1fVar);
                    i |= 4;
                    break;
                case 3:
                    str = (String) h13VarC.y(i9eVar, 3, ocg.a, str);
                    i |= 8;
                    break;
                case 4:
                    num = (Integer) h13VarC.y(i9eVar, 4, y47.a, num);
                    i |= 16;
                    break;
                case 5:
                    num2 = (Integer) h13VarC.y(i9eVar, 5, y47.a, num2);
                    i |= 32;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new dwg(i, th9Var, a1aVar, i1fVar, str, num, num2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        dwg dwgVar = (dwg) obj;
        dwgVar.getClass();
        Integer num = dwgVar.f;
        Integer num2 = dwgVar.e;
        String str = dwgVar.d;
        i1f i1fVar = dwgVar.c;
        a1a a1aVar = dwgVar.b;
        th9 th9Var = dwgVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = dwg.g;
        if (i13VarC.f(i9eVar) || th9Var != null) {
            i13VarC.z(i9eVar, 0, (id7) zj7VarArr[0].getValue(), th9Var);
        }
        if (i13VarC.f(i9eVar) || a1aVar != null) {
            i13VarC.z(i9eVar, 1, (id7) zj7VarArr[1].getValue(), a1aVar);
        }
        if (i13VarC.f(i9eVar) || i1fVar != null) {
            i13VarC.z(i9eVar, 2, (id7) zj7VarArr[2].getValue(), i1fVar);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 4, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 5, y47.a, num);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
