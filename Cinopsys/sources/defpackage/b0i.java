package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b0i implements sv5 {
    public static final b0i a;
    private static final i9e descriptor;

    static {
        b0i b0iVar = new b0i();
        a = b0iVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktListItem", b0iVar, 10);
        zlbVar.l("rank", true);
        zlbVar.l("id", true);
        zlbVar.l("listed_at", true);
        zlbVar.l("notes", true);
        zlbVar.l("type", true);
        zlbVar.l("movie", true);
        zlbVar.l("show", true);
        zlbVar.l("season", true);
        zlbVar.l("episode", true);
        zlbVar.l("person", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        hg8 hg8Var = hg8.a;
        id7 id7VarC = rn3.C(hg8Var);
        id7 id7VarC2 = rn3.C(hg8Var);
        ocg ocgVar = ocg.a;
        return new id7[]{id7VarC, id7VarC2, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(j1i.a), rn3.C(fai.a), rn3.C(n8i.a), rn3.C(xwh.a), rn3.C(f3i.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        h3i h3iVar = null;
        boolean z = true;
        zwh zwhVar = null;
        int i = 0;
        Long l = null;
        Long l2 = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        l1i l1iVar = null;
        hai haiVar = null;
        p8i p8iVar = null;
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
                    l2 = (Long) h13VarC.y(i9eVar, 1, hg8.a, l2);
                    i |= 2;
                    break;
                case 2:
                    str = (String) h13VarC.y(i9eVar, 2, ocg.a, str);
                    i |= 4;
                    break;
                case 3:
                    str2 = (String) h13VarC.y(i9eVar, 3, ocg.a, str2);
                    i |= 8;
                    break;
                case 4:
                    str3 = (String) h13VarC.y(i9eVar, 4, ocg.a, str3);
                    i |= 16;
                    break;
                case 5:
                    l1iVar = (l1i) h13VarC.y(i9eVar, 5, j1i.a, l1iVar);
                    i |= 32;
                    break;
                case 6:
                    haiVar = (hai) h13VarC.y(i9eVar, 6, fai.a, haiVar);
                    i |= 64;
                    break;
                case 7:
                    p8iVar = (p8i) h13VarC.y(i9eVar, 7, n8i.a, p8iVar);
                    i |= 128;
                    break;
                case 8:
                    zwhVar = (zwh) h13VarC.y(i9eVar, 8, xwh.a, zwhVar);
                    i |= 256;
                    break;
                case 9:
                    h3iVar = (h3i) h13VarC.y(i9eVar, 9, f3i.a, h3iVar);
                    i |= 512;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new d0i(i, l, l2, str, str2, str3, l1iVar, haiVar, p8iVar, zwhVar, h3iVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        d0i d0iVar = (d0i) obj;
        d0iVar.getClass();
        h3i h3iVar = d0iVar.j;
        zwh zwhVar = d0iVar.i;
        p8i p8iVar = d0iVar.h;
        hai haiVar = d0iVar.g;
        l1i l1iVar = d0iVar.f;
        String str = d0iVar.e;
        String str2 = d0iVar.d;
        String str3 = d0iVar.c;
        Long l = d0iVar.b;
        Long l2 = d0iVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || l2 != null) {
            i13VarC.z(i9eVar, 0, hg8.a, l2);
        }
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 1, hg8.a, l);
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
        if (i13VarC.f(i9eVar) || l1iVar != null) {
            i13VarC.z(i9eVar, 5, j1i.a, l1iVar);
        }
        if (i13VarC.f(i9eVar) || haiVar != null) {
            i13VarC.z(i9eVar, 6, fai.a, haiVar);
        }
        if (i13VarC.f(i9eVar) || p8iVar != null) {
            i13VarC.z(i9eVar, 7, n8i.a, p8iVar);
        }
        if (i13VarC.f(i9eVar) || zwhVar != null) {
            i13VarC.z(i9eVar, 8, xwh.a, zwhVar);
        }
        if (i13VarC.f(i9eVar) || h3iVar != null) {
            i13VarC.z(i9eVar, 9, f3i.a, h3iVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
