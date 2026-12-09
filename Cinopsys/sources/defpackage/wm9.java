package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wm9 implements sv5 {
    public static final wm9 a;
    private static final i9e descriptor;

    static {
        wm9 wm9Var = new wm9();
        a = wm9Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.data.mirror.MirrorIntent", wm9Var, 23);
        zlbVar.l("kind", false);
        zlbVar.l("source", false);
        zlbVar.l("isMovie", false);
        zlbVar.l("tmdbId", false);
        zlbVar.l("title", false);
        zlbVar.l("year", true);
        zlbVar.l("imdbId", true);
        zlbVar.l("tvdbId", true);
        zlbVar.l("set", true);
        zlbVar.l("rating", true);
        zlbVar.l("season", true);
        zlbVar.l("episode", true);
        zlbVar.l("episodeTmdbId", true);
        zlbVar.l("episodeTitle", true);
        zlbVar.l("episodeAiredAtMs", true);
        zlbVar.l("seasonTmdbId", true);
        zlbVar.l("watchedAtMs", true);
        zlbVar.l("rewatch", true);
        zlbVar.l("episodes", true);
        zlbVar.l("allPlays", true);
        zlbVar.l("note", true);
        zlbVar.l("isAnimeShow", true);
        zlbVar.l("outside", true);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = ym9.x;
        al1 al1Var = al1.a;
        y47 y47Var = y47.a;
        ocg ocgVar = ocg.a;
        hg8 hg8Var = hg8.a;
        return new id7[]{zj7VarArr[0].getValue(), zj7VarArr[1].getValue(), al1Var, y47Var, ocgVar, rn3.C(y47Var), rn3.C(ocgVar), rn3.C(y47Var), al1Var, rn3.C(te4.a), rn3.C(y47Var), rn3.C(y47Var), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(hg8Var), rn3.C(y47Var), rn3.C(hg8Var), al1Var, zj7VarArr[18].getValue(), al1Var, rn3.C(ocgVar), al1Var, al1Var};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        int i;
        bn9 bn9Var;
        String str;
        int i2;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = ym9.x;
        Integer num = null;
        Integer num2 = null;
        Integer num3 = null;
        Double d = null;
        String str2 = null;
        Integer num4 = null;
        int i3 = 0;
        List list = null;
        String str3 = null;
        Long l = null;
        Integer num5 = null;
        Long l2 = null;
        Integer num6 = null;
        String str4 = null;
        int i4 = 1;
        boolean z = false;
        boolean z2 = true;
        boolean z3 = false;
        int iT = 0;
        String strO = null;
        bn9 bn9Var2 = null;
        wv0 wv0Var = null;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        while (z2) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    bn9Var = bn9Var2;
                    z2 = false;
                    num2 = num2;
                    str4 = str4;
                    i4 = 1;
                    bn9Var2 = bn9Var;
                    num = num;
                    break;
                case 0:
                    bn9Var = (bn9) h13VarC.s(i9eVar, 0, (id7) zj7VarArr[0].getValue(), bn9Var2);
                    i3 |= 1;
                    num2 = num2;
                    num6 = num6;
                    str4 = str4;
                    i4 = 1;
                    bn9Var2 = bn9Var;
                    num = num;
                    break;
                case 1:
                    str = str4;
                    wv0Var = (wv0) h13VarC.s(i9eVar, i4, (id7) zj7VarArr[i4].getValue(), wv0Var);
                    i3 |= 2;
                    num6 = num6;
                    str4 = str;
                    num = num;
                    break;
                case 2:
                    z3 = h13VarC.z(i9eVar, 2);
                    i3 |= 4;
                    num6 = num6;
                    num = num;
                    break;
                case 3:
                    iT = h13VarC.t(i9eVar, 3);
                    i3 |= 8;
                    num6 = num6;
                    num = num;
                    break;
                case 4:
                    strO = h13VarC.o(i9eVar, 4);
                    i3 |= 16;
                    num6 = num6;
                    num = num;
                    break;
                case 5:
                    str = str4;
                    num6 = (Integer) h13VarC.y(i9eVar, 5, y47.a, num6);
                    i3 |= 32;
                    str4 = str;
                    num = num;
                    break;
                case 6:
                    num = num;
                    str4 = (String) h13VarC.y(i9eVar, 6, ocg.a, str4);
                    i3 |= 64;
                    num6 = num6;
                    num = num;
                    break;
                case 7:
                    num6 = num6;
                    str4 = str4;
                    num4 = (Integer) h13VarC.y(i9eVar, 7, y47.a, num4);
                    i3 |= 128;
                    num6 = num6;
                    str4 = str4;
                    break;
                case 8:
                    num6 = num6;
                    z = h13VarC.z(i9eVar, 8);
                    i3 |= 256;
                    num6 = num6;
                    break;
                case 9:
                    num6 = num6;
                    str4 = str4;
                    d = (Double) h13VarC.y(i9eVar, 9, te4.a, d);
                    i3 |= 512;
                    num6 = num6;
                    str4 = str4;
                    break;
                case 10:
                    num6 = num6;
                    str4 = str4;
                    num3 = (Integer) h13VarC.y(i9eVar, 10, y47.a, num3);
                    i3 |= 1024;
                    num6 = num6;
                    str4 = str4;
                    break;
                case 11:
                    num6 = num6;
                    str4 = str4;
                    num2 = (Integer) h13VarC.y(i9eVar, 11, y47.a, num2);
                    i3 |= 2048;
                    num6 = num6;
                    str4 = str4;
                    break;
                case 12:
                    num6 = num6;
                    str4 = str4;
                    num = (Integer) h13VarC.y(i9eVar, 12, y47.a, num);
                    i3 |= 4096;
                    num6 = num6;
                    str4 = str4;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    num6 = num6;
                    str4 = str4;
                    str2 = (String) h13VarC.y(i9eVar, 13, ocg.a, str2);
                    i3 |= 8192;
                    num6 = num6;
                    str4 = str4;
                    break;
                case 14:
                    num6 = num6;
                    str4 = str4;
                    l = (Long) h13VarC.y(i9eVar, 14, hg8.a, l);
                    i3 |= 16384;
                    num6 = num6;
                    str4 = str4;
                    break;
                case 15:
                    num5 = (Integer) h13VarC.y(i9eVar, 15, y47.a, num5);
                    i2 = 32768;
                    i3 |= i2;
                    num6 = num6;
                    str4 = str4;
                    break;
                case 16:
                    l2 = (Long) h13VarC.y(i9eVar, 16, hg8.a, l2);
                    i2 = 65536;
                    i3 |= i2;
                    num6 = num6;
                    str4 = str4;
                    break;
                case 17:
                    z4 = h13VarC.z(i9eVar, 17);
                    i = 131072;
                    i3 |= i;
                    num6 = num6;
                    break;
                case 18:
                    list = (List) h13VarC.s(i9eVar, 18, (id7) zj7VarArr[18].getValue(), list);
                    i2 = 262144;
                    i3 |= i2;
                    num6 = num6;
                    str4 = str4;
                    break;
                case 19:
                    z5 = h13VarC.z(i9eVar, 19);
                    i = 524288;
                    i3 |= i;
                    num6 = num6;
                    break;
                case 20:
                    str3 = (String) h13VarC.y(i9eVar, 20, ocg.a, str3);
                    i2 = 1048576;
                    i3 |= i2;
                    num6 = num6;
                    str4 = str4;
                    break;
                case 21:
                    z6 = h13VarC.z(i9eVar, 21);
                    i = 2097152;
                    i3 |= i;
                    num6 = num6;
                    break;
                case 22:
                    z7 = h13VarC.z(i9eVar, 22);
                    i = 4194304;
                    i3 |= i;
                    num6 = num6;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        Integer num7 = num;
        String str5 = str4;
        bn9 bn9Var3 = bn9Var2;
        wv0 wv0Var2 = wv0Var;
        h13VarC.a(i9eVar);
        return new ym9(i3, bn9Var3, wv0Var2, z3, iT, strO, num6, str5, num4, z, d, num3, num2, num7, str2, l, num5, l2, z4, list, z5, str3, z6, z7);
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0160  */
    /* JADX WARN: Code duplicated, block: B:67:0x016f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0180  */
    /* JADX WARN: Code duplicated, block: B:75:0x018f  */
    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        List list;
        ym9 ym9Var = (ym9) obj;
        ym9Var.getClass();
        boolean z = ym9Var.w;
        boolean z2 = ym9Var.v;
        String str = ym9Var.u;
        boolean z3 = ym9Var.t;
        List list2 = ym9Var.s;
        boolean z4 = ym9Var.r;
        Long l = ym9Var.q;
        Integer num = ym9Var.p;
        Long l2 = ym9Var.o;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = ym9.x;
        id7 id7Var = (id7) zj7VarArr[0].getValue();
        bn9 bn9Var = ym9Var.a;
        String str2 = ym9Var.n;
        Integer num2 = ym9Var.m;
        Integer num3 = ym9Var.l;
        Integer num4 = ym9Var.k;
        Double d = ym9Var.j;
        boolean z5 = ym9Var.i;
        Integer num5 = ym9Var.h;
        String str3 = ym9Var.g;
        Integer num6 = ym9Var.f;
        i13VarC.o(i9eVar, 0, id7Var, bn9Var);
        i13VarC.o(i9eVar, 1, (id7) zj7VarArr[1].getValue(), ym9Var.b);
        i13VarC.n(i9eVar, 2, ym9Var.c);
        i13VarC.v(3, ym9Var.d, i9eVar);
        i13VarC.w(i9eVar, 4, ym9Var.e);
        if (i13VarC.f(i9eVar) || num6 != null) {
            i13VarC.z(i9eVar, 5, y47.a, num6);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 6, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || num5 != null) {
            i13VarC.z(i9eVar, 7, y47.a, num5);
        }
        if (i13VarC.f(i9eVar) || !z5) {
            i13VarC.n(i9eVar, 8, z5);
        }
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 9, te4.a, d);
        }
        if (i13VarC.f(i9eVar) || num4 != null) {
            i13VarC.z(i9eVar, 10, y47.a, num4);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 11, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 12, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 13, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || l2 != null) {
            i13VarC.z(i9eVar, 14, hg8.a, l2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 15, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 16, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || z4) {
            i13VarC.n(i9eVar, 17, z4);
        }
        if (!i13VarC.f(i9eVar)) {
            list = list2;
            if (!e77.i(list, mp4.q)) {
            }
            if (i13VarC.f(i9eVar) || z3) {
                i13VarC.n(i9eVar, 19, z3);
            }
            if (i13VarC.f(i9eVar) || str != null) {
                i13VarC.z(i9eVar, 20, ocg.a, str);
            }
            if (i13VarC.f(i9eVar) || z2) {
                i13VarC.n(i9eVar, 21, z2);
            }
            if (i13VarC.f(i9eVar) || z) {
                i13VarC.n(i9eVar, 22, z);
            }
            i13VarC.a(i9eVar);
        }
        list = list2;
        i13VarC.o(i9eVar, 18, (id7) zj7VarArr[18].getValue(), list);
        if (i13VarC.f(i9eVar)) {
            i13VarC.n(i9eVar, 19, z3);
        } else {
            i13VarC.n(i9eVar, 19, z3);
        }
        if (i13VarC.f(i9eVar)) {
            i13VarC.z(i9eVar, 20, ocg.a, str);
        } else {
            i13VarC.z(i9eVar, 20, ocg.a, str);
        }
        if (i13VarC.f(i9eVar)) {
            i13VarC.n(i9eVar, 21, z2);
        } else {
            i13VarC.n(i9eVar, 21, z2);
        }
        if (i13VarC.f(i9eVar)) {
            i13VarC.n(i9eVar, 22, z);
        } else {
            i13VarC.n(i9eVar, 22, z);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
