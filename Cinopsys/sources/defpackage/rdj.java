package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rdj implements sv5 {
    public static final rdj a;
    private static final i9e descriptor;

    static {
        rdj rdjVar = new rdj();
        a = rdjVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrCommentPost", rdjVar, 8);
        zlbVar.l("movie", true);
        zlbVar.l("show", true);
        zlbVar.l("season", true);
        zlbVar.l("episode", true);
        zlbVar.l("list", true);
        zlbVar.l("text", false);
        zlbVar.l("spoiler", true);
        zlbVar.l("attachment", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        pej pejVar = pej.a;
        return new id7[]{rn3.C(pejVar), rn3.C(pejVar), rn3.C(pejVar), rn3.C(pejVar), rn3.C(pejVar), ocg.a, al1.a, rn3.C(laj.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Object obj = null;
        boolean z = true;
        int i = 0;
        boolean z2 = false;
        rej rejVar = null;
        rej rejVar2 = null;
        rej rejVar3 = null;
        rej rejVar4 = null;
        rej rejVar5 = null;
        String strO = null;
        naj najVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    rejVar = (rej) h13VarC.y(i9eVar, 0, pej.a, rejVar);
                    i |= 1;
                    break;
                case 1:
                    rejVar2 = (rej) h13VarC.y(i9eVar, 1, pej.a, rejVar2);
                    i |= 2;
                    break;
                case 2:
                    rejVar3 = (rej) h13VarC.y(i9eVar, 2, pej.a, rejVar3);
                    i |= 4;
                    break;
                case 3:
                    rejVar4 = (rej) h13VarC.y(i9eVar, 3, pej.a, rejVar4);
                    i |= 8;
                    break;
                case 4:
                    rejVar5 = (rej) h13VarC.y(i9eVar, 4, pej.a, rejVar5);
                    i |= 16;
                    break;
                case 5:
                    strO = h13VarC.o(i9eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    z2 = h13VarC.z(i9eVar, 6);
                    i |= 64;
                    break;
                case 7:
                    najVar = (naj) h13VarC.y(i9eVar, 7, laj.a, najVar);
                    i |= 128;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new tdj(i, rejVar, rejVar2, rejVar3, rejVar4, rejVar5, strO, z2, najVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        tdj tdjVar = (tdj) obj;
        tdjVar.getClass();
        rej rejVar = tdjVar.e;
        rej rejVar2 = tdjVar.d;
        rej rejVar3 = tdjVar.c;
        rej rejVar4 = tdjVar.b;
        rej rejVar5 = tdjVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || rejVar5 != null) {
            i13VarC.z(i9eVar, 0, pej.a, rejVar5);
        }
        if (i13VarC.f(i9eVar) || rejVar4 != null) {
            i13VarC.z(i9eVar, 1, pej.a, rejVar4);
        }
        if (i13VarC.f(i9eVar) || rejVar3 != null) {
            i13VarC.z(i9eVar, 2, pej.a, rejVar3);
        }
        if (i13VarC.f(i9eVar) || rejVar2 != null) {
            i13VarC.z(i9eVar, 3, pej.a, rejVar2);
        }
        if (i13VarC.f(i9eVar) || rejVar != null) {
            i13VarC.z(i9eVar, 4, pej.a, rejVar);
        }
        String str = tdjVar.f;
        naj najVar = tdjVar.h;
        boolean z = tdjVar.g;
        i13VarC.w(i9eVar, 5, str);
        if (i13VarC.f(i9eVar) || z) {
            i13VarC.n(i9eVar, 6, z);
        }
        if (i13VarC.f(i9eVar) || najVar != null) {
            i13VarC.z(i9eVar, 7, laj.a, najVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
