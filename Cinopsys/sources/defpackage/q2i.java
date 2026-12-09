package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q2i implements sv5 {
    public static final q2i a;
    private static final i9e descriptor;

    static {
        q2i q2iVar = new q2i();
        a = q2iVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.TraktNoteDetails", q2iVar, 7);
        zlbVar.l("id", false);
        zlbVar.l("notes", false);
        zlbVar.l("privacy", true);
        zlbVar.l("spoiler", true);
        zlbVar.l("created_at", true);
        zlbVar.l("updated_at", true);
        zlbVar.l("user", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{y47.a, ocgVar, rn3.C(ocgVar), al1.a, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(mei.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        int iT = 0;
        boolean z2 = false;
        String strO = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        oei oeiVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    iT = h13VarC.t(i9eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    strO = h13VarC.o(i9eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    str = (String) h13VarC.y(i9eVar, 2, ocg.a, str);
                    i |= 4;
                    break;
                case 3:
                    z2 = h13VarC.z(i9eVar, 3);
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
                case 6:
                    oeiVar = (oei) h13VarC.y(i9eVar, 6, mei.a, oeiVar);
                    i |= 64;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new s2i(i, iT, strO, str, z2, str2, str3, oeiVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        s2i s2iVar = (s2i) obj;
        s2iVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        int i = s2iVar.a;
        oei oeiVar = s2iVar.g;
        String str = s2iVar.f;
        String str2 = s2iVar.e;
        boolean z = s2iVar.d;
        String str3 = s2iVar.c;
        i13VarC.v(0, i, i9eVar);
        i13VarC.w(i9eVar, 1, s2iVar.b);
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
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
