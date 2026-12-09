package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jae implements sv5 {
    public static final jae a;
    private static final i9e descriptor;

    static {
        jae jaeVar = new jae();
        a = jaeVar;
        zlb zlbVar = new zlb("com.google.firebase.sessions.SessionDetails", jaeVar, 4);
        zlbVar.l("sessionId", false);
        zlbVar.l("firstSessionId", false);
        zlbVar.l("sessionIndex", false);
        zlbVar.l("sessionStartTimestampUs", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, ocgVar, y47.a, hg8.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        int i = 0;
        int iT = 0;
        String strO = null;
        String strO2 = null;
        long jE = 0;
        boolean z = true;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                strO = h13VarC.o(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                strO2 = h13VarC.o(i9eVar, 1);
                i |= 2;
            } else if (iK == 2) {
                iT = h13VarC.t(i9eVar, 2);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                jE = h13VarC.E(i9eVar, 3);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new lae(i, iT, jE, strO, strO2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        lae laeVar = (lae) obj;
        laeVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.w(i9eVar, 0, laeVar.a);
        i13VarC.w(i9eVar, 1, laeVar.b);
        i13VarC.v(2, laeVar.c, i9eVar);
        i13VarC.j(i9eVar, 3, laeVar.d);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
