package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m9b implements sv5 {
    public static final m9b a;
    private static final i9e descriptor;

    static {
        m9b m9bVar = new m9b();
        a = m9bVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.PaywallData.LocalizedConfiguration.OfferOverride", m9bVar, 5);
        zlbVar.l("offer_name", false);
        zlbVar.l("offer_details", false);
        zlbVar.l("offer_details_with_intro_offer", true);
        zlbVar.l("offer_details_with_multiple_intro_offers", true);
        zlbVar.l("offer_badge", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        vp4 vp4Var = vp4.a;
        id7 id7VarC = rn3.C(vp4Var);
        id7 id7VarC2 = rn3.C(vp4Var);
        id7 id7VarC3 = rn3.C(vp4Var);
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, ocgVar, id7VarC, id7VarC2, id7VarC3};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String strO = null;
        String strO2 = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                strO = h13VarC.o(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                strO2 = h13VarC.o(i9eVar, 1);
                i |= 2;
            } else if (iK == 2) {
                str = (String) h13VarC.y(i9eVar, 2, vp4.a, str);
                i |= 4;
            } else if (iK == 3) {
                str2 = (String) h13VarC.y(i9eVar, 3, vp4.a, str2);
                i |= 8;
            } else {
                if (iK != 4) {
                    qp3.d(iK);
                    return null;
                }
                str3 = (String) h13VarC.y(i9eVar, 4, vp4.a, str3);
                i |= 16;
            }
        }
        h13VarC.a(i9eVar);
        return new o9b(i, strO, strO2, str, str2, str3);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        o9b o9bVar = (o9b) obj;
        o9bVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = o9bVar.a;
        String str2 = o9bVar.e;
        String str3 = o9bVar.d;
        String str4 = o9bVar.c;
        i13VarC.w(i9eVar, 0, str);
        i13VarC.w(i9eVar, 1, o9bVar.b);
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 2, vp4.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 3, vp4.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 4, vp4.a, str2);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
