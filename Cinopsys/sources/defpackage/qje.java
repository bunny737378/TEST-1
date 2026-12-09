package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qje implements sv5 {
    public static final qje a;
    private static final i9e descriptor;

    static {
        qje qjeVar = new qje();
        a = qjeVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.ui.navigation.ShareCardKey", qjeVar, 4);
        zlbVar.l("title", true);
        zlbVar.l("systemDark", true);
        zlbVar.l("appIcon", true);
        zlbVar.l("link", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C(une.a);
        ocg ocgVar = ocg.a;
        return new id7[]{id7VarC, al1.a, rn3.C(ocgVar), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        boolean z2 = false;
        wne wneVar = null;
        String str = null;
        String str2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                wneVar = (wne) h13VarC.y(i9eVar, 0, une.a, wneVar);
                i |= 1;
            } else if (iK == 1) {
                z2 = h13VarC.z(i9eVar, 1);
                i |= 2;
            } else if (iK == 2) {
                str = (String) h13VarC.y(i9eVar, 2, ocg.a, str);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                str2 = (String) h13VarC.y(i9eVar, 3, ocg.a, str2);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new sje(i, wneVar, z2, str, str2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        sje sjeVar = (sje) obj;
        sjeVar.getClass();
        String str = sjeVar.d;
        String str2 = sjeVar.c;
        boolean z = sjeVar.b;
        wne wneVar = sjeVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || wneVar != null) {
            i13VarC.z(i9eVar, 0, une.a, wneVar);
        }
        if (i13VarC.f(i9eVar) || z) {
            i13VarC.n(i9eVar, 1, z);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
