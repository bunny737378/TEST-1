package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wdh implements sv5 {
    public static final wdh a;
    private static final i9e descriptor;

    static {
        wdh wdhVar = new wdh();
        a = wdhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.domain.sharecard.TitleSubject.Show", wdhVar, 3);
        zlbVar.l("firstYear", true);
        zlbVar.l("lastYear", true);
        zlbVar.l("ended", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        y47 y47Var = y47.a;
        return new id7[]{rn3.C(y47Var), rn3.C(y47Var), al1.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        boolean z2 = false;
        Integer num = null;
        Integer num2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                num = (Integer) h13VarC.y(i9eVar, 0, y47.a, num);
                i |= 1;
            } else if (iK == 1) {
                num2 = (Integer) h13VarC.y(i9eVar, 1, y47.a, num2);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                z2 = h13VarC.z(i9eVar, 2);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new ydh(i, num, num2, z2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ydh ydhVar = (ydh) obj;
        ydhVar.getClass();
        boolean z = ydhVar.c;
        Integer num = ydhVar.b;
        Integer num2 = ydhVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 0, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 1, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || z) {
            i13VarC.n(i9eVar, 2, z);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
