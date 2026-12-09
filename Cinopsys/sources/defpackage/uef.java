package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class uef implements sv5 {
    public static final uef a;
    private static final i9e descriptor;

    static {
        uef uefVar = new uef();
        a = uefVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.SimklListWriteRequest", uefVar, 5);
        zlbVar.l("name", true);
        zlbVar.l("media_type", true);
        zlbVar.l("privacy", true);
        zlbVar.l("description", true);
        zlbVar.l("display_number", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(dbf.a), rn3.C(al1.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        fbf fbfVar = null;
        Boolean bool = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                i |= 1;
            } else if (iK == 1) {
                str2 = (String) h13VarC.y(i9eVar, 1, ocg.a, str2);
                i |= 2;
            } else if (iK == 2) {
                str3 = (String) h13VarC.y(i9eVar, 2, ocg.a, str3);
                i |= 4;
            } else if (iK == 3) {
                fbfVar = (fbf) h13VarC.y(i9eVar, 3, dbf.a, fbfVar);
                i |= 8;
            } else {
                if (iK != 4) {
                    qp3.d(iK);
                    return null;
                }
                bool = (Boolean) h13VarC.y(i9eVar, 4, al1.a, bool);
                i |= 16;
            }
        }
        h13VarC.a(i9eVar);
        return new wef(i, str, str2, str3, fbfVar, bool);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        wef wefVar = (wef) obj;
        wefVar.getClass();
        Boolean bool = wefVar.e;
        fbf fbfVar = wefVar.d;
        String str = wefVar.c;
        String str2 = wefVar.b;
        String str3 = wefVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || fbfVar != null) {
            i13VarC.z(i9eVar, 3, dbf.a, fbfVar);
        }
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 4, al1.a, bool);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
