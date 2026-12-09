package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bl2 implements sv5 {
    public static final bl2 a;
    private static final i9e descriptor;

    static {
        bl2 bl2Var = new bl2();
        a = bl2Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.CollectionMetadata", bl2Var, 6);
        zlbVar.l("media_type", true);
        zlbVar.l("resolution", true);
        zlbVar.l("hdr", true);
        zlbVar.l("audio", true);
        zlbVar.l("audio_channels", true);
        zlbVar.l("3d", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(lq7.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        Boolean bool = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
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
                    str3 = (String) h13VarC.y(i9eVar, 2, ocg.a, str3);
                    i |= 4;
                    break;
                case 3:
                    str4 = (String) h13VarC.y(i9eVar, 3, ocg.a, str4);
                    i |= 8;
                    break;
                case 4:
                    str5 = (String) h13VarC.y(i9eVar, 4, ocg.a, str5);
                    i |= 16;
                    break;
                case 5:
                    bool = (Boolean) h13VarC.y(i9eVar, 5, lq7.a, bool);
                    i |= 32;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new dl2(i, bool, str, str2, str3, str4, str5);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        dl2 dl2Var = (dl2) obj;
        dl2Var.getClass();
        Boolean bool = dl2Var.f;
        String str = dl2Var.e;
        String str2 = dl2Var.d;
        String str3 = dl2Var.c;
        String str4 = dl2Var.b;
        String str5 = dl2Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 5, lq7.a, bool);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
