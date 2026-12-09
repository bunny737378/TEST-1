package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d5b implements sv5 {
    public static final d5b a;
    private static final i9e descriptor;

    static {
        d5b d5bVar = new d5b();
        a = d5bVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.PartialIconComponent", d5bVar, 9);
        zlbVar.l("visible", true);
        zlbVar.l("base_url", true);
        zlbVar.l("icon_name", true);
        zlbVar.l("formats", true);
        zlbVar.l("size", true);
        zlbVar.l("color", true);
        zlbVar.l("padding", true);
        zlbVar.l("margin", true);
        zlbVar.l("icon_background", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C(al1.a);
        ocg ocgVar = ocg.a;
        id7 id7VarC2 = rn3.C(ocgVar);
        id7 id7VarC3 = rn3.C(ocgVar);
        id7 id7VarC4 = rn3.C(ds6.a);
        id7 id7VarC5 = rn3.C(usf.a);
        id7 id7VarC6 = rn3.C(zm2.a);
        i1b i1bVar = i1b.a;
        return new id7[]{id7VarC, id7VarC2, id7VarC3, id7VarC4, id7VarC5, id7VarC6, rn3.C(i1bVar), rn3.C(i1bVar), rn3.C(gs6.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Object obj = null;
        boolean z = true;
        is6 is6Var = null;
        Boolean bool = null;
        String str = null;
        String str2 = null;
        fs6 fs6Var = null;
        xsf xsfVar = null;
        bn2 bn2Var = null;
        l1b l1bVar = null;
        l1b l1bVar2 = null;
        int i = 0;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    bool = (Boolean) h13VarC.y(i9eVar, 0, al1.a, bool);
                    i |= 1;
                    break;
                case 1:
                    str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                    i |= 2;
                    break;
                case 2:
                    str2 = (String) h13VarC.y(i9eVar, 2, ocg.a, str2);
                    i |= 4;
                    break;
                case 3:
                    fs6Var = (fs6) h13VarC.y(i9eVar, 3, ds6.a, fs6Var);
                    i |= 8;
                    break;
                case 4:
                    xsfVar = (xsf) h13VarC.y(i9eVar, 4, usf.a, xsfVar);
                    i |= 16;
                    break;
                case 5:
                    bn2Var = (bn2) h13VarC.y(i9eVar, 5, zm2.a, bn2Var);
                    i |= 32;
                    break;
                case 6:
                    l1bVar = (l1b) h13VarC.y(i9eVar, 6, i1b.a, l1bVar);
                    i |= 64;
                    break;
                case 7:
                    l1bVar2 = (l1b) h13VarC.y(i9eVar, 7, i1b.a, l1bVar2);
                    i |= 128;
                    break;
                case 8:
                    is6Var = (is6) h13VarC.y(i9eVar, 8, gs6.a, is6Var);
                    i |= 256;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new f5b(i, bool, str, str2, fs6Var, xsfVar, bn2Var, l1bVar, l1bVar2, is6Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        f5b f5bVar = (f5b) obj;
        f5bVar.getClass();
        is6 is6Var = f5bVar.i;
        l1b l1bVar = f5bVar.h;
        l1b l1bVar2 = f5bVar.g;
        bn2 bn2Var = f5bVar.f;
        xsf xsfVar = f5bVar.e;
        fs6 fs6Var = f5bVar.d;
        String str = f5bVar.c;
        String str2 = f5bVar.b;
        Boolean bool = f5bVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || !e77.i(bool, Boolean.TRUE)) {
            i13VarC.z(i9eVar, 0, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || fs6Var != null) {
            i13VarC.z(i9eVar, 3, ds6.a, fs6Var);
        }
        if (i13VarC.f(i9eVar) || xsfVar != null) {
            i13VarC.z(i9eVar, 4, usf.a, xsfVar);
        }
        if (i13VarC.f(i9eVar) || bn2Var != null) {
            i13VarC.z(i9eVar, 5, zm2.a, bn2Var);
        }
        if (i13VarC.f(i9eVar) || l1bVar2 != null) {
            i13VarC.z(i9eVar, 6, i1b.a, l1bVar2);
        }
        if (i13VarC.f(i9eVar) || l1bVar != null) {
            i13VarC.z(i9eVar, 7, i1b.a, l1bVar);
        }
        if (i13VarC.f(i9eVar) || is6Var != null) {
            i13VarC.z(i9eVar, 8, gs6.a, is6Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
