package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mtj implements sv5 {
    public static final mtj a;
    private static final i9e descriptor;

    static {
        mtj mtjVar = new mtj();
        a = mtjVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrNote", mtjVar, 11);
        zlbVar.l("target", true);
        zlbVar.l("text", true);
        zlbVar.l("spoiler", true);
        zlbVar.l("status", true);
        zlbVar.l("note_added_at", true);
        zlbVar.l("note_updated_at", true);
        zlbVar.l("movie", true);
        zlbVar.l("show", true);
        zlbVar.l("season", true);
        zlbVar.l("episode", true);
        zlbVar.l("person", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        id7 id7VarC2 = rn3.C(ocgVar);
        id7 id7VarC3 = rn3.C(al1.a);
        id7 id7VarC4 = rn3.C(ocgVar);
        id7 id7VarC5 = rn3.C(ocgVar);
        id7 id7VarC6 = rn3.C(ocgVar);
        ptj ptjVar = ptj.a;
        return new id7[]{id7VarC, id7VarC2, id7VarC3, id7VarC4, id7VarC5, id7VarC6, rn3.C(ptjVar), rn3.C(ptjVar), rn3.C(ptjVar), rn3.C(ptjVar), rn3.C(ptjVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        rtj rtjVar = null;
        rtj rtjVar2 = null;
        boolean z = true;
        rtj rtjVar3 = null;
        int i = 0;
        String str = null;
        String str2 = null;
        Boolean bool = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        rtj rtjVar4 = null;
        rtj rtjVar5 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                    i |= 1;
                    break;
                case 1:
                    str2 = (String) h13VarC.y(i9eVar, 1, ocg.a, str2);
                    i |= 2;
                    break;
                case 2:
                    bool = (Boolean) h13VarC.y(i9eVar, 2, al1.a, bool);
                    i |= 4;
                    break;
                case 3:
                    str3 = (String) h13VarC.y(i9eVar, 3, ocg.a, str3);
                    i |= 8;
                    break;
                case 4:
                    str4 = (String) h13VarC.y(i9eVar, 4, ocg.a, str4);
                    i |= 16;
                    break;
                case 5:
                    str5 = (String) h13VarC.y(i9eVar, 5, ocg.a, str5);
                    i |= 32;
                    break;
                case 6:
                    rtjVar4 = (rtj) h13VarC.y(i9eVar, 6, ptj.a, rtjVar4);
                    i |= 64;
                    break;
                case 7:
                    rtjVar5 = (rtj) h13VarC.y(i9eVar, 7, ptj.a, rtjVar5);
                    i |= 128;
                    break;
                case 8:
                    rtjVar3 = (rtj) h13VarC.y(i9eVar, 8, ptj.a, rtjVar3);
                    i |= 256;
                    break;
                case 9:
                    rtjVar2 = (rtj) h13VarC.y(i9eVar, 9, ptj.a, rtjVar2);
                    i |= 512;
                    break;
                case 10:
                    rtjVar = (rtj) h13VarC.y(i9eVar, 10, ptj.a, rtjVar);
                    i |= 1024;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
            z = z;
        }
        h13VarC.a(i9eVar);
        return new otj(i, str, str2, bool, str3, str4, str5, rtjVar4, rtjVar5, rtjVar3, rtjVar2, rtjVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        otj otjVar = (otj) obj;
        otjVar.getClass();
        rtj rtjVar = otjVar.k;
        rtj rtjVar2 = otjVar.j;
        rtj rtjVar3 = otjVar.i;
        rtj rtjVar4 = otjVar.h;
        rtj rtjVar5 = otjVar.g;
        String str = otjVar.f;
        String str2 = otjVar.e;
        String str3 = otjVar.d;
        Boolean bool = otjVar.c;
        String str4 = otjVar.b;
        String str5 = otjVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 2, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || rtjVar5 != null) {
            i13VarC.z(i9eVar, 6, ptj.a, rtjVar5);
        }
        if (i13VarC.f(i9eVar) || rtjVar4 != null) {
            i13VarC.z(i9eVar, 7, ptj.a, rtjVar4);
        }
        if (i13VarC.f(i9eVar) || rtjVar3 != null) {
            i13VarC.z(i9eVar, 8, ptj.a, rtjVar3);
        }
        if (i13VarC.f(i9eVar) || rtjVar2 != null) {
            i13VarC.z(i9eVar, 9, ptj.a, rtjVar2);
        }
        if (i13VarC.f(i9eVar) || rtjVar != null) {
            i13VarC.z(i9eVar, 10, ptj.a, rtjVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
