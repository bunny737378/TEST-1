package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wlj implements sv5 {
    public static final wlj a;
    private static final i9e descriptor;

    static {
        wlj wljVar = new wlj();
        a = wljVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrLastActivities", wljVar, 10);
        zlbVar.l("all", true);
        zlbVar.l("journal_visible_until", true);
        zlbVar.l("movies", true);
        zlbVar.l("shows", true);
        zlbVar.l("seasons", true);
        zlbVar.l("episodes", true);
        zlbVar.l("people", true);
        zlbVar.l("lists", true);
        zlbVar.l("notes", true);
        zlbVar.l("ratings", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        id7 id7VarC2 = rn3.C(ocgVar);
        y9j y9jVar = y9j.a;
        return new id7[]{id7VarC, id7VarC2, rn3.C(y9jVar), rn3.C(y9jVar), rn3.C(y9jVar), rn3.C(y9jVar), rn3.C(y9jVar), rn3.C(y9jVar), rn3.C(y9jVar), rn3.C(y9jVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        aaj aajVar = null;
        boolean z = true;
        aaj aajVar2 = null;
        int i = 0;
        String str = null;
        String str2 = null;
        aaj aajVar3 = null;
        aaj aajVar4 = null;
        aaj aajVar5 = null;
        aaj aajVar6 = null;
        aaj aajVar7 = null;
        aaj aajVar8 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                    i |= 1;
                    break;
                case 1:
                    str2 = (String) h13VarC.y(i9eVar, 1, ocg.a, str2);
                    i |= 2;
                    break;
                case 2:
                    aajVar3 = (aaj) h13VarC.y(i9eVar, 2, y9j.a, aajVar3);
                    i |= 4;
                    break;
                case 3:
                    aajVar4 = (aaj) h13VarC.y(i9eVar, 3, y9j.a, aajVar4);
                    i |= 8;
                    break;
                case 4:
                    aajVar5 = (aaj) h13VarC.y(i9eVar, 4, y9j.a, aajVar5);
                    i |= 16;
                    break;
                case 5:
                    aajVar6 = (aaj) h13VarC.y(i9eVar, 5, y9j.a, aajVar6);
                    i |= 32;
                    break;
                case 6:
                    aajVar7 = (aaj) h13VarC.y(i9eVar, 6, y9j.a, aajVar7);
                    i |= 64;
                    break;
                case 7:
                    aajVar8 = (aaj) h13VarC.y(i9eVar, 7, y9j.a, aajVar8);
                    i |= 128;
                    break;
                case 8:
                    aajVar2 = (aaj) h13VarC.y(i9eVar, 8, y9j.a, aajVar2);
                    i |= 256;
                    break;
                case 9:
                    aajVar = (aaj) h13VarC.y(i9eVar, 9, y9j.a, aajVar);
                    i |= 512;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new ylj(i, str, str2, aajVar3, aajVar4, aajVar5, aajVar6, aajVar7, aajVar8, aajVar2, aajVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ylj yljVar = (ylj) obj;
        yljVar.getClass();
        aaj aajVar = yljVar.j;
        aaj aajVar2 = yljVar.i;
        aaj aajVar3 = yljVar.h;
        aaj aajVar4 = yljVar.g;
        aaj aajVar5 = yljVar.f;
        aaj aajVar6 = yljVar.e;
        aaj aajVar7 = yljVar.d;
        aaj aajVar8 = yljVar.c;
        String str = yljVar.b;
        String str2 = yljVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || aajVar8 != null) {
            i13VarC.z(i9eVar, 2, y9j.a, aajVar8);
        }
        if (i13VarC.f(i9eVar) || aajVar7 != null) {
            i13VarC.z(i9eVar, 3, y9j.a, aajVar7);
        }
        if (i13VarC.f(i9eVar) || aajVar6 != null) {
            i13VarC.z(i9eVar, 4, y9j.a, aajVar6);
        }
        if (i13VarC.f(i9eVar) || aajVar5 != null) {
            i13VarC.z(i9eVar, 5, y9j.a, aajVar5);
        }
        if (i13VarC.f(i9eVar) || aajVar4 != null) {
            i13VarC.z(i9eVar, 6, y9j.a, aajVar4);
        }
        if (i13VarC.f(i9eVar) || aajVar3 != null) {
            i13VarC.z(i9eVar, 7, y9j.a, aajVar3);
        }
        if (i13VarC.f(i9eVar) || aajVar2 != null) {
            i13VarC.z(i9eVar, 8, y9j.a, aajVar2);
        }
        if (i13VarC.f(i9eVar) || aajVar != null) {
            i13VarC.z(i9eVar, 9, y9j.a, aajVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
