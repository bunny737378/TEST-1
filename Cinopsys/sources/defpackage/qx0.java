package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qx0 implements sv5 {
    public static final qx0 a;
    private static final i9e descriptor;

    static {
        qx0 qx0Var = new qx0();
        a = qx0Var;
        zlb zlbVar = new zlb("paywalls", qx0Var, 39);
        zlbVar.l("id", false);
        zlbVar.l("version", false);
        zlbVar.l("type", false);
        zlbVar.l("app_user_id", false);
        zlbVar.l("session_id", false);
        zlbVar.l("offering_id", false);
        zlbVar.l("paywall_id", false);
        zlbVar.l("paywall_revision", false);
        zlbVar.l("timestamp", false);
        zlbVar.l("display_mode", false);
        zlbVar.l("dark_mode", false);
        zlbVar.l("locale", false);
        zlbVar.l("workflow_id", true);
        zlbVar.l("presented_offering_context", true);
        zlbVar.l("exit_offer_type", true);
        zlbVar.l("exit_offering_id", true);
        zlbVar.l("package_id", true);
        zlbVar.l("product_id", true);
        zlbVar.l("error_code", true);
        zlbVar.l("error_message", true);
        zlbVar.l("component_type", true);
        zlbVar.l("component_name", true);
        zlbVar.l("component_value", true);
        zlbVar.l("component_url", true);
        zlbVar.l("origin_index", true);
        zlbVar.l("destination_index", true);
        zlbVar.l("origin_context_name", true);
        zlbVar.l("destination_context_name", true);
        zlbVar.l("default_index", true);
        zlbVar.l("origin_package_id", true);
        zlbVar.l("destination_package_id", true);
        zlbVar.l("default_package_id", true);
        zlbVar.l("origin_product_id", true);
        zlbVar.l("destination_product_id", true);
        zlbVar.l("default_product_id", true);
        zlbVar.l("current_package_id", true);
        zlbVar.l("resulting_package_id", true);
        zlbVar.l("current_product_id", true);
        zlbVar.l("resulting_product_id", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        y47 y47Var = y47.a;
        return new id7[]{ocgVar, y47Var, ocgVar, ocgVar, ocgVar, ocgVar, rn3.C(ocgVar), y47Var, hg8.a, ocgVar, al1.a, ocgVar, rn3.C(ocgVar), rn3.C(tx0.a), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        int i;
        int i2;
        int i3;
        int i4;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        long jE = 0;
        String str = null;
        Integer num = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        Integer num2 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        int iT = 0;
        String strO = null;
        boolean z = false;
        String strO2 = null;
        boolean z2 = true;
        int i5 = 0;
        String strO3 = null;
        int iT2 = 0;
        String strO4 = null;
        String strO5 = null;
        String strO6 = null;
        String strO7 = null;
        String str13 = null;
        String str14 = null;
        vx0 vx0Var = null;
        int i6 = 0;
        String str15 = null;
        String str16 = null;
        String str17 = null;
        String str18 = null;
        Integer num3 = null;
        String str19 = null;
        String str20 = null;
        String str21 = null;
        String str22 = null;
        String str23 = null;
        Integer num4 = null;
        while (z2) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    i = i6;
                    z2 = false;
                    num = num;
                    str15 = str15;
                    i6 = i;
                    str2 = str2;
                    num2 = num2;
                    str = str;
                    break;
                case 0:
                    i = i6 | 1;
                    strO3 = h13VarC.o(i9eVar, 0);
                    num = num;
                    str15 = str15;
                    i6 = i;
                    str2 = str2;
                    num2 = num2;
                    str = str;
                    break;
                case 1:
                    i = i6 | 2;
                    iT2 = h13VarC.t(i9eVar, 1);
                    num = num;
                    str15 = str15;
                    i6 = i;
                    str2 = str2;
                    num2 = num2;
                    str = str;
                    break;
                case 2:
                    i = i6 | 4;
                    strO4 = h13VarC.o(i9eVar, 2);
                    num = num;
                    str15 = str15;
                    i6 = i;
                    str2 = str2;
                    num2 = num2;
                    str = str;
                    break;
                case 3:
                    i = i6 | 8;
                    strO5 = h13VarC.o(i9eVar, 3);
                    num = num;
                    str15 = str15;
                    i6 = i;
                    str2 = str2;
                    num2 = num2;
                    str = str;
                    break;
                case 4:
                    i = i6 | 16;
                    strO6 = h13VarC.o(i9eVar, 4);
                    num = num;
                    str15 = str15;
                    i6 = i;
                    str2 = str2;
                    num2 = num2;
                    str = str;
                    break;
                case 5:
                    i = i6 | 32;
                    strO7 = h13VarC.o(i9eVar, 5);
                    num = num;
                    str15 = str15;
                    i6 = i;
                    str2 = str2;
                    num2 = num2;
                    str = str;
                    break;
                case 6:
                    str = str;
                    str2 = str2;
                    num2 = num2;
                    int i7 = i6;
                    i6 = i7 | 64;
                    num = num;
                    str15 = str15;
                    str13 = (String) h13VarC.y(i9eVar, 6, ocg.a, str13);
                    str2 = str2;
                    num2 = num2;
                    str = str;
                    break;
                case 7:
                    iT = h13VarC.t(i9eVar, 7);
                    i2 = i6 | 128;
                    num = num;
                    str2 = str2;
                    str15 = str15;
                    i6 = i2;
                    num2 = num2;
                    str = str;
                    break;
                case 8:
                    jE = h13VarC.E(i9eVar, 8);
                    i2 = i6 | 256;
                    num = num;
                    str2 = str2;
                    str15 = str15;
                    i6 = i2;
                    num2 = num2;
                    str = str;
                    break;
                case 9:
                    strO = h13VarC.o(i9eVar, 9);
                    i2 = i6 | 512;
                    num = num;
                    str2 = str2;
                    str15 = str15;
                    i6 = i2;
                    num2 = num2;
                    str = str;
                    break;
                case 10:
                    z = h13VarC.z(i9eVar, 10);
                    i2 = i6 | 1024;
                    num = num;
                    str2 = str2;
                    str15 = str15;
                    i6 = i2;
                    num2 = num2;
                    str = str;
                    break;
                case 11:
                    strO2 = h13VarC.o(i9eVar, 11);
                    i2 = i6 | 2048;
                    num = num;
                    str2 = str2;
                    str15 = str15;
                    i6 = i2;
                    num2 = num2;
                    str = str;
                    break;
                case 12:
                    i2 = i6 | 4096;
                    str14 = (String) h13VarC.y(i9eVar, 12, ocg.a, str14);
                    num = num;
                    str2 = str2;
                    str15 = str15;
                    i6 = i2;
                    num2 = num2;
                    str = str;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    str = str;
                    str2 = str2;
                    num2 = num2;
                    i6 |= 8192;
                    num = num;
                    str15 = str15;
                    vx0Var = (vx0) h13VarC.y(i9eVar, 13, tx0.a, vx0Var);
                    str2 = str2;
                    num2 = num2;
                    str = str;
                    break;
                case 14:
                    str = str;
                    str2 = str2;
                    num2 = num2;
                    i = i6 | 16384;
                    str15 = (String) h13VarC.y(i9eVar, 14, ocg.a, str15);
                    i6 = i;
                    str2 = str2;
                    num2 = num2;
                    str = str;
                    break;
                case 15:
                    str = str;
                    str2 = str2;
                    num2 = num2;
                    i = i6 | 32768;
                    str16 = (String) h13VarC.y(i9eVar, 15, ocg.a, str16);
                    i6 = i;
                    str2 = str2;
                    num2 = num2;
                    str = str;
                    break;
                case 16:
                    str = str;
                    str2 = str2;
                    num2 = num2;
                    i = i6 | 65536;
                    str17 = (String) h13VarC.y(i9eVar, 16, ocg.a, str17);
                    i6 = i;
                    str2 = str2;
                    num2 = num2;
                    str = str;
                    break;
                case 17:
                    str = str;
                    str2 = str2;
                    num2 = num2;
                    i = i6 | 131072;
                    str18 = (String) h13VarC.y(i9eVar, 17, ocg.a, str18);
                    i6 = i;
                    str2 = str2;
                    num2 = num2;
                    str = str;
                    break;
                case 18:
                    str = str;
                    str2 = str2;
                    num2 = num2;
                    i = i6 | 262144;
                    num3 = (Integer) h13VarC.y(i9eVar, 18, y47.a, num3);
                    i6 = i;
                    str2 = str2;
                    num2 = num2;
                    str = str;
                    break;
                case 19:
                    str = str;
                    str2 = str2;
                    num2 = num2;
                    i = i6 | 524288;
                    str19 = (String) h13VarC.y(i9eVar, 19, ocg.a, str19);
                    i6 = i;
                    str2 = str2;
                    num2 = num2;
                    str = str;
                    break;
                case 20:
                    str = str;
                    str2 = str2;
                    num2 = num2;
                    i = i6 | 1048576;
                    str20 = (String) h13VarC.y(i9eVar, 20, ocg.a, str20);
                    i6 = i;
                    str2 = str2;
                    num2 = num2;
                    str = str;
                    break;
                case 21:
                    str = str;
                    str2 = str2;
                    num2 = num2;
                    i = i6 | 2097152;
                    str21 = (String) h13VarC.y(i9eVar, 21, ocg.a, str21);
                    i6 = i;
                    str2 = str2;
                    num2 = num2;
                    str = str;
                    break;
                case 22:
                    str = str;
                    str2 = str2;
                    num2 = num2;
                    i = i6 | 4194304;
                    str22 = (String) h13VarC.y(i9eVar, 22, ocg.a, str22);
                    i6 = i;
                    str2 = str2;
                    num2 = num2;
                    str = str;
                    break;
                case 23:
                    str = str;
                    str2 = str2;
                    num2 = num2;
                    i = i6 | 8388608;
                    str23 = (String) h13VarC.y(i9eVar, 23, ocg.a, str23);
                    i6 = i;
                    str2 = str2;
                    num2 = num2;
                    str = str;
                    break;
                case 24:
                    str = str;
                    str2 = str2;
                    num2 = num2;
                    i = i6 | 16777216;
                    num4 = (Integer) h13VarC.y(i9eVar, 24, y47.a, num4);
                    i6 = i;
                    str2 = str2;
                    num2 = num2;
                    str = str;
                    break;
                case 25:
                    str = str;
                    str2 = str2;
                    i6 |= 33554432;
                    num2 = (Integer) h13VarC.y(i9eVar, 25, y47.a, num2);
                    str2 = str2;
                    num2 = num2;
                    str = str;
                    break;
                case 26:
                    num2 = num2;
                    str = str;
                    str2 = (String) h13VarC.y(i9eVar, 26, ocg.a, str2);
                    i2 = i6 | 67108864;
                    i6 = i2;
                    num2 = num2;
                    str = str;
                    break;
                case 27:
                    str5 = (String) h13VarC.y(i9eVar, 27, ocg.a, str5);
                    i3 = 134217728;
                    i = i6 | i3;
                    str = str;
                    i6 = i;
                    str2 = str2;
                    num2 = num2;
                    str = str;
                    break;
                case 28:
                    num = (Integer) h13VarC.y(i9eVar, 28, y47.a, num);
                    i3 = 268435456;
                    i = i6 | i3;
                    str = str;
                    i6 = i;
                    str2 = str2;
                    num2 = num2;
                    str = str;
                    break;
                case 29:
                    str = (String) h13VarC.y(i9eVar, 29, ocg.a, str);
                    i3 = 536870912;
                    i = i6 | i3;
                    str = str;
                    i6 = i;
                    str2 = str2;
                    num2 = num2;
                    str = str;
                    break;
                case 30:
                    str3 = (String) h13VarC.y(i9eVar, 30, ocg.a, str3);
                    i3 = 1073741824;
                    i = i6 | i3;
                    str = str;
                    i6 = i;
                    str2 = str2;
                    num2 = num2;
                    str = str;
                    break;
                case 31:
                    str6 = (String) h13VarC.y(i9eVar, 31, ocg.a, str6);
                    i3 = Integer.MIN_VALUE;
                    i = i6 | i3;
                    str = str;
                    i6 = i;
                    str2 = str2;
                    num2 = num2;
                    str = str;
                    break;
                case 32:
                    str7 = (String) h13VarC.y(i9eVar, 32, ocg.a, str7);
                    i4 = i5 | 1;
                    str = str;
                    i5 = i4;
                    str2 = str2;
                    num2 = num2;
                    str = str;
                    break;
                case 33:
                    str8 = (String) h13VarC.y(i9eVar, 33, ocg.a, str8);
                    i4 = i5 | 2;
                    str = str;
                    i5 = i4;
                    str2 = str2;
                    num2 = num2;
                    str = str;
                    break;
                case 34:
                    str9 = (String) h13VarC.y(i9eVar, 34, ocg.a, str9);
                    i4 = i5 | 4;
                    str = str;
                    i5 = i4;
                    str2 = str2;
                    num2 = num2;
                    str = str;
                    break;
                case 35:
                    str10 = (String) h13VarC.y(i9eVar, 35, ocg.a, str10);
                    i4 = i5 | 8;
                    str = str;
                    i5 = i4;
                    str2 = str2;
                    num2 = num2;
                    str = str;
                    break;
                case 36:
                    str11 = (String) h13VarC.y(i9eVar, 36, ocg.a, str11);
                    i4 = i5 | 16;
                    str = str;
                    i5 = i4;
                    str2 = str2;
                    num2 = num2;
                    str = str;
                    break;
                case 37:
                    str12 = (String) h13VarC.y(i9eVar, 37, ocg.a, str12);
                    i4 = i5 | 32;
                    str = str;
                    i5 = i4;
                    str2 = str2;
                    num2 = num2;
                    str = str;
                    break;
                case 38:
                    str4 = (String) h13VarC.y(i9eVar, 38, ocg.a, str4);
                    i4 = i5 | 64;
                    str = str;
                    i5 = i4;
                    str2 = str2;
                    num2 = num2;
                    str = str;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        String str24 = str2;
        Integer num5 = num2;
        int i8 = i6;
        String str25 = str15;
        Integer num6 = num;
        String str26 = str13;
        h13VarC.a(i9eVar);
        String str27 = str14;
        String str28 = str21;
        String str29 = str6;
        return new sx0(i8, i5, strO3, iT2, strO4, strO5, strO6, strO7, str26, iT, jE, strO, z, strO2, str27, vx0Var, str25, str16, str17, str18, num3, str19, str20, str28, str22, str23, num4, num5, str24, str5, num6, str, str3, str29, str7, str8, str9, str10, str11, str12, str4);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        sx0 sx0Var = (sx0) obj;
        sx0Var.getClass();
        String str = sx0Var.N;
        String str2 = sx0Var.M;
        String str3 = sx0Var.L;
        String str4 = sx0Var.K;
        String str5 = sx0Var.J;
        String str6 = sx0Var.I;
        String str7 = sx0Var.H;
        String str8 = sx0Var.G;
        String str9 = sx0Var.F;
        String str10 = sx0Var.E;
        Integer num = sx0Var.D;
        String str11 = sx0Var.C;
        String str12 = sx0Var.B;
        Integer num2 = sx0Var.A;
        Integer num3 = sx0Var.z;
        String str13 = sx0Var.y;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str14 = sx0Var.b;
        String str15 = sx0Var.x;
        String str16 = sx0Var.w;
        String str17 = sx0Var.v;
        String str18 = sx0Var.u;
        Integer num4 = sx0Var.t;
        String str19 = sx0Var.s;
        String str20 = sx0Var.r;
        String str21 = sx0Var.q;
        String str22 = sx0Var.p;
        vx0 vx0Var = sx0Var.o;
        String str23 = sx0Var.n;
        i13VarC.w(i9eVar, 0, str14);
        i13VarC.v(1, sx0Var.c, i9eVar);
        i13VarC.w(i9eVar, 2, sx0Var.d);
        i13VarC.w(i9eVar, 3, sx0Var.e);
        i13VarC.w(i9eVar, 4, sx0Var.f);
        i13VarC.w(i9eVar, 5, sx0Var.g);
        ocg ocgVar = ocg.a;
        i13VarC.z(i9eVar, 6, ocgVar, sx0Var.h);
        i13VarC.v(7, sx0Var.i, i9eVar);
        i13VarC.j(i9eVar, 8, sx0Var.j);
        i13VarC.w(i9eVar, 9, sx0Var.k);
        i13VarC.n(i9eVar, 10, sx0Var.l);
        i13VarC.w(i9eVar, 11, sx0Var.m);
        if (i13VarC.f(i9eVar) || str23 != null) {
            i13VarC.z(i9eVar, 12, ocgVar, str23);
        }
        if (i13VarC.f(i9eVar) || vx0Var != null) {
            i13VarC.z(i9eVar, 13, tx0.a, vx0Var);
        }
        if (i13VarC.f(i9eVar) || str22 != null) {
            i13VarC.z(i9eVar, 14, ocgVar, str22);
        }
        if (i13VarC.f(i9eVar) || str21 != null) {
            i13VarC.z(i9eVar, 15, ocgVar, str21);
        }
        if (i13VarC.f(i9eVar) || str20 != null) {
            i13VarC.z(i9eVar, 16, ocgVar, str20);
        }
        if (i13VarC.f(i9eVar) || str19 != null) {
            i13VarC.z(i9eVar, 17, ocgVar, str19);
        }
        if (i13VarC.f(i9eVar) || num4 != null) {
            i13VarC.z(i9eVar, 18, y47.a, num4);
        }
        if (i13VarC.f(i9eVar) || str18 != null) {
            i13VarC.z(i9eVar, 19, ocgVar, str18);
        }
        if (i13VarC.f(i9eVar) || str17 != null) {
            i13VarC.z(i9eVar, 20, ocgVar, str17);
        }
        if (i13VarC.f(i9eVar) || str16 != null) {
            i13VarC.z(i9eVar, 21, ocgVar, str16);
        }
        if (i13VarC.f(i9eVar) || str15 != null) {
            i13VarC.z(i9eVar, 22, ocgVar, str15);
        }
        if (i13VarC.f(i9eVar) || str13 != null) {
            i13VarC.z(i9eVar, 23, ocgVar, str13);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 24, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 25, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || str12 != null) {
            i13VarC.z(i9eVar, 26, ocgVar, str12);
        }
        if (i13VarC.f(i9eVar) || str11 != null) {
            i13VarC.z(i9eVar, 27, ocgVar, str11);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 28, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str10 != null) {
            i13VarC.z(i9eVar, 29, ocgVar, str10);
        }
        if (i13VarC.f(i9eVar) || str9 != null) {
            i13VarC.z(i9eVar, 30, ocgVar, str9);
        }
        if (i13VarC.f(i9eVar) || str8 != null) {
            i13VarC.z(i9eVar, 31, ocgVar, str8);
        }
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 32, ocgVar, str7);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 33, ocgVar, str6);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 34, ocgVar, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 35, ocgVar, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 36, ocgVar, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 37, ocgVar, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 38, ocgVar, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
