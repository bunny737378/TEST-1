package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class by0 implements sv5 {
    public static final by0 a;
    private static final i9e descriptor;

    static {
        by0 by0Var = new by0();
        a = by0Var;
        zlb zlbVar = new zlb("com.revenuecat.purchases.common.events.BackendEvent.Workflows.Properties", by0Var, 12);
        zlbVar.l("workflow_id", false);
        zlbVar.l("step_id", false);
        zlbVar.l("trace_id", true);
        zlbVar.l("from_step_id", true);
        zlbVar.l("to_step_id", true);
        zlbVar.l("entry_reason", true);
        zlbVar.l("is_first_step", true);
        zlbVar.l("is_last_step", true);
        zlbVar.l("experiment_id", true);
        zlbVar.l("experiment_variant", true);
        zlbVar.l("blob_ref", true);
        zlbVar.l("fallback_original_step_id", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        id7 id7VarC2 = rn3.C(ocgVar);
        id7 id7VarC3 = rn3.C(ocgVar);
        id7 id7VarC4 = rn3.C(ocgVar);
        al1 al1Var = al1.a;
        return new id7[]{ocgVar, ocgVar, id7VarC, id7VarC2, id7VarC3, id7VarC4, rn3.C(al1Var), rn3.C(al1Var), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        String str = null;
        String str2 = null;
        String str3 = null;
        boolean z = true;
        String str4 = null;
        int i = 0;
        String strO = null;
        String strO2 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        Boolean bool = null;
        Boolean bool2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    strO = strO;
                    z = false;
                    strO = strO;
                    break;
                case 0:
                    i |= 1;
                    strO = h13VarC.o(i9eVar, 0);
                    z = z;
                    break;
                case 1:
                    strO2 = h13VarC.o(i9eVar, 1);
                    i |= 2;
                    z = z;
                    break;
                case 2:
                    str5 = (String) h13VarC.y(i9eVar, 2, ocg.a, str5);
                    i |= 4;
                    z = z;
                    strO = strO;
                    break;
                case 3:
                    str6 = (String) h13VarC.y(i9eVar, 3, ocg.a, str6);
                    i |= 8;
                    z = z;
                    strO = strO;
                    break;
                case 4:
                    str7 = (String) h13VarC.y(i9eVar, 4, ocg.a, str7);
                    i |= 16;
                    z = z;
                    strO = strO;
                    break;
                case 5:
                    str8 = (String) h13VarC.y(i9eVar, 5, ocg.a, str8);
                    i |= 32;
                    z = z;
                    strO = strO;
                    break;
                case 6:
                    bool = (Boolean) h13VarC.y(i9eVar, 6, al1.a, bool);
                    i |= 64;
                    z = z;
                    strO = strO;
                    break;
                case 7:
                    bool2 = (Boolean) h13VarC.y(i9eVar, 7, al1.a, bool2);
                    i |= 128;
                    z = z;
                    strO = strO;
                    break;
                case 8:
                    str4 = (String) h13VarC.y(i9eVar, 8, ocg.a, str4);
                    i |= 256;
                    z = z;
                    strO = strO;
                    break;
                case 9:
                    str3 = (String) h13VarC.y(i9eVar, 9, ocg.a, str3);
                    i |= 512;
                    z = z;
                    strO = strO;
                    break;
                case 10:
                    str2 = (String) h13VarC.y(i9eVar, 10, ocg.a, str2);
                    i |= 1024;
                    z = z;
                    strO = strO;
                    break;
                case 11:
                    str = (String) h13VarC.y(i9eVar, 11, ocg.a, str);
                    i |= 2048;
                    z = z;
                    strO = strO;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new dy0(i, strO, strO2, str5, str6, str7, str8, bool, bool2, str4, str3, str2, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        dy0 dy0Var = (dy0) obj;
        dy0Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = dy0Var.a;
        String str2 = dy0Var.l;
        String str3 = dy0Var.k;
        String str4 = dy0Var.j;
        String str5 = dy0Var.i;
        Boolean bool = dy0Var.h;
        Boolean bool2 = dy0Var.g;
        String str6 = dy0Var.f;
        String str7 = dy0Var.e;
        String str8 = dy0Var.d;
        String str9 = dy0Var.c;
        i13VarC.w(i9eVar, 0, str);
        i13VarC.w(i9eVar, 1, dy0Var.b);
        if (i13VarC.f(i9eVar) || str9 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str9);
        }
        if (i13VarC.f(i9eVar) || str8 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str8);
        }
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str7);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || bool2 != null) {
            i13VarC.z(i9eVar, 6, al1.a, bool2);
        }
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 7, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 8, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 9, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 10, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 11, ocg.a, str2);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
