package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d9b implements sv5 {
    public static final d9b a;
    private static final i9e descriptor;

    static {
        d9b d9bVar = new d9b();
        a = d9bVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.PaywallData.Configuration.Tier", d9bVar, 3);
        zlbVar.l("id", false);
        zlbVar.l("packages", false);
        zlbVar.l("default_package", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = f9b.d;
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, zj7VarArr[1].getValue(), ocgVar};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = f9b.d;
        boolean z = true;
        int i = 0;
        String strO = null;
        List list = null;
        String strO2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                strO = h13VarC.o(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                list = (List) h13VarC.s(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                strO2 = h13VarC.o(i9eVar, 2);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new f9b(i, strO, list, strO2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        f9b f9bVar = (f9b) obj;
        f9bVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = f9b.d;
        i13VarC.w(i9eVar, 0, f9bVar.a);
        i13VarC.o(i9eVar, 1, (id7) zj7VarArr[1].getValue(), f9bVar.b);
        i13VarC.w(i9eVar, 2, f9bVar.c);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
