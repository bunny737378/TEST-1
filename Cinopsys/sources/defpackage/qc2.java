package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qc2 implements sv5 {
    public static final qc2 a;
    private static final i9e descriptor;

    static {
        qc2 qc2Var = new qc2();
        a = qc2Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.database.backup.CinopsysDualBackup", qc2Var, 9);
        zlbVar.l("activeBackend", false);
        zlbVar.l("appVersion", false);
        zlbVar.l("schemaVersion", false);
        zlbVar.l("trakt", true);
        zlbVar.l("simkl", true);
        zlbVar.l("mdblist", true);
        zlbVar.l("wetrakr", true);
        zlbVar.l("profile", true);
        zlbVar.l("settings", true);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        ec2 ec2Var = ec2.a;
        return new id7[]{sc2.j[0].getValue(), ocg.a, y47.a, rn3.C(ec2Var), rn3.C(ec2Var), rn3.C(ec2Var), rn3.C(ec2Var), rn3.C(wb8.a), rn3.C(rfe.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = sc2.j;
        tfe tfeVar = null;
        boolean z = true;
        yb8 yb8Var = null;
        int i = 0;
        wv0 wv0Var = null;
        String strO = null;
        int iT = 0;
        gc2 gc2Var = null;
        gc2 gc2Var2 = null;
        gc2 gc2Var3 = null;
        gc2 gc2Var4 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    wv0Var = (wv0) h13VarC.s(i9eVar, 0, (id7) zj7VarArr[0].getValue(), wv0Var);
                    i |= 1;
                    break;
                case 1:
                    strO = h13VarC.o(i9eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    iT = h13VarC.t(i9eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    gc2Var = (gc2) h13VarC.y(i9eVar, 3, ec2.a, gc2Var);
                    i |= 8;
                    break;
                case 4:
                    gc2Var2 = (gc2) h13VarC.y(i9eVar, 4, ec2.a, gc2Var2);
                    i |= 16;
                    break;
                case 5:
                    gc2Var3 = (gc2) h13VarC.y(i9eVar, 5, ec2.a, gc2Var3);
                    i |= 32;
                    break;
                case 6:
                    gc2Var4 = (gc2) h13VarC.y(i9eVar, 6, ec2.a, gc2Var4);
                    i |= 64;
                    break;
                case 7:
                    yb8Var = (yb8) h13VarC.y(i9eVar, 7, wb8.a, yb8Var);
                    i |= 128;
                    break;
                case 8:
                    tfeVar = (tfe) h13VarC.y(i9eVar, 8, rfe.a, tfeVar);
                    i |= 256;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new sc2(i, wv0Var, strO, iT, gc2Var, gc2Var2, gc2Var3, gc2Var4, yb8Var, tfeVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        sc2 sc2Var = (sc2) obj;
        sc2Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        id7 id7Var = (id7) sc2.j[0].getValue();
        wv0 wv0Var = sc2Var.a;
        tfe tfeVar = sc2Var.i;
        yb8 yb8Var = sc2Var.h;
        gc2 gc2Var = sc2Var.g;
        gc2 gc2Var2 = sc2Var.f;
        gc2 gc2Var3 = sc2Var.e;
        gc2 gc2Var4 = sc2Var.d;
        i13VarC.o(i9eVar, 0, id7Var, wv0Var);
        i13VarC.w(i9eVar, 1, sc2Var.b);
        i13VarC.v(2, sc2Var.c, i9eVar);
        if (i13VarC.f(i9eVar) || gc2Var4 != null) {
            i13VarC.z(i9eVar, 3, ec2.a, gc2Var4);
        }
        if (i13VarC.f(i9eVar) || gc2Var3 != null) {
            i13VarC.z(i9eVar, 4, ec2.a, gc2Var3);
        }
        if (i13VarC.f(i9eVar) || gc2Var2 != null) {
            i13VarC.z(i9eVar, 5, ec2.a, gc2Var2);
        }
        if (i13VarC.f(i9eVar) || gc2Var != null) {
            i13VarC.z(i9eVar, 6, ec2.a, gc2Var);
        }
        if (i13VarC.f(i9eVar) || yb8Var != null) {
            i13VarC.z(i9eVar, 7, wb8.a, yb8Var);
        }
        if (i13VarC.f(i9eVar) || tfeVar != null) {
            i13VarC.z(i9eVar, 8, rfe.a, tfeVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
