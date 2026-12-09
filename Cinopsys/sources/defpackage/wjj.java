package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wjj implements sv5 {
    public static final wjj a;
    private static final i9e descriptor;

    static {
        wjj wjjVar = new wjj();
        a = wjjVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrFollowEntry", wjjVar, 6);
        zlbVar.l("id", true);
        zlbVar.l("status", true);
        zlbVar.l("following", true);
        zlbVar.l("follower", true);
        zlbVar.l("follow_requested_at", true);
        zlbVar.l("follow_updated_at", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C(hg8.a);
        ocg ocgVar = ocg.a;
        id7 id7VarC2 = rn3.C(ocgVar);
        u4k u4kVar = u4k.a;
        return new id7[]{id7VarC, id7VarC2, rn3.C(u4kVar), rn3.C(u4kVar), rn3.C(ocgVar), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        Long l = null;
        String str = null;
        w4k w4kVar = null;
        w4k w4kVar2 = null;
        String str2 = null;
        String str3 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    l = (Long) h13VarC.y(i9eVar, 0, hg8.a, l);
                    i |= 1;
                    break;
                case 1:
                    str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                    i |= 2;
                    break;
                case 2:
                    w4kVar = (w4k) h13VarC.y(i9eVar, 2, u4k.a, w4kVar);
                    i |= 4;
                    break;
                case 3:
                    w4kVar2 = (w4k) h13VarC.y(i9eVar, 3, u4k.a, w4kVar2);
                    i |= 8;
                    break;
                case 4:
                    str2 = (String) h13VarC.y(i9eVar, 4, ocg.a, str2);
                    i |= 16;
                    break;
                case 5:
                    str3 = (String) h13VarC.y(i9eVar, 5, ocg.a, str3);
                    i |= 32;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new yjj(i, l, str, w4kVar, w4kVar2, str2, str3);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        yjj yjjVar = (yjj) obj;
        yjjVar.getClass();
        String str = yjjVar.f;
        String str2 = yjjVar.e;
        w4k w4kVar = yjjVar.d;
        w4k w4kVar2 = yjjVar.c;
        String str3 = yjjVar.b;
        Long l = yjjVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 0, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || w4kVar2 != null) {
            i13VarC.z(i9eVar, 2, u4k.a, w4kVar2);
        }
        if (i13VarC.f(i9eVar) || w4kVar != null) {
            i13VarC.z(i9eVar, 3, u4k.a, w4kVar);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
