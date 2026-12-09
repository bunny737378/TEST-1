package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nob implements sv5 {
    public static final nob a;
    private static final i9e descriptor;

    static {
        nob nobVar = new nob();
        a = nobVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.PostSeasonItem", nobVar, 12);
        zlbVar.l("number", false);
        zlbVar.l("rating", true);
        zlbVar.l("rated_at", true);
        zlbVar.l("watched_at", true);
        zlbVar.l("collected_at", true);
        zlbVar.l("episodes", true);
        zlbVar.l("media_type", true);
        zlbVar.l("resolution", true);
        zlbVar.l("hdr", true);
        zlbVar.l("audio", true);
        zlbVar.l("audio_channels", true);
        zlbVar.l("3d", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = pob.m;
        y47 y47Var = y47.a;
        id7 id7VarC = rn3.C(y47Var);
        ocg ocgVar = ocg.a;
        return new id7[]{y47Var, id7VarC, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C((id7) zj7VarArr[5].getValue()), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(lq7.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = pob.m;
        Boolean bool = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        boolean z = true;
        String str4 = null;
        int i = 0;
        int iT = 0;
        Integer num = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        List list = null;
        String str8 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    i |= 1;
                    iT = h13VarC.t(i9eVar, 0);
                    z = z;
                    continue;
                case 1:
                    num = (Integer) h13VarC.y(i9eVar, 1, y47.a, num);
                    i |= 2;
                    break;
                case 2:
                    str5 = (String) h13VarC.y(i9eVar, 2, ocg.a, str5);
                    i |= 4;
                    break;
                case 3:
                    str6 = (String) h13VarC.y(i9eVar, 3, ocg.a, str6);
                    i |= 8;
                    break;
                case 4:
                    str7 = (String) h13VarC.y(i9eVar, 4, ocg.a, str7);
                    i |= 16;
                    break;
                case 5:
                    list = (List) h13VarC.y(i9eVar, 5, (id7) zj7VarArr[5].getValue(), list);
                    i |= 32;
                    break;
                case 6:
                    str8 = (String) h13VarC.y(i9eVar, 6, ocg.a, str8);
                    i |= 64;
                    break;
                case 7:
                    str4 = (String) h13VarC.y(i9eVar, 7, ocg.a, str4);
                    i |= 128;
                    break;
                case 8:
                    str3 = (String) h13VarC.y(i9eVar, 8, ocg.a, str3);
                    i |= 256;
                    break;
                case 9:
                    str2 = (String) h13VarC.y(i9eVar, 9, ocg.a, str2);
                    i |= 512;
                    break;
                case 10:
                    str = (String) h13VarC.y(i9eVar, 10, ocg.a, str);
                    i |= 1024;
                    break;
                case 11:
                    bool = (Boolean) h13VarC.y(i9eVar, 11, lq7.a, bool);
                    i |= 2048;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
            z = z;
            iT = iT;
        }
        h13VarC.a(i9eVar);
        return new pob(i, iT, num, str5, str6, str7, list, str8, str4, str3, str2, str, bool);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        pob pobVar = (pob) obj;
        pobVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = pob.m;
        int i = pobVar.a;
        Boolean bool = pobVar.l;
        String str = pobVar.k;
        String str2 = pobVar.j;
        String str3 = pobVar.i;
        String str4 = pobVar.h;
        String str5 = pobVar.g;
        List list = pobVar.f;
        String str6 = pobVar.e;
        String str7 = pobVar.d;
        String str8 = pobVar.c;
        Integer num = pobVar.b;
        i13VarC.v(0, i, i9eVar);
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 1, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str8 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str8);
        }
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str7);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 5, (id7) zj7VarArr[5].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 6, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 7, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 8, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 9, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 10, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 11, lq7.a, bool);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
