package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class trc implements sv5 {
    public static final trc a;
    private static final i9e descriptor;

    static {
        trc trcVar = new trc();
        a = trcVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.ui.navigation.RatedMediaKey", trcVar, 3);
        zlbVar.l("userSlug", true);
        zlbVar.l("initialRating", true);
        zlbVar.l("initialFilter", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(ocg.a), rn3.C(y47.a), rn3.C((id7) vrc.d[2].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = vrc.d;
        boolean z = true;
        int i = 0;
        String str = null;
        Integer num = null;
        lrc lrcVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                i |= 1;
            } else if (iK == 1) {
                num = (Integer) h13VarC.y(i9eVar, 1, y47.a, num);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                lrcVar = (lrc) h13VarC.y(i9eVar, 2, (id7) zj7VarArr[2].getValue(), lrcVar);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new vrc(i, str, num, lrcVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        vrc vrcVar = (vrc) obj;
        vrcVar.getClass();
        lrc lrcVar = vrcVar.c;
        Integer num = vrcVar.b;
        String str = vrcVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = vrc.d;
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 1, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || lrcVar != null) {
            i13VarC.z(i9eVar, 2, (id7) zj7VarArr[2].getValue(), lrcVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
