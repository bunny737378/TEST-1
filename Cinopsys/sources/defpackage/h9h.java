package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h9h implements sv5 {
    public static final h9h a;
    private static final i9e descriptor;

    static {
        h9h h9hVar = new h9h();
        a = h9hVar;
        zlb zlbVar = new zlb("com.google.firebase.sessions.Time", h9hVar, 3);
        zlbVar.l("ms", false);
        zlbVar.l("us", true);
        zlbVar.l("seconds", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        hg8 hg8Var = hg8.a;
        return new id7[]{hg8Var, hg8Var, hg8Var};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        int i = 0;
        long jE = 0;
        long jE2 = 0;
        long jE3 = 0;
        boolean z = true;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                jE = h13VarC.E(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                jE2 = h13VarC.E(i9eVar, 1);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                jE3 = h13VarC.E(i9eVar, 2);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new j9h(i, jE, jE2, jE3);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        j9h j9hVar = (j9h) obj;
        j9hVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        long j = j9hVar.a;
        long j2 = j9hVar.c;
        long j3 = j9hVar.b;
        i13VarC.j(i9eVar, 0, j);
        if (i13VarC.f(i9eVar) || j3 != j * 1000) {
            i13VarC.j(i9eVar, 1, j3);
        }
        if (i13VarC.f(i9eVar) || j2 != j / 1000) {
            i13VarC.j(i9eVar, 2, j2);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
