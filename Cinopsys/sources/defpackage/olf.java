package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class olf implements sv5 {
    public static final olf a;
    private static final i9e descriptor;

    static {
        olf olfVar = new olf();
        a = olfVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.content.SimklRelationDto", olfVar, 8);
        zlbVar.l("title", true);
        zlbVar.l("en_title", true);
        zlbVar.l("year", true);
        zlbVar.l("poster", true);
        zlbVar.l("anime_type", true);
        zlbVar.l("relation_type", true);
        zlbVar.l("is_direct", true);
        zlbVar.l("ids", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(y47.a), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(al1.a), rn3.C(vaf.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Object obj = null;
        boolean z = true;
        int i = 0;
        String str = null;
        String str2 = null;
        Integer num = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        Boolean bool = null;
        xaf xafVar = null;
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
                    num = (Integer) h13VarC.y(i9eVar, 2, y47.a, num);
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
                    bool = (Boolean) h13VarC.y(i9eVar, 6, al1.a, bool);
                    i |= 64;
                    break;
                case 7:
                    xafVar = (xaf) h13VarC.y(i9eVar, 7, vaf.a, xafVar);
                    i |= 128;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new qlf(i, str, str2, num, str3, str4, str5, bool, xafVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        qlf qlfVar = (qlf) obj;
        qlfVar.getClass();
        xaf xafVar = qlfVar.h;
        Boolean bool = qlfVar.g;
        String str = qlfVar.f;
        String str2 = qlfVar.e;
        String str3 = qlfVar.d;
        Integer num = qlfVar.c;
        String str4 = qlfVar.b;
        String str5 = qlfVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 2, y47.a, num);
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
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 6, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || xafVar != null) {
            i13VarC.z(i9eVar, 7, vaf.a, xafVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
