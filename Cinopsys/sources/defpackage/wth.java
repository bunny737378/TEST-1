package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wth implements sv5 {
    public static final wth a;
    private static final i9e descriptor;

    static {
        wth wthVar = new wth();
        a = wthVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktComment", wthVar, 16);
        zlbVar.l("id", true);
        zlbVar.l("comment", true);
        zlbVar.l("spoiler", true);
        zlbVar.l("review", true);
        zlbVar.l("parent_id", true);
        zlbVar.l("created_at", true);
        zlbVar.l("updated_at", true);
        zlbVar.l("replies", true);
        zlbVar.l("likes", true);
        zlbVar.l("user_rating", true);
        zlbVar.l("language", true);
        zlbVar.l("user_stats", true);
        zlbVar.l("user", true);
        zlbVar.l("gif", true);
        zlbVar.l("hidden", true);
        zlbVar.l("source", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        id7 id7VarC2 = rn3.C(ocgVar);
        y47 y47Var = y47.a;
        id7 id7VarC3 = rn3.C(y47Var);
        id7 id7VarC4 = rn3.C(ocgVar);
        id7 id7VarC5 = rn3.C(evh.a);
        id7 id7VarC6 = rn3.C(mei.a);
        id7 id7VarC7 = rn3.C(cuh.a);
        id7 id7VarC8 = rn3.C(ocgVar);
        hg8 hg8Var = hg8.a;
        al1 al1Var = al1.a;
        return new id7[]{hg8Var, ocgVar, al1Var, al1Var, hg8Var, id7VarC, id7VarC2, y47Var, y47Var, id7VarC3, id7VarC4, id7VarC5, id7VarC6, id7VarC7, al1Var, id7VarC8};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        long jE = 0;
        long jE2 = 0;
        gvh gvhVar = null;
        String str = null;
        oei oeiVar = null;
        String str2 = null;
        Integer num = null;
        String str3 = null;
        int i = 0;
        euh euhVar = null;
        String str4 = null;
        String strO = null;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = true;
        int iT = 0;
        int iT2 = 0;
        boolean z4 = false;
        while (z3) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = z;
                    z3 = false;
                    z = z;
                    break;
                case 0:
                    jE2 = h13VarC.E(i9eVar, 0);
                    i |= 1;
                    strO = strO;
                    z = z;
                    break;
                case 1:
                    z = z;
                    i |= 2;
                    strO = h13VarC.o(i9eVar, 1);
                    z = z;
                    break;
                case 2:
                    z = h13VarC.z(i9eVar, 2);
                    i |= 4;
                    strO = strO;
                    break;
                case 3:
                    z2 = h13VarC.z(i9eVar, 3);
                    i |= 8;
                    strO = strO;
                    break;
                case 4:
                    jE = h13VarC.E(i9eVar, 4);
                    i |= 16;
                    strO = strO;
                    break;
                case 5:
                    str2 = (String) h13VarC.y(i9eVar, 5, ocg.a, str2);
                    i |= 32;
                    strO = strO;
                    z = z;
                    break;
                case 6:
                    str3 = (String) h13VarC.y(i9eVar, 6, ocg.a, str3);
                    i |= 64;
                    strO = strO;
                    z = z;
                    break;
                case 7:
                    iT = h13VarC.t(i9eVar, 7);
                    i |= 128;
                    strO = strO;
                    break;
                case 8:
                    iT2 = h13VarC.t(i9eVar, 8);
                    i |= 256;
                    strO = strO;
                    break;
                case 9:
                    num = (Integer) h13VarC.y(i9eVar, 9, y47.a, num);
                    i |= 512;
                    strO = strO;
                    z = z;
                    break;
                case 10:
                    str = (String) h13VarC.y(i9eVar, 10, ocg.a, str);
                    i |= 1024;
                    strO = strO;
                    z = z;
                    break;
                case 11:
                    gvhVar = (gvh) h13VarC.y(i9eVar, 11, evh.a, gvhVar);
                    i |= 2048;
                    strO = strO;
                    z = z;
                    break;
                case 12:
                    oeiVar = (oei) h13VarC.y(i9eVar, 12, mei.a, oeiVar);
                    i |= 4096;
                    strO = strO;
                    z = z;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    euhVar = (euh) h13VarC.y(i9eVar, 13, cuh.a, euhVar);
                    i |= 8192;
                    strO = strO;
                    z = z;
                    break;
                case 14:
                    z4 = h13VarC.z(i9eVar, 14);
                    i |= 16384;
                    strO = strO;
                    break;
                case 15:
                    str4 = (String) h13VarC.y(i9eVar, 15, ocg.a, str4);
                    i |= 32768;
                    strO = strO;
                    z = z;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new yth(i, jE2, strO, z, z2, jE, str2, str3, iT, iT2, num, str, gvhVar, oeiVar, euhVar, z4, str4);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        yth ythVar = (yth) obj;
        ythVar.getClass();
        String str = ythVar.p;
        boolean z = ythVar.o;
        euh euhVar = ythVar.n;
        oei oeiVar = ythVar.m;
        gvh gvhVar = ythVar.l;
        String str2 = ythVar.k;
        Integer num = ythVar.j;
        int i = ythVar.i;
        int i2 = ythVar.h;
        String str3 = ythVar.g;
        String str4 = ythVar.f;
        long j = ythVar.e;
        boolean z2 = ythVar.d;
        boolean z3 = ythVar.c;
        String str5 = ythVar.b;
        long j2 = ythVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || j2 != 0) {
            i13VarC.j(i9eVar, 0, j2);
        }
        if (i13VarC.f(i9eVar) || !e77.i(str5, "")) {
            i13VarC.w(i9eVar, 1, str5);
        }
        if (i13VarC.f(i9eVar) || z3) {
            i13VarC.n(i9eVar, 2, z3);
        }
        if (i13VarC.f(i9eVar) || z2) {
            i13VarC.n(i9eVar, 3, z2);
        }
        if (i13VarC.f(i9eVar) || j != 0) {
            i13VarC.j(i9eVar, 4, j);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 6, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || i2 != 0) {
            i13VarC.v(7, i2, i9eVar);
        }
        if (i13VarC.f(i9eVar) || i != 0) {
            i13VarC.v(8, i, i9eVar);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 9, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 10, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || gvhVar != 0) {
            i13VarC.z(i9eVar, 11, evh.a, gvhVar);
        }
        if (i13VarC.f(i9eVar) || oeiVar != null) {
            i13VarC.z(i9eVar, 12, mei.a, oeiVar);
        }
        if (i13VarC.f(i9eVar) || euhVar != null) {
            i13VarC.z(i9eVar, 13, cuh.a, euhVar);
        }
        if (i13VarC.f(i9eVar) || z) {
            i13VarC.n(i9eVar, 14, z);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 15, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
