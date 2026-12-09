package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s5b implements sv5 {
    public static final s5b a;
    private static final i9e descriptor;

    static {
        s5b s5bVar = new s5b();
        a = s5bVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.PartialTextComponent", s5bVar, 12);
        zlbVar.l("visible", true);
        zlbVar.l("text_lid", true);
        zlbVar.l("color", true);
        zlbVar.l("background_color", true);
        zlbVar.l("font_name", true);
        zlbVar.l("font_weight", true);
        zlbVar.l("font_weight_int", true);
        zlbVar.l("font_size", true);
        zlbVar.l("horizontal_alignment", true);
        zlbVar.l("size", true);
        zlbVar.l("padding", true);
        zlbVar.l("margin", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C(al1.a);
        id7 id7VarC2 = rn3.C(be8.a);
        zm2 zm2Var = zm2.a;
        id7 id7VarC3 = rn3.C(zm2Var);
        id7 id7VarC4 = rn3.C(zm2Var);
        id7 id7VarC5 = rn3.C(cn5.a);
        id7 id7VarC6 = rn3.C(so5.e);
        id7 id7VarC7 = rn3.C(y47.a);
        id7 id7VarC8 = rn3.C(co5.a);
        id7 id7VarC9 = rn3.C(xk6.e);
        id7 id7VarC10 = rn3.C(usf.a);
        i1b i1bVar = i1b.a;
        return new id7[]{id7VarC, id7VarC2, id7VarC3, id7VarC4, id7VarC5, id7VarC6, id7VarC7, id7VarC8, id7VarC9, id7VarC10, rn3.C(i1bVar), rn3.C(i1bVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        l1b l1bVar = null;
        l1b l1bVar2 = null;
        xsf xsfVar = null;
        boolean z = true;
        wk6 wk6Var = null;
        int i = 0;
        Boolean bool = null;
        String str = null;
        bn2 bn2Var = null;
        bn2 bn2Var2 = null;
        String str2 = null;
        oo5 oo5Var = null;
        Integer num = null;
        Integer num2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    l1bVar = l1bVar;
                    break;
                case 0:
                    bool = (Boolean) h13VarC.y(i9eVar, 0, al1.a, bool);
                    i |= 1;
                    z = z;
                    l1bVar = l1bVar;
                    break;
                case 1:
                    de8 de8Var = (de8) h13VarC.y(i9eVar, 1, be8.a, str != null ? new de8(str) : null);
                    i |= 2;
                    str = de8Var != null ? de8Var.a : null;
                    z = z;
                    bool = bool;
                    break;
                case 2:
                    bn2Var = (bn2) h13VarC.y(i9eVar, 2, zm2.a, bn2Var);
                    i |= 4;
                    z = z;
                    bool = bool;
                    break;
                case 3:
                    bn2Var2 = (bn2) h13VarC.y(i9eVar, 3, zm2.a, bn2Var2);
                    i |= 8;
                    z = z;
                    bool = bool;
                    break;
                case 4:
                    en5 en5Var = (en5) h13VarC.y(i9eVar, 4, cn5.a, str2 != null ? new en5(str2) : null);
                    str2 = en5Var != null ? en5Var.a : null;
                    i |= 16;
                    z = z;
                    bool = bool;
                    break;
                case 5:
                    oo5Var = (oo5) h13VarC.y(i9eVar, 5, so5.e, oo5Var);
                    i |= 32;
                    z = z;
                    bool = bool;
                    break;
                case 6:
                    num = (Integer) h13VarC.y(i9eVar, 6, y47.a, num);
                    i |= 64;
                    z = z;
                    bool = bool;
                    break;
                case 7:
                    num2 = (Integer) h13VarC.y(i9eVar, 7, co5.a, num2);
                    i |= 128;
                    z = z;
                    bool = bool;
                    break;
                case 8:
                    wk6Var = (wk6) h13VarC.y(i9eVar, 8, xk6.e, wk6Var);
                    i |= 256;
                    z = z;
                    bool = bool;
                    break;
                case 9:
                    xsfVar = (xsf) h13VarC.y(i9eVar, 9, usf.a, xsfVar);
                    i |= 512;
                    z = z;
                    bool = bool;
                    break;
                case 10:
                    l1bVar2 = (l1b) h13VarC.y(i9eVar, 10, i1b.a, l1bVar2);
                    i |= 1024;
                    z = z;
                    bool = bool;
                    break;
                case 11:
                    l1bVar = (l1b) h13VarC.y(i9eVar, 11, i1b.a, l1bVar);
                    i |= 2048;
                    z = z;
                    bool = bool;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new u5b(i, bool, str, bn2Var, bn2Var2, str2, oo5Var, num, num2, wk6Var, xsfVar, l1bVar2, l1bVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        u5b u5bVar = (u5b) obj;
        u5bVar.getClass();
        l1b l1bVar = u5bVar.l;
        l1b l1bVar2 = u5bVar.k;
        xsf xsfVar = u5bVar.j;
        wk6 wk6Var = u5bVar.i;
        Integer num = u5bVar.h;
        Integer num2 = u5bVar.g;
        oo5 oo5Var = u5bVar.f;
        String str = u5bVar.e;
        bn2 bn2Var = u5bVar.d;
        bn2 bn2Var2 = u5bVar.c;
        String str2 = u5bVar.b;
        Boolean bool = u5bVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || !e77.i(bool, Boolean.TRUE)) {
            i13VarC.z(i9eVar, 0, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 1, be8.a, str2 != null ? new de8(str2) : null);
        }
        if (i13VarC.f(i9eVar) || bn2Var2 != null) {
            i13VarC.z(i9eVar, 2, zm2.a, bn2Var2);
        }
        if (i13VarC.f(i9eVar) || bn2Var != null) {
            i13VarC.z(i9eVar, 3, zm2.a, bn2Var);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 4, cn5.a, str != null ? new en5(str) : null);
        }
        if (i13VarC.f(i9eVar) || oo5Var != null) {
            i13VarC.z(i9eVar, 5, so5.e, oo5Var);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 6, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 7, co5.a, num);
        }
        if (i13VarC.f(i9eVar) || wk6Var != null) {
            i13VarC.z(i9eVar, 8, xk6.e, wk6Var);
        }
        if (i13VarC.f(i9eVar) || xsfVar != null) {
            i13VarC.z(i9eVar, 9, usf.a, xsfVar);
        }
        if (i13VarC.f(i9eVar) || l1bVar2 != null) {
            i13VarC.z(i9eVar, 10, i1b.a, l1bVar2);
        }
        if (i13VarC.f(i9eVar) || l1bVar != null) {
            i13VarC.z(i9eVar, 11, i1b.a, l1bVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
