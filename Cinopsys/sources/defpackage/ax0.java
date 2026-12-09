package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ax0 implements sv5 {
    public static final ax0 a;
    private static final i9e descriptor;

    static {
        ax0 ax0Var = new ax0();
        a = ax0Var;
        zlb zlbVar = new zlb("ad", ax0Var, 23);
        zlbVar.l("id", false);
        zlbVar.l("version", false);
        zlbVar.l("type", false);
        zlbVar.l("timestamp_ms", false);
        zlbVar.l("network_name", true);
        zlbVar.l("mediator_name", false);
        zlbVar.l("ad_format", true);
        zlbVar.l("placement", false);
        zlbVar.l("ad_unit_id", false);
        zlbVar.l("impression_id", false);
        zlbVar.l("app_user_id", false);
        zlbVar.l("app_session_id", false);
        zlbVar.l("capture_method", true);
        zlbVar.l("revenue_micros", true);
        zlbVar.l("currency", true);
        zlbVar.l("precision", true);
        zlbVar.l("mediator_error_code", true);
        zlbVar.l("reward_verification_enabled", true);
        zlbVar.l("reward_type", true);
        zlbVar.l("reward_virtual_currency_code", true);
        zlbVar.l("reward_virtual_currency_amount", true);
        zlbVar.l("reward_entitlement_id", true);
        zlbVar.l("reward_failure_reason", true);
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
        hg8 hg8Var = hg8.a;
        return new id7[]{ocgVar, y47Var, ocgVar, hg8Var, rn3.C(ocgVar), ocgVar, rn3.C(ocgVar), rn3.C(ocgVar), ocgVar, rn3.C(ocgVar), ocgVar, ocgVar, rn3.C(ocgVar), rn3.C(hg8Var), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(al1.a), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        int i;
        String str;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        long jE = 0;
        Long l = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        int i2 = 0;
        String str7 = null;
        Integer num = null;
        Boolean bool = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        Integer num2 = null;
        boolean z = true;
        String strO = null;
        String strO2 = null;
        String strO3 = null;
        String strO4 = null;
        int iT = 0;
        String strO5 = null;
        String strO6 = null;
        String str11 = null;
        String str12 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    str6 = str6;
                    l = l;
                    break;
                case 0:
                    str = str6;
                    strO2 = h13VarC.o(i9eVar, 0);
                    i2 |= 1;
                    str6 = str;
                    str3 = str3;
                    l = l;
                    break;
                case 1:
                    l = l;
                    str3 = str3;
                    iT = h13VarC.t(i9eVar, 1);
                    i2 |= 2;
                    str3 = str3;
                    l = l;
                    break;
                case 2:
                    l = l;
                    str3 = str3;
                    strO5 = h13VarC.o(i9eVar, 2);
                    i2 |= 4;
                    str3 = str3;
                    l = l;
                    break;
                case 3:
                    l = l;
                    str3 = str3;
                    jE = h13VarC.E(i9eVar, 3);
                    i2 |= 8;
                    str3 = str3;
                    l = l;
                    break;
                case 4:
                    str = str6;
                    str11 = (String) h13VarC.y(i9eVar, 4, ocg.a, str11);
                    i2 |= 16;
                    str6 = str;
                    str3 = str3;
                    l = l;
                    break;
                case 5:
                    l = l;
                    str3 = str3;
                    strO6 = h13VarC.o(i9eVar, 5);
                    i2 |= 32;
                    str3 = str3;
                    l = l;
                    break;
                case 6:
                    str = str6;
                    str12 = (String) h13VarC.y(i9eVar, 6, ocg.a, str12);
                    i2 |= 64;
                    str6 = str;
                    str3 = str3;
                    l = l;
                    break;
                case 7:
                    l = l;
                    str3 = str3;
                    str6 = (String) h13VarC.y(i9eVar, 7, ocg.a, str6);
                    i2 |= 128;
                    str3 = str3;
                    l = l;
                    break;
                case 8:
                    l = l;
                    strO = h13VarC.o(i9eVar, 8);
                    i2 |= 256;
                    str3 = str3;
                    l = l;
                    break;
                case 9:
                    str3 = (String) h13VarC.y(i9eVar, 9, ocg.a, str3);
                    i2 |= 512;
                    str6 = str6;
                    l = l;
                    break;
                case 10:
                    str3 = str3;
                    strO3 = h13VarC.o(i9eVar, 10);
                    i2 |= 1024;
                    str3 = str3;
                    break;
                case 11:
                    str3 = str3;
                    strO4 = h13VarC.o(i9eVar, 11);
                    i2 |= 2048;
                    str3 = str3;
                    break;
                case 12:
                    str3 = str3;
                    str6 = str6;
                    str2 = (String) h13VarC.y(i9eVar, 12, ocg.a, str2);
                    i2 |= 4096;
                    str6 = str6;
                    str3 = str3;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    str3 = str3;
                    str6 = str6;
                    l = (Long) h13VarC.y(i9eVar, 13, hg8.a, l);
                    i2 |= 8192;
                    str6 = str6;
                    str3 = str3;
                    break;
                case 14:
                    str3 = str3;
                    str6 = str6;
                    str4 = (String) h13VarC.y(i9eVar, 14, ocg.a, str4);
                    i2 |= 16384;
                    str6 = str6;
                    str3 = str3;
                    break;
                case 15:
                    str7 = (String) h13VarC.y(i9eVar, 15, ocg.a, str7);
                    i = 32768;
                    i2 |= i;
                    str6 = str6;
                    str3 = str3;
                    break;
                case 16:
                    num = (Integer) h13VarC.y(i9eVar, 16, y47.a, num);
                    i = 65536;
                    i2 |= i;
                    str6 = str6;
                    str3 = str3;
                    break;
                case 17:
                    bool = (Boolean) h13VarC.y(i9eVar, 17, al1.a, bool);
                    i = 131072;
                    i2 |= i;
                    str6 = str6;
                    str3 = str3;
                    break;
                case 18:
                    str8 = (String) h13VarC.y(i9eVar, 18, ocg.a, str8);
                    i = 262144;
                    i2 |= i;
                    str6 = str6;
                    str3 = str3;
                    break;
                case 19:
                    str9 = (String) h13VarC.y(i9eVar, 19, ocg.a, str9);
                    i = 524288;
                    i2 |= i;
                    str6 = str6;
                    str3 = str3;
                    break;
                case 20:
                    num2 = (Integer) h13VarC.y(i9eVar, 20, y47.a, num2);
                    i = 1048576;
                    i2 |= i;
                    str6 = str6;
                    str3 = str3;
                    break;
                case 21:
                    str10 = (String) h13VarC.y(i9eVar, 21, ocg.a, str10);
                    i = 2097152;
                    i2 |= i;
                    str6 = str6;
                    str3 = str3;
                    break;
                case 22:
                    str5 = (String) h13VarC.y(i9eVar, 22, ocg.a, str5);
                    i = 4194304;
                    i2 |= i;
                    str6 = str6;
                    str3 = str3;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        Long l2 = l;
        String str13 = str6;
        String str14 = str11;
        h13VarC.a(i9eVar);
        Integer num3 = num2;
        return new cx0(i2, strO2, iT, strO5, jE, str14, strO6, str12, str13, strO, str3, strO3, strO4, str2, l2, str4, str7, num, bool, str8, str9, num3, str10, str5);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        cx0 cx0Var = (cx0) obj;
        cx0Var.getClass();
        String str = cx0Var.x;
        String str2 = cx0Var.w;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str3 = cx0Var.b;
        Integer num = cx0Var.v;
        String str4 = cx0Var.u;
        String str5 = cx0Var.t;
        Boolean bool = cx0Var.s;
        Integer num2 = cx0Var.r;
        String str6 = cx0Var.q;
        String str7 = cx0Var.p;
        Long l = cx0Var.o;
        String str8 = cx0Var.n;
        String str9 = cx0Var.h;
        String str10 = cx0Var.f;
        i13VarC.w(i9eVar, 0, str3);
        i13VarC.v(1, cx0Var.c, i9eVar);
        i13VarC.w(i9eVar, 2, cx0Var.d);
        i13VarC.j(i9eVar, 3, cx0Var.e);
        if (i13VarC.f(i9eVar) || str10 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str10);
        }
        i13VarC.w(i9eVar, 5, cx0Var.g);
        if (i13VarC.f(i9eVar) || str9 != null) {
            i13VarC.z(i9eVar, 6, ocg.a, str9);
        }
        ocg ocgVar = ocg.a;
        i13VarC.z(i9eVar, 7, ocgVar, cx0Var.i);
        i13VarC.w(i9eVar, 8, cx0Var.j);
        i13VarC.z(i9eVar, 9, ocgVar, cx0Var.k);
        i13VarC.w(i9eVar, 10, cx0Var.l);
        i13VarC.w(i9eVar, 11, cx0Var.m);
        if (i13VarC.f(i9eVar) || str8 != null) {
            i13VarC.z(i9eVar, 12, ocgVar, str8);
        }
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 13, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 14, ocgVar, str7);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 15, ocgVar, str6);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 16, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 17, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 18, ocgVar, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 19, ocgVar, str4);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 20, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 21, ocgVar, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 22, ocgVar, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
