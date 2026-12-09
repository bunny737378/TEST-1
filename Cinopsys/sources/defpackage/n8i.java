package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n8i implements sv5 {
    public static final n8i a;
    private static final i9e descriptor;

    static {
        n8i n8iVar = new n8i();
        a = n8iVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktSeason", n8iVar, 14);
        zlbVar.l("number", false);
        zlbVar.l("ids", false);
        zlbVar.l("rating", true);
        zlbVar.l("votes", true);
        zlbVar.l("episode_count", true);
        zlbVar.l("aired_episodes", true);
        zlbVar.l("title", true);
        zlbVar.l("overview", true);
        zlbVar.l("first_aired", true);
        zlbVar.l("updated_at", true);
        zlbVar.l("network", true);
        zlbVar.l("original_title", true);
        zlbVar.l("images", true);
        zlbVar.l("episodes", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = p8i.o;
        y47 y47Var = y47.a;
        id7 id7VarC = rn3.C(te4.a);
        id7 id7VarC2 = rn3.C(y47Var);
        id7 id7VarC3 = rn3.C(y47Var);
        id7 id7VarC4 = rn3.C(y47Var);
        ocg ocgVar = ocg.a;
        return new id7[]{y47Var, wyh.a, id7VarC, id7VarC2, id7VarC3, id7VarC4, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(zyh.a), rn3.C((id7) zj7VarArr[13].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = p8i.o;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        bzh bzhVar = null;
        String str5 = null;
        int i = 0;
        List list = null;
        yyh yyhVar = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Integer num3 = null;
        String str6 = null;
        boolean z = true;
        int iT = 0;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    d = d;
                    z = false;
                    yyhVar = yyhVar;
                    d = d;
                    break;
                case 0:
                    d = d;
                    iT = h13VarC.t(i9eVar, 0);
                    i |= 1;
                    yyhVar = yyhVar;
                    str = str;
                    d = d;
                    break;
                case 1:
                    d = d;
                    yyhVar = (yyh) h13VarC.s(i9eVar, 1, wyh.a, yyhVar);
                    i |= 2;
                    str = str;
                    d = d;
                    break;
                case 2:
                    d = (Double) h13VarC.y(i9eVar, 2, te4.a, d);
                    i |= 4;
                    yyhVar = yyhVar;
                    str = str;
                    break;
                case 3:
                    num = (Integer) h13VarC.y(i9eVar, 3, y47.a, num);
                    i |= 8;
                    yyhVar = yyhVar;
                    d = d;
                    break;
                case 4:
                    num2 = (Integer) h13VarC.y(i9eVar, 4, y47.a, num2);
                    i |= 16;
                    yyhVar = yyhVar;
                    d = d;
                    break;
                case 5:
                    num3 = (Integer) h13VarC.y(i9eVar, 5, y47.a, num3);
                    i |= 32;
                    yyhVar = yyhVar;
                    d = d;
                    break;
                case 6:
                    str6 = (String) h13VarC.y(i9eVar, 6, ocg.a, str6);
                    i |= 64;
                    yyhVar = yyhVar;
                    d = d;
                    break;
                case 7:
                    str5 = (String) h13VarC.y(i9eVar, 7, ocg.a, str5);
                    i |= 128;
                    yyhVar = yyhVar;
                    d = d;
                    break;
                case 8:
                    str4 = (String) h13VarC.y(i9eVar, 8, ocg.a, str4);
                    i |= 256;
                    yyhVar = yyhVar;
                    d = d;
                    break;
                case 9:
                    str3 = (String) h13VarC.y(i9eVar, 9, ocg.a, str3);
                    i |= 512;
                    yyhVar = yyhVar;
                    d = d;
                    break;
                case 10:
                    str2 = (String) h13VarC.y(i9eVar, 10, ocg.a, str2);
                    i |= 1024;
                    yyhVar = yyhVar;
                    d = d;
                    break;
                case 11:
                    str = (String) h13VarC.y(i9eVar, 11, ocg.a, str);
                    i |= 2048;
                    yyhVar = yyhVar;
                    d = d;
                    break;
                case 12:
                    bzhVar = (bzh) h13VarC.y(i9eVar, 12, zyh.a, bzhVar);
                    i |= 4096;
                    yyhVar = yyhVar;
                    d = d;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    list = (List) h13VarC.y(i9eVar, 13, (id7) zj7VarArr[13].getValue(), list);
                    i |= 8192;
                    yyhVar = yyhVar;
                    d = d;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        Double d2 = d;
        h13VarC.a(i9eVar);
        return new p8i(i, iT, yyhVar, d2, num, num2, num3, str6, str5, str4, str3, str2, str, bzhVar, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        p8i p8iVar = (p8i) obj;
        p8iVar.getClass();
        List list = p8iVar.n;
        bzh bzhVar = p8iVar.m;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = p8i.o;
        int i = p8iVar.a;
        String str = p8iVar.l;
        String str2 = p8iVar.k;
        String str3 = p8iVar.j;
        String str4 = p8iVar.i;
        String str5 = p8iVar.h;
        String str6 = p8iVar.g;
        Integer num = p8iVar.f;
        Integer num2 = p8iVar.e;
        Integer num3 = p8iVar.d;
        Double d = p8iVar.c;
        i13VarC.v(0, i, i9eVar);
        i13VarC.o(i9eVar, 1, wyh.a, p8iVar.b);
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 2, te4.a, d);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 3, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 4, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 5, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 6, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 7, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 8, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 9, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 10, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 11, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || bzhVar != null) {
            i13VarC.z(i9eVar, 12, zyh.a, bzhVar);
        }
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 13, (id7) zj7VarArr[13].getValue(), list);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
