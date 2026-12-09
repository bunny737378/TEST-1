package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cae implements sv5 {
    public static final cae a;
    private static final i9e descriptor;

    static {
        cae caeVar = new cae();
        a = caeVar;
        zlb zlbVar = new zlb("com.google.firebase.sessions.settings.SessionConfigs", caeVar, 5);
        zlbVar.l("sessionsEnabled", false);
        zlbVar.l("sessionSamplingRate", false);
        zlbVar.l("sessionTimeoutSeconds", false);
        zlbVar.l("cacheDurationSeconds", false);
        zlbVar.l("cacheUpdatedTimeSeconds", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C(al1.a);
        id7 id7VarC2 = rn3.C(te4.a);
        y47 y47Var = y47.a;
        return new id7[]{id7VarC, id7VarC2, rn3.C(y47Var), rn3.C(y47Var), rn3.C(hg8.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        Boolean bool = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                bool = (Boolean) h13VarC.y(i9eVar, 0, al1.a, bool);
                i |= 1;
            } else if (iK == 1) {
                d = (Double) h13VarC.y(i9eVar, 1, te4.a, d);
                i |= 2;
            } else if (iK == 2) {
                num = (Integer) h13VarC.y(i9eVar, 2, y47.a, num);
                i |= 4;
            } else if (iK == 3) {
                num2 = (Integer) h13VarC.y(i9eVar, 3, y47.a, num2);
                i |= 8;
            } else {
                if (iK != 4) {
                    qp3.d(iK);
                    return null;
                }
                l = (Long) h13VarC.y(i9eVar, 4, hg8.a, l);
                i |= 16;
            }
        }
        h13VarC.a(i9eVar);
        return new eae(i, bool, d, num, num2, l);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        eae eaeVar = (eae) obj;
        eaeVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.z(i9eVar, 0, al1.a, eaeVar.a);
        i13VarC.z(i9eVar, 1, te4.a, eaeVar.b);
        y47 y47Var = y47.a;
        i13VarC.z(i9eVar, 2, y47Var, eaeVar.c);
        i13VarC.z(i9eVar, 3, y47Var, eaeVar.d);
        i13VarC.z(i9eVar, 4, hg8.a, eaeVar.e);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
