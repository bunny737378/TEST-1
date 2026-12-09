package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x48 implements sv5 {
    public static final x48 a;
    private static final i9e descriptor;

    static {
        x48 x48Var = new x48();
        a = x48Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.database.entity.ListMetadataPayload", x48Var, 11);
        zlbVar.l("localId", false);
        zlbVar.l("name", false);
        zlbVar.l("description", true);
        zlbVar.l("privacy", true);
        zlbVar.l("displayNumbers", true);
        zlbVar.l("allowComments", true);
        zlbVar.l("sortBy", true);
        zlbVar.l("sortHow", true);
        zlbVar.l("allowCommentsChanged", true);
        zlbVar.l("descriptionChanged", true);
        zlbVar.l("displayNumbersChanged", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        al1 al1Var = al1.a;
        return new id7[]{ocgVar, ocgVar, id7VarC, ocgVar, al1Var, al1Var, ocgVar, ocgVar, al1Var, al1Var, al1Var};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Object obj = null;
        boolean z = true;
        int i = 0;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        String strO = null;
        String strO2 = null;
        String str = null;
        String strO3 = null;
        String strO4 = null;
        String strO5 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    strO = h13VarC.o(i9eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    strO2 = h13VarC.o(i9eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    str = (String) h13VarC.y(i9eVar, 2, ocg.a, str);
                    i |= 4;
                    break;
                case 3:
                    strO3 = h13VarC.o(i9eVar, 3);
                    i |= 8;
                    continue;
                case 4:
                    z2 = h13VarC.z(i9eVar, 4);
                    i |= 16;
                    continue;
                case 5:
                    z3 = h13VarC.z(i9eVar, 5);
                    i |= 32;
                    continue;
                case 6:
                    strO4 = h13VarC.o(i9eVar, 6);
                    i |= 64;
                    continue;
                case 7:
                    strO5 = h13VarC.o(i9eVar, 7);
                    i |= 128;
                    continue;
                case 8:
                    z4 = h13VarC.z(i9eVar, 8);
                    i |= 256;
                    continue;
                case 9:
                    z5 = h13VarC.z(i9eVar, 9);
                    i |= 512;
                    continue;
                case 10:
                    z6 = h13VarC.z(i9eVar, 10);
                    i |= 1024;
                    continue;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new z48(i, strO, strO2, str, strO3, z2, z3, strO4, strO5, z4, z5, z6);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        z48 z48Var = (z48) obj;
        z48Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = z48Var.a;
        boolean z = z48Var.k;
        boolean z2 = z48Var.j;
        boolean z3 = z48Var.i;
        String str2 = z48Var.h;
        String str3 = z48Var.g;
        boolean z4 = z48Var.f;
        boolean z5 = z48Var.e;
        String str4 = z48Var.d;
        String str5 = z48Var.c;
        i13VarC.w(i9eVar, 0, str);
        i13VarC.w(i9eVar, 1, z48Var.b);
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || !e77.i(str4, "private")) {
            i13VarC.w(i9eVar, 3, str4);
        }
        if (i13VarC.f(i9eVar) || z5) {
            i13VarC.n(i9eVar, 4, z5);
        }
        if (i13VarC.f(i9eVar) || !z4) {
            i13VarC.n(i9eVar, 5, z4);
        }
        if (i13VarC.f(i9eVar) || !e77.i(str3, "rank")) {
            i13VarC.w(i9eVar, 6, str3);
        }
        if (i13VarC.f(i9eVar) || !e77.i(str2, "asc")) {
            i13VarC.w(i9eVar, 7, str2);
        }
        if (i13VarC.f(i9eVar) || z3) {
            i13VarC.n(i9eVar, 8, z3);
        }
        if (i13VarC.f(i9eVar) || z2) {
            i13VarC.n(i9eVar, 9, z2);
        }
        if (i13VarC.f(i9eVar) || z) {
            i13VarC.n(i9eVar, 10, z);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
