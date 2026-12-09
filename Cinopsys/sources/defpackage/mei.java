package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mei implements sv5 {
    public static final mei a;
    private static final i9e descriptor;

    static {
        mei meiVar = new mei();
        a = meiVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktUser", meiVar, 17);
        zlbVar.l("username", false);
        zlbVar.l("private", true);
        zlbVar.l("deleted", true);
        zlbVar.l("name", true);
        zlbVar.l("vip", true);
        zlbVar.l("vip_ep", true);
        zlbVar.l("director", true);
        zlbVar.l("ids", true);
        zlbVar.l("images", true);
        zlbVar.l("joined_at", true);
        zlbVar.l("location", true);
        zlbVar.l("about", true);
        zlbVar.l("gender", true);
        zlbVar.l("age", true);
        zlbVar.l("vip_og", true);
        zlbVar.l("vip_years", true);
        zlbVar.l("vip_cover_image", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        id7 id7VarC2 = rn3.C(pei.a);
        id7 id7VarC3 = rn3.C(sei.a);
        id7 id7VarC4 = rn3.C(ocgVar);
        id7 id7VarC5 = rn3.C(ocgVar);
        id7 id7VarC6 = rn3.C(ocgVar);
        id7 id7VarC7 = rn3.C(ocgVar);
        y47 y47Var = y47.a;
        id7 id7VarC8 = rn3.C(y47Var);
        id7 id7VarC9 = rn3.C(y47Var);
        id7 id7VarC10 = rn3.C(ocgVar);
        al1 al1Var = al1.a;
        return new id7[]{ocgVar, al1Var, al1Var, id7VarC, al1Var, al1Var, al1Var, id7VarC2, id7VarC3, id7VarC4, id7VarC5, id7VarC6, id7VarC7, id7VarC8, al1Var, id7VarC9, id7VarC10};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        int i;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        uei ueiVar = null;
        int i2 = 0;
        Integer num = null;
        Integer num2 = null;
        String str5 = null;
        String str6 = null;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        rei reiVar = null;
        boolean z4 = true;
        String strO = null;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        while (z4) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z2 = z2;
                    z4 = false;
                    z2 = z2;
                    break;
                case 0:
                    z = z;
                    z2 = z2;
                    strO = h13VarC.o(i9eVar, 0);
                    i2 |= 1;
                    z = z;
                    z2 = z2;
                    break;
                case 1:
                    z5 = h13VarC.z(i9eVar, 1);
                    i2 |= 2;
                    z = z;
                    break;
                case 2:
                    z6 = h13VarC.z(i9eVar, 2);
                    i2 |= 4;
                    z = z;
                    break;
                case 3:
                    z = z;
                    z2 = z2;
                    str6 = (String) h13VarC.y(i9eVar, 3, ocg.a, str6);
                    i2 |= 8;
                    z = z;
                    z2 = z2;
                    break;
                case 4:
                    z = h13VarC.z(i9eVar, 4);
                    i2 |= 16;
                    break;
                case 5:
                    z2 = h13VarC.z(i9eVar, 5);
                    i2 |= 32;
                    z = z;
                    break;
                case 6:
                    z3 = h13VarC.z(i9eVar, 6);
                    i2 |= 64;
                    z = z;
                    break;
                case 7:
                    z = z;
                    z2 = z2;
                    reiVar = (rei) h13VarC.y(i9eVar, 7, pei.a, reiVar);
                    i2 |= 128;
                    z = z;
                    z2 = z2;
                    break;
                case 8:
                    z = z;
                    z2 = z2;
                    ueiVar = (uei) h13VarC.y(i9eVar, 8, sei.a, ueiVar);
                    i2 |= 256;
                    z = z;
                    z2 = z2;
                    break;
                case 9:
                    z = z;
                    z2 = z2;
                    str3 = (String) h13VarC.y(i9eVar, 9, ocg.a, str3);
                    i2 |= 512;
                    z = z;
                    z2 = z2;
                    break;
                case 10:
                    z = z;
                    z2 = z2;
                    str2 = (String) h13VarC.y(i9eVar, 10, ocg.a, str2);
                    i2 |= 1024;
                    z = z;
                    z2 = z2;
                    break;
                case 11:
                    z = z;
                    z2 = z2;
                    str = (String) h13VarC.y(i9eVar, 11, ocg.a, str);
                    i2 |= 2048;
                    z = z;
                    z2 = z2;
                    break;
                case 12:
                    z = z;
                    z2 = z2;
                    str4 = (String) h13VarC.y(i9eVar, 12, ocg.a, str4);
                    i2 |= 4096;
                    z = z;
                    z2 = z2;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    z = z;
                    z2 = z2;
                    num = (Integer) h13VarC.y(i9eVar, 13, y47.a, num);
                    i2 |= 8192;
                    z = z;
                    z2 = z2;
                    break;
                case 14:
                    z7 = h13VarC.z(i9eVar, 14);
                    i2 |= 16384;
                    z = z;
                    break;
                case 15:
                    num2 = (Integer) h13VarC.y(i9eVar, 15, y47.a, num2);
                    i = 32768;
                    i2 |= i;
                    z = z;
                    z2 = z2;
                    break;
                case 16:
                    str5 = (String) h13VarC.y(i9eVar, 16, ocg.a, str5);
                    i = 65536;
                    i2 |= i;
                    z = z;
                    z2 = z2;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new oei(i2, strO, z5, z6, str6, z, z2, z3, reiVar, ueiVar, str3, str2, str, str4, num, z7, num2, str5);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        oei oeiVar = (oei) obj;
        oeiVar.getClass();
        String str = oeiVar.q;
        Integer num = oeiVar.p;
        boolean z = oeiVar.o;
        Integer num2 = oeiVar.n;
        String str2 = oeiVar.m;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str3 = oeiVar.a;
        String str4 = oeiVar.l;
        String str5 = oeiVar.k;
        String str6 = oeiVar.j;
        uei ueiVar = oeiVar.i;
        rei reiVar = oeiVar.h;
        boolean z2 = oeiVar.g;
        boolean z3 = oeiVar.f;
        boolean z4 = oeiVar.e;
        String str7 = oeiVar.d;
        boolean z5 = oeiVar.c;
        boolean z6 = oeiVar.b;
        i13VarC.w(i9eVar, 0, str3);
        if (i13VarC.f(i9eVar) || z6) {
            i13VarC.n(i9eVar, 1, z6);
        }
        if (i13VarC.f(i9eVar) || z5) {
            i13VarC.n(i9eVar, 2, z5);
        }
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str7);
        }
        if (i13VarC.f(i9eVar) || z4) {
            i13VarC.n(i9eVar, 4, z4);
        }
        if (i13VarC.f(i9eVar) || z3) {
            i13VarC.n(i9eVar, 5, z3);
        }
        if (i13VarC.f(i9eVar) || z2) {
            i13VarC.n(i9eVar, 6, z2);
        }
        if (i13VarC.f(i9eVar) || reiVar != null) {
            i13VarC.z(i9eVar, 7, pei.a, reiVar);
        }
        if (i13VarC.f(i9eVar) || ueiVar != null) {
            i13VarC.z(i9eVar, 8, sei.a, ueiVar);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 9, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 10, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 11, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 12, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 13, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || z) {
            i13VarC.n(i9eVar, 14, z);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 15, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 16, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
