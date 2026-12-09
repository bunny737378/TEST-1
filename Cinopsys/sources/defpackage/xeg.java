package defpackage;

import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xeg implements sv5 {
    public static final xeg a;
    private static final i9e descriptor;

    static {
        xeg xegVar = new xeg();
        a = xegVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.common.responses.SubscriptionInfoResponse", xegVar, 17);
        zlbVar.l("purchase_date", false);
        zlbVar.l("original_purchase_date", true);
        zlbVar.l("expires_date", true);
        zlbVar.l("store", false);
        zlbVar.l("is_sandbox", false);
        zlbVar.l("unsubscribe_detected_at", true);
        zlbVar.l("billing_issues_detected_at", true);
        zlbVar.l("grace_period_expires_date", true);
        zlbVar.l("ownership_type", true);
        zlbVar.l("period_type", false);
        zlbVar.l("refunded_at", true);
        zlbVar.l("store_transaction_id", true);
        zlbVar.l("auto_resume_date", true);
        zlbVar.l("display_name", true);
        zlbVar.l("price", true);
        zlbVar.l("product_plan_identifier", true);
        zlbVar.l("management_url", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = cfg.r;
        xs3 xs3Var = xs3.c;
        ocg ocgVar = ocg.a;
        return new id7[]{xs3Var, rn3.C(xs3Var), rn3.C(xs3Var), vag.e, al1.a, rn3.C(xs3Var), rn3.C(xs3Var), rn3.C(xs3Var), zj7VarArr[8].getValue(), zj7VarArr[9].getValue(), rn3.C(xs3Var), rn3.C(ocgVar), rn3.C(xs3Var), rn3.C(ocgVar), rn3.C(zeg.a), rn3.C(ocgVar), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        int i;
        Date date;
        Date date2;
        Date date3;
        xs3 xs3Var = xs3.c;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = cfg.r;
        Date date4 = null;
        jcb jcbVar = null;
        y0b y0bVar = null;
        Date date5 = null;
        String str = null;
        Date date6 = null;
        int i2 = 0;
        String str2 = null;
        bfg bfgVar = null;
        String str3 = null;
        String str4 = null;
        Date date7 = null;
        Date date8 = null;
        boolean z = true;
        boolean z2 = false;
        Date date9 = null;
        Date date10 = null;
        Date date11 = null;
        kag kagVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    date = date9;
                    z = false;
                    date8 = date8;
                    date9 = date;
                    jcbVar = jcbVar;
                    break;
                case 0:
                    date = (Date) h13VarC.s(i9eVar, 0, xs3Var, date9);
                    i2 |= 1;
                    date8 = date8;
                    date9 = date;
                    jcbVar = jcbVar;
                    break;
                case 1:
                    date2 = date8;
                    date10 = (Date) h13VarC.y(i9eVar, 1, xs3Var, date10);
                    i2 |= 2;
                    date8 = date2;
                    jcbVar = jcbVar;
                    break;
                case 2:
                    date2 = date8;
                    date11 = (Date) h13VarC.y(i9eVar, 2, xs3Var, date11);
                    i2 |= 4;
                    date8 = date2;
                    jcbVar = jcbVar;
                    break;
                case 3:
                    date2 = date8;
                    kagVar = (kag) h13VarC.s(i9eVar, 3, vag.e, kagVar);
                    i2 |= 8;
                    date8 = date2;
                    jcbVar = jcbVar;
                    break;
                case 4:
                    date3 = date8;
                    z2 = h13VarC.z(i9eVar, 4);
                    i2 |= 16;
                    date6 = date6;
                    date8 = date3;
                    date4 = date4;
                    break;
                case 5:
                    date3 = (Date) h13VarC.y(i9eVar, 5, xs3Var, date8);
                    i2 |= 32;
                    date6 = date6;
                    date8 = date3;
                    date4 = date4;
                    break;
                case 6:
                    date6 = (Date) h13VarC.y(i9eVar, 6, xs3Var, date6);
                    i2 |= 64;
                    date8 = date8;
                    break;
                case 7:
                    date6 = date6;
                    date5 = (Date) h13VarC.y(i9eVar, 7, xs3Var, date5);
                    i2 |= 128;
                    date6 = date6;
                    break;
                case 8:
                    date6 = date6;
                    date8 = date8;
                    y0bVar = (y0b) h13VarC.s(i9eVar, 8, (id7) zj7VarArr[8].getValue(), y0bVar);
                    i2 |= 256;
                    date8 = date8;
                    date6 = date6;
                    break;
                case 9:
                    date6 = date6;
                    date8 = date8;
                    jcbVar = (jcb) h13VarC.s(i9eVar, 9, (id7) zj7VarArr[9].getValue(), jcbVar);
                    i2 |= 512;
                    date8 = date8;
                    date6 = date6;
                    break;
                case 10:
                    date6 = date6;
                    date4 = (Date) h13VarC.y(i9eVar, 10, xs3Var, date4);
                    i2 |= 1024;
                    date6 = date6;
                    break;
                case 11:
                    date6 = date6;
                    date8 = date8;
                    str = (String) h13VarC.y(i9eVar, 11, ocg.a, str);
                    i2 |= 2048;
                    date8 = date8;
                    date6 = date6;
                    break;
                case 12:
                    date6 = date6;
                    date7 = (Date) h13VarC.y(i9eVar, 12, xs3Var, date7);
                    i2 |= 4096;
                    date6 = date6;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    date6 = date6;
                    date8 = date8;
                    str2 = (String) h13VarC.y(i9eVar, 13, ocg.a, str2);
                    i2 |= 8192;
                    date8 = date8;
                    date6 = date6;
                    break;
                case 14:
                    date6 = date6;
                    date8 = date8;
                    bfgVar = (bfg) h13VarC.y(i9eVar, 14, zeg.a, bfgVar);
                    i2 |= 16384;
                    date8 = date8;
                    date6 = date6;
                    break;
                case 15:
                    str3 = (String) h13VarC.y(i9eVar, 15, ocg.a, str3);
                    i = 32768;
                    i2 |= i;
                    date8 = date8;
                    date6 = date6;
                    break;
                case 16:
                    str4 = (String) h13VarC.y(i9eVar, 16, ocg.a, str4);
                    i = 65536;
                    i2 |= i;
                    date8 = date8;
                    date6 = date6;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        jcb jcbVar2 = jcbVar;
        Date date12 = date8;
        Date date13 = date9;
        Date date14 = date10;
        kag kagVar2 = kagVar;
        Date date15 = date6;
        Date date16 = date11;
        h13VarC.a(i9eVar);
        return new cfg(i2, date13, date14, date16, kagVar2, z2, date12, date15, date5, y0bVar, jcbVar2, date4, str, date7, str2, bfgVar, str3, str4);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        cfg cfgVar = (cfg) obj;
        cfgVar.getClass();
        String str = cfgVar.q;
        String str2 = cfgVar.p;
        bfg bfgVar = cfgVar.o;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = cfg.r;
        xs3 xs3Var = xs3.c;
        Date date = cfgVar.a;
        String str3 = cfgVar.n;
        Date date2 = cfgVar.m;
        String str4 = cfgVar.l;
        Date date3 = cfgVar.k;
        y0b y0bVar = cfgVar.i;
        Date date4 = cfgVar.h;
        Date date5 = cfgVar.g;
        Date date6 = cfgVar.f;
        Date date7 = cfgVar.c;
        Date date8 = cfgVar.b;
        i13VarC.o(i9eVar, 0, xs3Var, date);
        if (i13VarC.f(i9eVar) || date8 != null) {
            i13VarC.z(i9eVar, 1, xs3Var, date8);
        }
        if (i13VarC.f(i9eVar) || date7 != null) {
            i13VarC.z(i9eVar, 2, xs3Var, date7);
        }
        i13VarC.o(i9eVar, 3, vag.e, cfgVar.d);
        i13VarC.n(i9eVar, 4, cfgVar.e);
        if (i13VarC.f(i9eVar) || date6 != null) {
            i13VarC.z(i9eVar, 5, xs3Var, date6);
        }
        if (i13VarC.f(i9eVar) || date5 != null) {
            i13VarC.z(i9eVar, 6, xs3Var, date5);
        }
        if (i13VarC.f(i9eVar) || date4 != null) {
            i13VarC.z(i9eVar, 7, xs3Var, date4);
        }
        if (i13VarC.f(i9eVar) || y0bVar != y0b.UNKNOWN) {
            i13VarC.o(i9eVar, 8, (id7) zj7VarArr[8].getValue(), y0bVar);
        }
        i13VarC.o(i9eVar, 9, (id7) zj7VarArr[9].getValue(), cfgVar.j);
        if (i13VarC.f(i9eVar) || date3 != null) {
            i13VarC.z(i9eVar, 10, xs3Var, date3);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 11, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || date2 != null) {
            i13VarC.z(i9eVar, 12, xs3Var, date2);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 13, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || bfgVar != null) {
            i13VarC.z(i9eVar, 14, zeg.a, bfgVar);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 15, ocg.a, str2);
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
