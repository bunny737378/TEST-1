package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class adf implements sv5 {
    public static final adf a;
    private static final i9e descriptor;

    static {
        adf adfVar = new adf();
        a = adfVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.sync.SimklListShow", adfVar, 16);
        zlbVar.l("last_watched_at", true);
        zlbVar.l("last_watched", true);
        zlbVar.l("status", true);
        zlbVar.l("user_rating", true);
        zlbVar.l("user_rated_at", true);
        zlbVar.l("added_to_watchlist_at", true);
        zlbVar.l("total_episodes_count", true);
        zlbVar.l("watched_episodes_count", true);
        zlbVar.l("anime_type", true);
        zlbVar.l("is_rewatch", true);
        zlbVar.l("rewatch_status", true);
        zlbVar.l("rewatch_id", true);
        zlbVar.l("show", true);
        zlbVar.l("seasons", true);
        zlbVar.l("anime", true);
        zlbVar.l("memo", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = cdf.q;
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        id7 id7VarC2 = rn3.C(ocgVar);
        id7 id7VarC3 = rn3.C(ocgVar);
        y47 y47Var = y47.a;
        id7 id7VarC4 = rn3.C(y47Var);
        id7 id7VarC5 = rn3.C(ocgVar);
        id7 id7VarC6 = rn3.C(ocgVar);
        id7 id7VarC7 = rn3.C(y47Var);
        id7 id7VarC8 = rn3.C(y47Var);
        id7 id7VarC9 = rn3.C(ocgVar);
        id7 id7VarC10 = rn3.C(al1.a);
        id7 id7VarC11 = rn3.C(ocgVar);
        id7 id7VarC12 = rn3.C(hg8.a);
        ddf ddfVar = ddf.a;
        return new id7[]{id7VarC, id7VarC2, id7VarC3, id7VarC4, id7VarC5, id7VarC6, id7VarC7, id7VarC8, id7VarC9, id7VarC10, id7VarC11, id7VarC12, rn3.C(ddfVar), rn3.C((id7) zj7VarArr[13].getValue()), rn3.C(ddfVar), rn3.C(gff.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        String str;
        Integer num;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = cdf.q;
        Long l = null;
        String str2 = null;
        Boolean bool = null;
        String str3 = null;
        fdf fdfVar = null;
        Integer num2 = null;
        int i = 0;
        List list = null;
        fdf fdfVar2 = null;
        iff iffVar = null;
        Integer num3 = null;
        String str4 = null;
        String str5 = null;
        Integer num4 = null;
        boolean z = true;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    str = str6;
                    z = false;
                    str2 = str2;
                    str4 = str4;
                    str6 = str;
                    l = l;
                    break;
                case 0:
                    str = (String) h13VarC.y(i9eVar, 0, ocg.a, str6);
                    i |= 1;
                    str2 = str2;
                    num3 = num3;
                    str4 = str4;
                    str6 = str;
                    l = l;
                    break;
                case 1:
                    num = num3;
                    str7 = (String) h13VarC.y(i9eVar, 1, ocg.a, str7);
                    i |= 2;
                    str8 = str8;
                    num3 = num;
                    str4 = str4;
                    l = l;
                    break;
                case 2:
                    num = num3;
                    str8 = (String) h13VarC.y(i9eVar, 2, ocg.a, str8);
                    i |= 4;
                    num3 = num;
                    str4 = str4;
                    l = l;
                    break;
                case 3:
                    l = l;
                    str4 = str4;
                    num3 = (Integer) h13VarC.y(i9eVar, 3, y47.a, num3);
                    i |= 8;
                    str4 = str4;
                    l = l;
                    break;
                case 4:
                    l = l;
                    str4 = (String) h13VarC.y(i9eVar, 4, ocg.a, str4);
                    i |= 16;
                    num3 = num3;
                    l = l;
                    break;
                case 5:
                    str5 = (String) h13VarC.y(i9eVar, 5, ocg.a, str5);
                    i |= 32;
                    num3 = num3;
                    str4 = str4;
                    break;
                case 6:
                    num4 = (Integer) h13VarC.y(i9eVar, 6, y47.a, num4);
                    i |= 64;
                    num3 = num3;
                    str4 = str4;
                    break;
                case 7:
                    num2 = (Integer) h13VarC.y(i9eVar, 7, y47.a, num2);
                    i |= 128;
                    num3 = num3;
                    str4 = str4;
                    break;
                case 8:
                    str3 = (String) h13VarC.y(i9eVar, 8, ocg.a, str3);
                    i |= 256;
                    num3 = num3;
                    str4 = str4;
                    break;
                case 9:
                    bool = (Boolean) h13VarC.y(i9eVar, 9, al1.a, bool);
                    i |= 512;
                    num3 = num3;
                    str4 = str4;
                    break;
                case 10:
                    str2 = (String) h13VarC.y(i9eVar, 10, ocg.a, str2);
                    i |= 1024;
                    num3 = num3;
                    str4 = str4;
                    break;
                case 11:
                    l = (Long) h13VarC.y(i9eVar, 11, hg8.a, l);
                    i |= 2048;
                    num3 = num3;
                    str4 = str4;
                    break;
                case 12:
                    fdfVar = (fdf) h13VarC.y(i9eVar, 12, ddf.a, fdfVar);
                    i |= 4096;
                    num3 = num3;
                    str4 = str4;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    list = (List) h13VarC.y(i9eVar, 13, (id7) zj7VarArr[13].getValue(), list);
                    i |= 8192;
                    num3 = num3;
                    str4 = str4;
                    break;
                case 14:
                    fdfVar2 = (fdf) h13VarC.y(i9eVar, 14, ddf.a, fdfVar2);
                    i |= 16384;
                    num3 = num3;
                    str4 = str4;
                    break;
                case 15:
                    iffVar = (iff) h13VarC.y(i9eVar, 15, gff.a, iffVar);
                    i |= 32768;
                    num3 = num3;
                    str4 = str4;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        Long l2 = l;
        String str9 = str4;
        String str10 = str6;
        String str11 = str7;
        String str12 = str8;
        h13VarC.a(i9eVar);
        return new cdf(i, str10, str11, str12, num3, str9, str5, num4, num2, str3, bool, str2, l2, fdfVar, list, fdfVar2, iffVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        cdf cdfVar = (cdf) obj;
        cdfVar.getClass();
        iff iffVar = cdfVar.p;
        fdf fdfVar = cdfVar.o;
        List list = cdfVar.n;
        fdf fdfVar2 = cdfVar.m;
        Long l = cdfVar.l;
        String str = cdfVar.k;
        Boolean bool = cdfVar.j;
        String str2 = cdfVar.i;
        Integer num = cdfVar.h;
        Integer num2 = cdfVar.g;
        String str3 = cdfVar.f;
        String str4 = cdfVar.e;
        Integer num3 = cdfVar.d;
        String str5 = cdfVar.c;
        String str6 = cdfVar.b;
        String str7 = cdfVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = cdf.q;
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str7);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 3, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 6, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 7, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 8, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 9, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 10, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 11, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || fdfVar2 != 0) {
            i13VarC.z(i9eVar, 12, ddf.a, fdfVar2);
        }
        if (i13VarC.f(i9eVar) || list != 0) {
            i13VarC.z(i9eVar, 13, (id7) zj7VarArr[13].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || fdfVar != null) {
            i13VarC.z(i9eVar, 14, ddf.a, fdfVar);
        }
        if (i13VarC.f(i9eVar) || iffVar != null) {
            i13VarC.z(i9eVar, 15, gff.a, iffVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
