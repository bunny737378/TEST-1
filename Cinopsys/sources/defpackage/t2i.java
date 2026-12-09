package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class t2i implements sv5 {
    public static final t2i a;
    private static final i9e descriptor;

    static {
        t2i t2iVar = new t2i();
        a = t2iVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.TraktNoteItem", t2iVar, 8);
        zlbVar.l("attached_to", true);
        zlbVar.l("type", false);
        zlbVar.l("note", false);
        zlbVar.l("movie", true);
        zlbVar.l("show", true);
        zlbVar.l("season", true);
        zlbVar.l("episode", true);
        zlbVar.l("person", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(gda.a), ocg.a, q2i.a, rn3.C(j1i.a), rn3.C(fai.a), rn3.C(z8i.a), rn3.C(gxh.a), rn3.C(f3i.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Object obj = null;
        boolean z = true;
        int i = 0;
        ida idaVar = null;
        String strO = null;
        s2i s2iVar = null;
        l1i l1iVar = null;
        hai haiVar = null;
        b9i b9iVar = null;
        ixh ixhVar = null;
        h3i h3iVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    idaVar = (ida) h13VarC.y(i9eVar, 0, gda.a, idaVar);
                    i |= 1;
                    break;
                case 1:
                    strO = h13VarC.o(i9eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    s2iVar = (s2i) h13VarC.s(i9eVar, 2, q2i.a, s2iVar);
                    i |= 4;
                    break;
                case 3:
                    l1iVar = (l1i) h13VarC.y(i9eVar, 3, j1i.a, l1iVar);
                    i |= 8;
                    break;
                case 4:
                    haiVar = (hai) h13VarC.y(i9eVar, 4, fai.a, haiVar);
                    i |= 16;
                    break;
                case 5:
                    b9iVar = (b9i) h13VarC.y(i9eVar, 5, z8i.a, b9iVar);
                    i |= 32;
                    break;
                case 6:
                    ixhVar = (ixh) h13VarC.y(i9eVar, 6, gxh.a, ixhVar);
                    i |= 64;
                    break;
                case 7:
                    h3iVar = (h3i) h13VarC.y(i9eVar, 7, f3i.a, h3iVar);
                    i |= 128;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new v2i(i, idaVar, strO, s2iVar, l1iVar, haiVar, b9iVar, ixhVar, h3iVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        v2i v2iVar = (v2i) obj;
        v2iVar.getClass();
        ida idaVar = v2iVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || idaVar != null) {
            i13VarC.z(i9eVar, 0, gda.a, idaVar);
        }
        String str = v2iVar.b;
        h3i h3iVar = v2iVar.h;
        ixh ixhVar = v2iVar.g;
        b9i b9iVar = v2iVar.f;
        hai haiVar = v2iVar.e;
        l1i l1iVar = v2iVar.d;
        i13VarC.w(i9eVar, 1, str);
        i13VarC.o(i9eVar, 2, q2i.a, v2iVar.c);
        if (i13VarC.f(i9eVar) || l1iVar != null) {
            i13VarC.z(i9eVar, 3, j1i.a, l1iVar);
        }
        if (i13VarC.f(i9eVar) || haiVar != null) {
            i13VarC.z(i9eVar, 4, fai.a, haiVar);
        }
        if (i13VarC.f(i9eVar) || b9iVar != null) {
            i13VarC.z(i9eVar, 5, z8i.a, b9iVar);
        }
        if (i13VarC.f(i9eVar) || ixhVar != null) {
            i13VarC.z(i9eVar, 6, gxh.a, ixhVar);
        }
        if (i13VarC.f(i9eVar) || h3iVar != null) {
            i13VarC.z(i9eVar, 7, f3i.a, h3iVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
