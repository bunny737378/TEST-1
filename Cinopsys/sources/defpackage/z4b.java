package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class z4b implements sv5 {
    public static final z4b a;
    private static final i9e descriptor;

    static {
        z4b z4bVar = new z4b();
        a = z4bVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.PartialCarouselComponent", z4bVar, 16);
        zlbVar.l("visible", true);
        zlbVar.l("initial_page_index", true);
        zlbVar.l("page_alignment", true);
        zlbVar.l("size", true);
        zlbVar.l("page_peek", true);
        zlbVar.l("page_spacing", true);
        zlbVar.l("background_color", true);
        zlbVar.l("background", true);
        zlbVar.l("padding", true);
        zlbVar.l("margin", true);
        zlbVar.l("shape", true);
        zlbVar.l("border", true);
        zlbVar.l("shadow", true);
        zlbVar.l("page_control", true);
        zlbVar.l("loop", true);
        zlbVar.l("auto_advance", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        al1 al1Var = al1.a;
        id7 id7VarC = rn3.C(al1Var);
        y47 y47Var = y47.a;
        id7 id7VarC2 = rn3.C(y47Var);
        id7 id7VarC3 = rn3.C(fyi.e);
        id7 id7VarC4 = rn3.C(usf.a);
        id7 id7VarC5 = rn3.C(y47Var);
        id7 id7VarC6 = rn3.C(mg5.a);
        id7 id7VarC7 = rn3.C(zm2.a);
        id7 id7VarC8 = rn3.C(w11.f);
        i1b i1bVar = i1b.a;
        return new id7[]{id7VarC, id7VarC2, id7VarC3, id7VarC4, id7VarC5, id7VarC6, id7VarC7, id7VarC8, rn3.C(i1bVar), rn3.C(i1bVar), rn3.C(hje.f), rn3.C(bl1.a), rn3.C(tie.a), rn3.C(b02.a), rn3.C(al1Var), rn3.C(vz1.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        Boolean bool;
        xsf xsfVar;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        dl1 dl1Var = null;
        eje ejeVar = null;
        l1b l1bVar = null;
        vie vieVar = null;
        l1b l1bVar2 = null;
        int i = 0;
        i02 i02Var = null;
        Boolean bool2 = null;
        zz1 zz1Var = null;
        xsf xsfVar2 = null;
        Integer num = null;
        Float f = null;
        bn2 bn2Var = null;
        t11 t11Var = null;
        boolean z = true;
        Boolean bool3 = null;
        Integer num2 = null;
        eyi eyiVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    bool = bool3;
                    z = false;
                    ejeVar = ejeVar;
                    num = num;
                    bool3 = bool;
                    dl1Var = dl1Var;
                    break;
                case 0:
                    bool = (Boolean) h13VarC.y(i9eVar, 0, al1.a, bool3);
                    i |= 1;
                    ejeVar = ejeVar;
                    xsfVar2 = xsfVar2;
                    num = num;
                    bool3 = bool;
                    dl1Var = dl1Var;
                    break;
                case 1:
                    xsfVar = xsfVar2;
                    num2 = (Integer) h13VarC.y(i9eVar, 1, y47.a, num2);
                    i |= 2;
                    eyiVar = eyiVar;
                    xsfVar2 = xsfVar;
                    num = num;
                    dl1Var = dl1Var;
                    break;
                case 2:
                    xsfVar = xsfVar2;
                    eyiVar = (eyi) h13VarC.y(i9eVar, 2, fyi.e, eyiVar);
                    i |= 4;
                    xsfVar2 = xsfVar;
                    num = num;
                    dl1Var = dl1Var;
                    break;
                case 3:
                    dl1Var = dl1Var;
                    num = num;
                    xsfVar2 = (xsf) h13VarC.y(i9eVar, 3, usf.a, xsfVar2);
                    i |= 8;
                    num = num;
                    dl1Var = dl1Var;
                    break;
                case 4:
                    dl1Var = dl1Var;
                    num = (Integer) h13VarC.y(i9eVar, 4, y47.a, num);
                    i |= 16;
                    xsfVar2 = xsfVar2;
                    dl1Var = dl1Var;
                    break;
                case 5:
                    f = (Float) h13VarC.y(i9eVar, 5, mg5.a, f);
                    i |= 32;
                    xsfVar2 = xsfVar2;
                    num = num;
                    break;
                case 6:
                    bn2Var = (bn2) h13VarC.y(i9eVar, 6, zm2.a, bn2Var);
                    i |= 64;
                    xsfVar2 = xsfVar2;
                    num = num;
                    break;
                case 7:
                    t11Var = (t11) h13VarC.y(i9eVar, 7, w11.f, t11Var);
                    i |= 128;
                    xsfVar2 = xsfVar2;
                    num = num;
                    break;
                case 8:
                    l1bVar2 = (l1b) h13VarC.y(i9eVar, 8, i1b.a, l1bVar2);
                    i |= 256;
                    xsfVar2 = xsfVar2;
                    num = num;
                    break;
                case 9:
                    l1bVar = (l1b) h13VarC.y(i9eVar, 9, i1b.a, l1bVar);
                    i |= 512;
                    xsfVar2 = xsfVar2;
                    num = num;
                    break;
                case 10:
                    ejeVar = (eje) h13VarC.y(i9eVar, 10, hje.f, ejeVar);
                    i |= 1024;
                    xsfVar2 = xsfVar2;
                    num = num;
                    break;
                case 11:
                    dl1Var = (dl1) h13VarC.y(i9eVar, 11, bl1.a, dl1Var);
                    i |= 2048;
                    xsfVar2 = xsfVar2;
                    num = num;
                    break;
                case 12:
                    vieVar = (vie) h13VarC.y(i9eVar, 12, tie.a, vieVar);
                    i |= 4096;
                    xsfVar2 = xsfVar2;
                    num = num;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    i02Var = (i02) h13VarC.y(i9eVar, 13, b02.a, i02Var);
                    i |= 8192;
                    xsfVar2 = xsfVar2;
                    num = num;
                    break;
                case 14:
                    bool2 = (Boolean) h13VarC.y(i9eVar, 14, al1.a, bool2);
                    i |= 16384;
                    xsfVar2 = xsfVar2;
                    num = num;
                    break;
                case 15:
                    zz1Var = (zz1) h13VarC.y(i9eVar, 15, vz1.a, zz1Var);
                    i |= 32768;
                    xsfVar2 = xsfVar2;
                    num = num;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        dl1 dl1Var2 = dl1Var;
        Integer num3 = num;
        Boolean bool4 = bool3;
        Integer num4 = num2;
        eyi eyiVar2 = eyiVar;
        h13VarC.a(i9eVar);
        return new b5b(i, bool4, num4, eyiVar2, xsfVar2, num3, f, bn2Var, t11Var, l1bVar2, l1bVar, ejeVar, dl1Var2, vieVar, i02Var, bool2, zz1Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        b5b b5bVar = (b5b) obj;
        b5bVar.getClass();
        zz1 zz1Var = b5bVar.p;
        Boolean bool = b5bVar.o;
        i02 i02Var = b5bVar.n;
        vie vieVar = b5bVar.m;
        dl1 dl1Var = b5bVar.l;
        eje ejeVar = b5bVar.k;
        l1b l1bVar = b5bVar.j;
        l1b l1bVar2 = b5bVar.i;
        t11 t11Var = b5bVar.h;
        bn2 bn2Var = b5bVar.g;
        Float f = b5bVar.f;
        Integer num = b5bVar.e;
        xsf xsfVar = b5bVar.d;
        eyi eyiVar = b5bVar.c;
        Integer num2 = b5bVar.b;
        Boolean bool2 = b5bVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || bool2 != null) {
            i13VarC.z(i9eVar, 0, al1.a, bool2);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 1, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || eyiVar != null) {
            i13VarC.z(i9eVar, 2, fyi.e, eyiVar);
        }
        if (i13VarC.f(i9eVar) || xsfVar != null) {
            i13VarC.z(i9eVar, 3, usf.a, xsfVar);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 4, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || f != null) {
            i13VarC.z(i9eVar, 5, mg5.a, f);
        }
        if (i13VarC.f(i9eVar) || bn2Var != null) {
            i13VarC.z(i9eVar, 6, zm2.a, bn2Var);
        }
        if (i13VarC.f(i9eVar) || t11Var != null) {
            i13VarC.z(i9eVar, 7, w11.f, t11Var);
        }
        if (i13VarC.f(i9eVar) || l1bVar2 != null) {
            i13VarC.z(i9eVar, 8, i1b.a, l1bVar2);
        }
        if (i13VarC.f(i9eVar) || l1bVar != null) {
            i13VarC.z(i9eVar, 9, i1b.a, l1bVar);
        }
        if (i13VarC.f(i9eVar) || ejeVar != null) {
            i13VarC.z(i9eVar, 10, hje.f, ejeVar);
        }
        if (i13VarC.f(i9eVar) || dl1Var != null) {
            i13VarC.z(i9eVar, 11, bl1.a, dl1Var);
        }
        if (i13VarC.f(i9eVar) || vieVar != 0) {
            i13VarC.z(i9eVar, 12, tie.a, vieVar);
        }
        if (i13VarC.f(i9eVar) || i02Var != 0) {
            i13VarC.z(i9eVar, 13, b02.a, i02Var);
        }
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 14, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || zz1Var != null) {
            i13VarC.z(i9eVar, 15, vz1.a, zz1Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
