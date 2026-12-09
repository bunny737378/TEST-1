package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class eab implements sv5 {
    public static final eab a;
    private static final i9e descriptor;

    static {
        eab eabVar = new eab();
        a = eabVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.events.PaywallPostReceiptData", eabVar, 8);
        zlbVar.l("paywall_id", false);
        zlbVar.l("session_id", false);
        zlbVar.l("revision", false);
        zlbVar.l("display_mode", false);
        zlbVar.l("dark_mode", false);
        zlbVar.l("locale", false);
        zlbVar.l("offering_id", false);
        zlbVar.l("trace_id", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{rn3.C(ocgVar), ocgVar, y47.a, ocgVar, al1.a, ocgVar, ocgVar, rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Object obj = null;
        boolean z = true;
        int i = 0;
        int iT = 0;
        boolean z2 = false;
        String str = null;
        String strO = null;
        String strO2 = null;
        String strO3 = null;
        String strO4 = null;
        String str2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                    i |= 1;
                    break;
                case 1:
                    strO = h13VarC.o(i9eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    iT = h13VarC.t(i9eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    strO2 = h13VarC.o(i9eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    z2 = h13VarC.z(i9eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    strO3 = h13VarC.o(i9eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    strO4 = h13VarC.o(i9eVar, 6);
                    i |= 64;
                    break;
                case 7:
                    str2 = (String) h13VarC.y(i9eVar, 7, ocg.a, str2);
                    i |= 128;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new gab(i, str, strO, iT, strO2, z2, strO3, strO4, str2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        gab gabVar = (gab) obj;
        gabVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        ocg ocgVar = ocg.a;
        String str = gabVar.a;
        String str2 = gabVar.h;
        i13VarC.z(i9eVar, 0, ocgVar, str);
        i13VarC.w(i9eVar, 1, gabVar.b);
        i13VarC.v(2, gabVar.c, i9eVar);
        i13VarC.w(i9eVar, 3, gabVar.d);
        i13VarC.n(i9eVar, 4, gabVar.e);
        i13VarC.w(i9eVar, 5, gabVar.f);
        i13VarC.w(i9eVar, 6, gabVar.g);
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 7, ocgVar, str2);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
