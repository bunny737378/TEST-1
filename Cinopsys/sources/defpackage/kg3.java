package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kg3 implements sv5 {
    public static final kg3 a;
    private static final i9e descriptor;

    static {
        kg3 kg3Var = new kg3();
        a = kg3Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.CreateListRequest", kg3Var, 7);
        zlbVar.l("name", false);
        zlbVar.l("description", true);
        zlbVar.l("privacy", true);
        zlbVar.l("display_numbers", true);
        zlbVar.l("allow_comments", true);
        zlbVar.l("sort_by", true);
        zlbVar.l("sort_how", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        al1 al1Var = al1.a;
        return new id7[]{ocgVar, id7VarC, ocgVar, al1Var, al1Var, ocgVar, ocgVar};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        boolean z2 = false;
        boolean z3 = false;
        String strO = null;
        String str = null;
        String strO2 = null;
        String strO3 = null;
        String strO4 = null;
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
                    strO2 = h13VarC.o(i9eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    z2 = h13VarC.z(i9eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    z3 = h13VarC.z(i9eVar, 4);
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
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new mg3(i, strO, str, strO2, z2, z3, strO3, strO4);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        mg3 mg3Var = (mg3) obj;
        mg3Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = mg3Var.a;
        String str2 = mg3Var.g;
        String str3 = mg3Var.f;
        boolean z = mg3Var.e;
        boolean z2 = mg3Var.d;
        String str4 = mg3Var.c;
        String str5 = mg3Var.b;
        i13VarC.w(i9eVar, 0, str);
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || !e77.i(str4, "private")) {
            i13VarC.w(i9eVar, 2, str4);
        }
        if (i13VarC.f(i9eVar) || z2) {
            i13VarC.n(i9eVar, 3, z2);
        }
        if (i13VarC.f(i9eVar) || !z) {
            i13VarC.n(i9eVar, 4, z);
        }
        if (i13VarC.f(i9eVar) || !e77.i(str3, "rank")) {
            i13VarC.w(i9eVar, 5, str3);
        }
        if (i13VarC.f(i9eVar) || !e77.i(str2, "asc")) {
            i13VarC.w(i9eVar, 6, str2);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
