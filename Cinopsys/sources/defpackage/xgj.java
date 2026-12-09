package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xgj implements sv5 {
    public static final xgj a;
    private static final i9e descriptor;

    static {
        xgj xgjVar = new xgj();
        a = xgjVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrCredit", xgjVar, 14);
        zlbVar.l("id", true);
        zlbVar.l("type", true);
        zlbVar.l("department", true);
        zlbVar.l("character", true);
        zlbVar.l("job", true);
        zlbVar.l("order", true);
        zlbVar.l("target", true);
        zlbVar.l("media_id", true);
        zlbVar.l("person_id", true);
        zlbVar.l("episode_count", true);
        zlbVar.l("person", true);
        zlbVar.l("movie", true);
        zlbVar.l("show", true);
        zlbVar.l("jobs", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = zgj.o;
        hg8 hg8Var = hg8.a;
        id7 id7VarC = rn3.C(hg8Var);
        ocg ocgVar = ocg.a;
        id7 id7VarC2 = rn3.C(ocgVar);
        id7 id7VarC3 = rn3.C(ocgVar);
        id7 id7VarC4 = rn3.C(ocgVar);
        id7 id7VarC5 = rn3.C(ocgVar);
        y47 y47Var = y47.a;
        id7 id7VarC6 = rn3.C(y47Var);
        id7 id7VarC7 = rn3.C(ocgVar);
        id7 id7VarC8 = rn3.C(hg8Var);
        id7 id7VarC9 = rn3.C(hg8Var);
        id7 id7VarC10 = rn3.C(y47Var);
        id7 id7VarC11 = rn3.C(ztj.a);
        p2k p2kVar = p2k.a;
        return new id7[]{id7VarC, id7VarC2, id7VarC3, id7VarC4, id7VarC5, id7VarC6, id7VarC7, id7VarC8, id7VarC9, id7VarC10, id7VarC11, rn3.C(p2kVar), rn3.C(p2kVar), rn3.C((id7) zj7VarArr[13].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        Long l;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = zgj.o;
        r2k r2kVar = null;
        buj bujVar = null;
        Integer num = null;
        Long l2 = null;
        r2k r2kVar2 = null;
        Long l3 = null;
        int i = 0;
        List list = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        Integer num2 = null;
        String str5 = null;
        boolean z = true;
        Long l4 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    l = l4;
                    z = false;
                    bujVar = bujVar;
                    str2 = str2;
                    l4 = l;
                    r2kVar = r2kVar;
                    break;
                case 0:
                    l = (Long) h13VarC.y(i9eVar, 0, hg8.a, l4);
                    i |= 1;
                    str = str;
                    bujVar = bujVar;
                    str2 = str2;
                    l4 = l;
                    r2kVar = r2kVar;
                    break;
                case 1:
                    str2 = str2;
                    str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                    i |= 2;
                    r2kVar = r2kVar;
                    str2 = str2;
                    break;
                case 2:
                    r2kVar = r2kVar;
                    str2 = (String) h13VarC.y(i9eVar, 2, ocg.a, str2);
                    i |= 4;
                    str = str;
                    r2kVar = r2kVar;
                    break;
                case 3:
                    str3 = (String) h13VarC.y(i9eVar, 3, ocg.a, str3);
                    i |= 8;
                    str = str;
                    str2 = str2;
                    break;
                case 4:
                    str4 = (String) h13VarC.y(i9eVar, 4, ocg.a, str4);
                    i |= 16;
                    str = str;
                    str2 = str2;
                    break;
                case 5:
                    num2 = (Integer) h13VarC.y(i9eVar, 5, y47.a, num2);
                    i |= 32;
                    str = str;
                    str2 = str2;
                    break;
                case 6:
                    str5 = (String) h13VarC.y(i9eVar, 6, ocg.a, str5);
                    i |= 64;
                    str = str;
                    str2 = str2;
                    break;
                case 7:
                    l3 = (Long) h13VarC.y(i9eVar, 7, hg8.a, l3);
                    i |= 128;
                    str = str;
                    str2 = str2;
                    break;
                case 8:
                    l2 = (Long) h13VarC.y(i9eVar, 8, hg8.a, l2);
                    i |= 256;
                    str = str;
                    str2 = str2;
                    break;
                case 9:
                    num = (Integer) h13VarC.y(i9eVar, 9, y47.a, num);
                    i |= 512;
                    str = str;
                    str2 = str2;
                    break;
                case 10:
                    bujVar = (buj) h13VarC.y(i9eVar, 10, ztj.a, bujVar);
                    i |= 1024;
                    str = str;
                    str2 = str2;
                    break;
                case 11:
                    r2kVar = (r2k) h13VarC.y(i9eVar, 11, p2k.a, r2kVar);
                    i |= 2048;
                    str = str;
                    str2 = str2;
                    break;
                case 12:
                    r2kVar2 = (r2k) h13VarC.y(i9eVar, 12, p2k.a, r2kVar2);
                    i |= 4096;
                    str = str;
                    str2 = str2;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    list = (List) h13VarC.y(i9eVar, 13, (id7) zj7VarArr[13].getValue(), list);
                    i |= 8192;
                    str = str;
                    str2 = str2;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        r2k r2kVar3 = r2kVar;
        Long l5 = l4;
        h13VarC.a(i9eVar);
        return new zgj(i, l5, str, str2, str3, str4, num2, str5, l3, l2, num, bujVar, r2kVar3, r2kVar2, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        zgj zgjVar = (zgj) obj;
        zgjVar.getClass();
        List list = zgjVar.n;
        r2k r2kVar = zgjVar.m;
        r2k r2kVar2 = zgjVar.l;
        buj bujVar = zgjVar.k;
        Integer num = zgjVar.j;
        Long l = zgjVar.i;
        Long l2 = zgjVar.h;
        String str = zgjVar.g;
        Integer num2 = zgjVar.f;
        String str2 = zgjVar.e;
        String str3 = zgjVar.d;
        String str4 = zgjVar.c;
        String str5 = zgjVar.b;
        Long l3 = zgjVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = zgj.o;
        if (i13VarC.f(i9eVar) || l3 != null) {
            i13VarC.z(i9eVar, 0, hg8.a, l3);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 5, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 6, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || l2 != null) {
            i13VarC.z(i9eVar, 7, hg8.a, l2);
        }
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 8, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 9, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || bujVar != null) {
            i13VarC.z(i9eVar, 10, ztj.a, bujVar);
        }
        if (i13VarC.f(i9eVar) || r2kVar2 != null) {
            i13VarC.z(i9eVar, 11, p2k.a, r2kVar2);
        }
        if (i13VarC.f(i9eVar) || r2kVar != 0) {
            i13VarC.z(i9eVar, 12, p2k.a, r2kVar);
        }
        if (i13VarC.f(i9eVar) || list != 0) {
            i13VarC.z(i9eVar, 13, (id7) zj7VarArr[13].getValue(), list);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
