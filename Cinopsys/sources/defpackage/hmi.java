package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hmi implements sv5 {
    public static final hmi a;
    private static final i9e descriptor;

    static {
        hmi hmiVar = new hmi();
        a = hmiVar;
        zlb zlbVar = new zlb("name", hmiVar, 6);
        zlbVar.l("value", false);
        zlbVar.l("url", true);
        zlbVar.l("hash", true);
        zlbVar.l("family", true);
        zlbVar.l("weight", true);
        zlbVar.l("style", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(y47.a), rn3.C(ho5.e)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String strO = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        Integer num = null;
        eo5 eo5Var = null;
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
                    str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                    i |= 2;
                    break;
                case 2:
                    str2 = (String) h13VarC.y(i9eVar, 2, ocg.a, str2);
                    i |= 4;
                    break;
                case 3:
                    str3 = (String) h13VarC.y(i9eVar, 3, ocg.a, str3);
                    i |= 8;
                    break;
                case 4:
                    num = (Integer) h13VarC.y(i9eVar, 4, y47.a, num);
                    i |= 16;
                    break;
                case 5:
                    eo5Var = (eo5) h13VarC.y(i9eVar, 5, ho5.e, eo5Var);
                    i |= 32;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new jmi(i, strO, str, str2, str3, num, eo5Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        jmi jmiVar = (jmi) obj;
        jmiVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = jmiVar.a;
        eo5 eo5Var = jmiVar.f;
        Integer num = jmiVar.e;
        String str2 = jmiVar.d;
        String str3 = jmiVar.c;
        String str4 = jmiVar.b;
        i13VarC.w(i9eVar, 0, str);
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 4, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || eo5Var != null) {
            i13VarC.z(i9eVar, 5, ho5.e, eo5Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
