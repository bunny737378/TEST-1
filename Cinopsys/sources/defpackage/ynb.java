package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ynb implements sv5 {
    public static final ynb a;
    private static final i9e descriptor;

    static {
        ynb ynbVar = new ynb();
        a = ynbVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.PostMediaItem", ynbVar, 16);
        zlbVar.l("rating", true);
        zlbVar.l("rated_at", true);
        zlbVar.l("collected_at", true);
        zlbVar.l("watched_at", true);
        zlbVar.l("listed_at", true);
        zlbVar.l("ids", true);
        zlbVar.l("number", true);
        zlbVar.l("season", true);
        zlbVar.l("seasons", true);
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
        zj7[] zj7VarArr = aob.q;
        y47 y47Var = y47.a;
        id7 id7VarC = rn3.C(y47Var);
        ocg ocgVar = ocg.a;
        return new id7[]{id7VarC, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(tyh.a), rn3.C(y47Var), rn3.C(y47Var), rn3.C((id7) zj7VarArr[8].getValue()), rn3.C((id7) zj7VarArr[9].getValue()), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(lq7.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        Integer num;
        String str;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = aob.q;
        String str2 = null;
        String str3 = null;
        List list = null;
        List list2 = null;
        String str4 = null;
        Integer num2 = null;
        int i = 0;
        String str5 = null;
        String str6 = null;
        Boolean bool = null;
        String str7 = null;
        String str8 = null;
        vyh vyhVar = null;
        Integer num3 = null;
        boolean z = true;
        Integer num4 = null;
        String str9 = null;
        String str10 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    num = num4;
                    z = false;
                    str3 = str3;
                    str8 = str8;
                    num4 = num;
                    str2 = str2;
                    break;
                case 0:
                    num = (Integer) h13VarC.y(i9eVar, 0, y47.a, num4);
                    i |= 1;
                    str3 = str3;
                    str7 = str7;
                    str8 = str8;
                    num4 = num;
                    str2 = str2;
                    break;
                case 1:
                    str = str7;
                    str9 = (String) h13VarC.y(i9eVar, 1, ocg.a, str9);
                    i |= 2;
                    str10 = str10;
                    str7 = str;
                    str8 = str8;
                    str2 = str2;
                    break;
                case 2:
                    str = str7;
                    str10 = (String) h13VarC.y(i9eVar, 2, ocg.a, str10);
                    i |= 4;
                    str7 = str;
                    str8 = str8;
                    str2 = str2;
                    break;
                case 3:
                    str2 = str2;
                    str8 = str8;
                    str7 = (String) h13VarC.y(i9eVar, 3, ocg.a, str7);
                    i |= 8;
                    str8 = str8;
                    str2 = str2;
                    break;
                case 4:
                    str2 = str2;
                    str8 = (String) h13VarC.y(i9eVar, 4, ocg.a, str8);
                    i |= 16;
                    str7 = str7;
                    str2 = str2;
                    break;
                case 5:
                    vyhVar = (vyh) h13VarC.y(i9eVar, 5, tyh.a, vyhVar);
                    i |= 32;
                    str7 = str7;
                    str8 = str8;
                    break;
                case 6:
                    num3 = (Integer) h13VarC.y(i9eVar, 6, y47.a, num3);
                    i |= 64;
                    str7 = str7;
                    str8 = str8;
                    break;
                case 7:
                    num2 = (Integer) h13VarC.y(i9eVar, 7, y47.a, num2);
                    i |= 128;
                    str7 = str7;
                    str8 = str8;
                    break;
                case 8:
                    list2 = (List) h13VarC.y(i9eVar, 8, (id7) zj7VarArr[8].getValue(), list2);
                    i |= 256;
                    str7 = str7;
                    str8 = str8;
                    break;
                case 9:
                    list = (List) h13VarC.y(i9eVar, 9, (id7) zj7VarArr[9].getValue(), list);
                    i |= 512;
                    str7 = str7;
                    str8 = str8;
                    break;
                case 10:
                    str3 = (String) h13VarC.y(i9eVar, 10, ocg.a, str3);
                    i |= 1024;
                    str7 = str7;
                    str8 = str8;
                    break;
                case 11:
                    str2 = (String) h13VarC.y(i9eVar, 11, ocg.a, str2);
                    i |= 2048;
                    str7 = str7;
                    str8 = str8;
                    break;
                case 12:
                    str4 = (String) h13VarC.y(i9eVar, 12, ocg.a, str4);
                    i |= 4096;
                    str7 = str7;
                    str8 = str8;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    str5 = (String) h13VarC.y(i9eVar, 13, ocg.a, str5);
                    i |= 8192;
                    str7 = str7;
                    str8 = str8;
                    break;
                case 14:
                    str6 = (String) h13VarC.y(i9eVar, 14, ocg.a, str6);
                    i |= 16384;
                    str7 = str7;
                    str8 = str8;
                    break;
                case 15:
                    bool = (Boolean) h13VarC.y(i9eVar, 15, lq7.a, bool);
                    i |= 32768;
                    str7 = str7;
                    str8 = str8;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        String str11 = str2;
        String str12 = str8;
        Integer num5 = num4;
        String str13 = str9;
        String str14 = str10;
        h13VarC.a(i9eVar);
        return new aob(i, num5, str13, str14, str7, str12, vyhVar, num3, num2, list2, list, str3, str11, str4, str5, str6, bool);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        aob aobVar = (aob) obj;
        aobVar.getClass();
        Boolean bool = aobVar.p;
        String str = aobVar.o;
        String str2 = aobVar.n;
        String str3 = aobVar.m;
        String str4 = aobVar.l;
        String str5 = aobVar.k;
        List list = aobVar.j;
        List list2 = aobVar.i;
        Integer num = aobVar.h;
        Integer num2 = aobVar.g;
        vyh vyhVar = aobVar.f;
        String str6 = aobVar.e;
        String str7 = aobVar.d;
        String str8 = aobVar.c;
        String str9 = aobVar.b;
        Integer num3 = aobVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = aob.q;
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 0, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || str9 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str9);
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
        if (i13VarC.f(i9eVar) || vyhVar != null) {
            i13VarC.z(i9eVar, 5, tyh.a, vyhVar);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 6, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 7, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || list2 != null) {
            i13VarC.z(i9eVar, 8, (id7) zj7VarArr[8].getValue(), list2);
        }
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 9, (id7) zj7VarArr[9].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 10, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 11, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != 0) {
            i13VarC.z(i9eVar, 12, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != 0) {
            i13VarC.z(i9eVar, 13, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 14, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 15, lq7.a, bool);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
