package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gd8 implements sv5 {
    public static final gd8 a;
    private static final i9e descriptor;

    static {
        gd8 gd8Var = new gd8();
        a = gd8Var;
        zlb zlbVar = new zlb("com.revenuecat.purchases.common.caching.LocalTransactionMetadata", gd8Var, 5);
        zlbVar.l("token", false);
        zlbVar.l("receipt_info", false);
        zlbVar.l("paywall_data", true);
        zlbVar.l("purchases_are_completed_by", false);
        zlbVar.l("workflow_metadata", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{ocg.a, pzc.a, rn3.C(eab.a), id8.f[3].getValue(), rn3.C(eek.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = id8.f;
        boolean z = true;
        int i = 0;
        String strO = null;
        rzc rzcVar = null;
        gab gabVar = null;
        qjc qjcVar = null;
        gek gekVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                strO = h13VarC.o(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                rzcVar = (rzc) h13VarC.s(i9eVar, 1, pzc.a, rzcVar);
                i |= 2;
            } else if (iK == 2) {
                gabVar = (gab) h13VarC.y(i9eVar, 2, eab.a, gabVar);
                i |= 4;
            } else if (iK == 3) {
                qjcVar = (qjc) h13VarC.s(i9eVar, 3, (id7) zj7VarArr[3].getValue(), qjcVar);
                i |= 8;
            } else {
                if (iK != 4) {
                    qp3.d(iK);
                    return null;
                }
                gekVar = (gek) h13VarC.y(i9eVar, 4, eek.a, gekVar);
                i |= 16;
            }
        }
        h13VarC.a(i9eVar);
        return new id8(i, strO, rzcVar, gabVar, qjcVar, gekVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        id8 id8Var = (id8) obj;
        id8Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = id8.f;
        String str = id8Var.a;
        gek gekVar = id8Var.e;
        gab gabVar = id8Var.c;
        i13VarC.w(i9eVar, 0, str);
        i13VarC.o(i9eVar, 1, pzc.a, id8Var.b);
        if (i13VarC.f(i9eVar) || gabVar != null) {
            i13VarC.z(i9eVar, 2, eab.a, gabVar);
        }
        i13VarC.o(i9eVar, 3, (id7) zj7VarArr[3].getValue(), id8Var.d);
        if (i13VarC.f(i9eVar) || gekVar != null) {
            i13VarC.z(i9eVar, 4, eek.a, gekVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
