package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ypf implements sv5 {
    public static final ypf a;
    private static final i9e descriptor;

    static {
        ypf ypfVar = new ypf();
        a = ypfVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.content.SimklTrailer", ypfVar, 3);
        zlbVar.l("youtube", true);
        zlbVar.l("name", true);
        zlbVar.l("size", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(y47.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        String str2 = null;
        Integer num = null;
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
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                num = (Integer) h13VarC.y(i9eVar, 2, y47.a, num);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new aqf(i, num, str, str2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        aqf aqfVar = (aqf) obj;
        aqfVar.getClass();
        Integer num = aqfVar.c;
        String str = aqfVar.b;
        String str2 = aqfVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 2, y47.a, num);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
