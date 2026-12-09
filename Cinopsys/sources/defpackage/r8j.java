package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r8j implements sv5 {
    public static final r8j a;
    private static final i9e descriptor;

    static {
        r8j r8jVar = new r8j();
        a = r8jVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.common.networking.WebBillingProductResponse", r8jVar, 6);
        zlbVar.l("identifier", false);
        zlbVar.l("product_type", false);
        zlbVar.l("title", false);
        zlbVar.l("description", true);
        zlbVar.l("default_purchase_option_id", true);
        zlbVar.l("purchase_options", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = t8j.g;
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, ocgVar, ocgVar, rn3.C(ocgVar), rn3.C(ocgVar), zj7VarArr[5].getValue()};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = t8j.g;
        boolean z = true;
        int i = 0;
        String strO = null;
        String strO2 = null;
        String strO3 = null;
        String str = null;
        String str2 = null;
        Map map = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strO = h13VarC.o(i9eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    strO2 = h13VarC.o(i9eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    strO3 = h13VarC.o(i9eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    str = (String) h13VarC.y(i9eVar, 3, ocg.a, str);
                    i |= 8;
                    break;
                case 4:
                    str2 = (String) h13VarC.y(i9eVar, 4, ocg.a, str2);
                    i |= 16;
                    break;
                case 5:
                    map = (Map) h13VarC.s(i9eVar, 5, (id7) zj7VarArr[5].getValue(), map);
                    i |= 32;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new t8j(i, strO, strO2, strO3, str, str2, map);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        t8j t8jVar = (t8j) obj;
        t8jVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = t8j.g;
        String str = t8jVar.a;
        String str2 = t8jVar.e;
        String str3 = t8jVar.d;
        i13VarC.w(i9eVar, 0, str);
        i13VarC.w(i9eVar, 1, t8jVar.b);
        i13VarC.w(i9eVar, 2, t8jVar.c);
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str2);
        }
        i13VarC.o(i9eVar, 5, (id7) zj7VarArr[5].getValue(), t8jVar.f);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
