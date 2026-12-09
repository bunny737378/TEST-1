package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n2i implements sv5 {
    public static final n2i a;
    private static final i9e descriptor;

    static {
        n2i n2iVar = new n2i();
        a = n2iVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.TraktNote", n2iVar, 12);
        zlbVar.l("id", false);
        zlbVar.l("notes", false);
        zlbVar.l("privacy", true);
        zlbVar.l("spoiler", true);
        zlbVar.l("created_at", true);
        zlbVar.l("updated_at", true);
        zlbVar.l("user", true);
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
        return new id7[]{y47.a, ocgVar, rn3.C(ocgVar), al1.a, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(mei.a), rn3.C(j1i.a), rn3.C(fai.a), rn3.C(z8i.a), rn3.C(gxh.a), rn3.C(f3i.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        h3i h3iVar = null;
        ixh ixhVar = null;
        b9i b9iVar = null;
        boolean z = true;
        hai haiVar = null;
        int i = 0;
        int iT = 0;
        String strO = null;
        String str = null;
        boolean z2 = false;
        String str2 = null;
        String str3 = null;
        oei oeiVar = null;
        l1i l1iVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    iT = iT;
                    z = false;
                    iT = iT;
                    break;
                case 0:
                    i |= 1;
                    iT = h13VarC.t(i9eVar, 0);
                    z = z;
                    break;
                case 1:
                    strO = h13VarC.o(i9eVar, 1);
                    i |= 2;
                    z = z;
                    break;
                case 2:
                    str = (String) h13VarC.y(i9eVar, 2, ocg.a, str);
                    i |= 4;
                    z = z;
                    iT = iT;
                    break;
                case 3:
                    z2 = h13VarC.z(i9eVar, 3);
                    i |= 8;
                    z = z;
                    break;
                case 4:
                    str2 = (String) h13VarC.y(i9eVar, 4, ocg.a, str2);
                    i |= 16;
                    z = z;
                    iT = iT;
                    break;
                case 5:
                    str3 = (String) h13VarC.y(i9eVar, 5, ocg.a, str3);
                    i |= 32;
                    z = z;
                    iT = iT;
                    break;
                case 6:
                    oeiVar = (oei) h13VarC.y(i9eVar, 6, mei.a, oeiVar);
                    i |= 64;
                    z = z;
                    iT = iT;
                    break;
                case 7:
                    l1iVar = (l1i) h13VarC.y(i9eVar, 7, j1i.a, l1iVar);
                    i |= 128;
                    z = z;
                    iT = iT;
                    break;
                case 8:
                    haiVar = (hai) h13VarC.y(i9eVar, 8, fai.a, haiVar);
                    i |= 256;
                    z = z;
                    iT = iT;
                    break;
                case 9:
                    b9iVar = (b9i) h13VarC.y(i9eVar, 9, z8i.a, b9iVar);
                    i |= 512;
                    z = z;
                    iT = iT;
                    break;
                case 10:
                    ixhVar = (ixh) h13VarC.y(i9eVar, 10, gxh.a, ixhVar);
                    i |= 1024;
                    z = z;
                    iT = iT;
                    break;
                case 11:
                    h3iVar = (h3i) h13VarC.y(i9eVar, 11, f3i.a, h3iVar);
                    i |= 2048;
                    z = z;
                    iT = iT;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new p2i(i, iT, strO, str, z2, str2, str3, oeiVar, l1iVar, haiVar, b9iVar, ixhVar, h3iVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        p2i p2iVar = (p2i) obj;
        p2iVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        int i = p2iVar.a;
        h3i h3iVar = p2iVar.l;
        ixh ixhVar = p2iVar.k;
        b9i b9iVar = p2iVar.j;
        hai haiVar = p2iVar.i;
        l1i l1iVar = p2iVar.h;
        oei oeiVar = p2iVar.g;
        String str = p2iVar.f;
        String str2 = p2iVar.e;
        boolean z = p2iVar.d;
        String str3 = p2iVar.c;
        i13VarC.v(0, i, i9eVar);
        i13VarC.w(i9eVar, 1, p2iVar.b);
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || z) {
            i13VarC.n(i9eVar, 3, z);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || oeiVar != null) {
            i13VarC.z(i9eVar, 6, mei.a, oeiVar);
        }
        if (i13VarC.f(i9eVar) || l1iVar != null) {
            i13VarC.z(i9eVar, 7, j1i.a, l1iVar);
        }
        if (i13VarC.f(i9eVar) || haiVar != null) {
            i13VarC.z(i9eVar, 8, fai.a, haiVar);
        }
        if (i13VarC.f(i9eVar) || b9iVar != null) {
            i13VarC.z(i9eVar, 9, z8i.a, b9iVar);
        }
        if (i13VarC.f(i9eVar) || ixhVar != null) {
            i13VarC.z(i9eVar, 10, gxh.a, ixhVar);
        }
        if (i13VarC.f(i9eVar) || h3iVar != null) {
            i13VarC.z(i9eVar, 11, f3i.a, h3iVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
