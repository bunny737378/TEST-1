package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m5b implements sv5 {
    public static final m5b a;
    private static final i9e descriptor;

    static {
        m5b m5bVar = new m5b();
        a = m5bVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.PartialStackComponent", m5bVar, 14);
        zlbVar.l("visible", true);
        zlbVar.l("dimension", true);
        zlbVar.l("size", true);
        zlbVar.l("spacing", true);
        zlbVar.l("background_color", true);
        zlbVar.l("background", true);
        zlbVar.l("padding", true);
        zlbVar.l("margin", true);
        zlbVar.l("shape", true);
        zlbVar.l("border", true);
        zlbVar.l("shadow", true);
        zlbVar.l("badge", true);
        zlbVar.l("overflow", true);
        zlbVar.l("name", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = o5b.o;
        id7 id7VarC = rn3.C(al1.a);
        id7 id7VarC2 = rn3.C((id7) zj7VarArr[1].getValue());
        id7 id7VarC3 = rn3.C(usf.a);
        id7 id7VarC4 = rn3.C(mg5.a);
        id7 id7VarC5 = rn3.C(zm2.a);
        id7 id7VarC6 = rn3.C(w11.f);
        i1b i1bVar = i1b.a;
        return new id7[]{id7VarC, id7VarC2, id7VarC3, id7VarC4, id7VarC5, id7VarC6, rn3.C(i1bVar), rn3.C(i1bVar), rn3.C(hje.f), rn3.C(bl1.a), rn3.C(tie.a), rn3.C(p71.a), rn3.C(hka.a), rn3.C(ocg.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        Boolean bool;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = o5b.o;
        t71 t71Var = null;
        vie vieVar = null;
        dl1 dl1Var = null;
        eje ejeVar = null;
        e4g e4gVar = null;
        l1b l1bVar = null;
        int i = 0;
        String str = null;
        t74 t74Var = null;
        xsf xsfVar = null;
        Float f = null;
        bn2 bn2Var = null;
        t11 t11Var = null;
        l1b l1bVar2 = null;
        int i2 = 1;
        boolean z = true;
        Boolean bool2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    bool = bool2;
                    z = false;
                    vieVar = vieVar;
                    xsfVar = xsfVar;
                    i2 = 1;
                    bool2 = bool;
                    t71Var = t71Var;
                    break;
                case 0:
                    bool = (Boolean) h13VarC.y(i9eVar, 0, al1.a, bool2);
                    i |= 1;
                    t74Var = t74Var;
                    vieVar = vieVar;
                    xsfVar = xsfVar;
                    i2 = 1;
                    bool2 = bool;
                    t71Var = t71Var;
                    break;
                case 1:
                    t71Var = t71Var;
                    t74Var = (t74) h13VarC.y(i9eVar, i2, (id7) zj7VarArr[i2].getValue(), t74Var);
                    i |= 2;
                    xsfVar = xsfVar;
                    t71Var = t71Var;
                    break;
                case 2:
                    t71Var = t71Var;
                    xsfVar = (xsf) h13VarC.y(i9eVar, 2, usf.a, xsfVar);
                    i |= 4;
                    t74Var = t74Var;
                    t71Var = t71Var;
                    break;
                case 3:
                    f = (Float) h13VarC.y(i9eVar, 3, mg5.a, f);
                    i |= 8;
                    t74Var = t74Var;
                    xsfVar = xsfVar;
                    break;
                case 4:
                    bn2Var = (bn2) h13VarC.y(i9eVar, 4, zm2.a, bn2Var);
                    i |= 16;
                    t74Var = t74Var;
                    xsfVar = xsfVar;
                    break;
                case 5:
                    t11Var = (t11) h13VarC.y(i9eVar, 5, w11.f, t11Var);
                    i |= 32;
                    t74Var = t74Var;
                    xsfVar = xsfVar;
                    break;
                case 6:
                    l1bVar2 = (l1b) h13VarC.y(i9eVar, 6, i1b.a, l1bVar2);
                    i |= 64;
                    t74Var = t74Var;
                    xsfVar = xsfVar;
                    break;
                case 7:
                    l1bVar = (l1b) h13VarC.y(i9eVar, 7, i1b.a, l1bVar);
                    i |= 128;
                    t74Var = t74Var;
                    xsfVar = xsfVar;
                    break;
                case 8:
                    ejeVar = (eje) h13VarC.y(i9eVar, 8, hje.f, ejeVar);
                    i |= 256;
                    t74Var = t74Var;
                    xsfVar = xsfVar;
                    break;
                case 9:
                    dl1Var = (dl1) h13VarC.y(i9eVar, 9, bl1.a, dl1Var);
                    i |= 512;
                    t74Var = t74Var;
                    xsfVar = xsfVar;
                    break;
                case 10:
                    vieVar = (vie) h13VarC.y(i9eVar, 10, tie.a, vieVar);
                    i |= 1024;
                    t74Var = t74Var;
                    xsfVar = xsfVar;
                    break;
                case 11:
                    t71Var = (t71) h13VarC.y(i9eVar, 11, p71.a, t71Var);
                    i |= 2048;
                    t74Var = t74Var;
                    xsfVar = xsfVar;
                    break;
                case 12:
                    e4gVar = (e4g) h13VarC.y(i9eVar, 12, hka.a, e4gVar);
                    i |= 4096;
                    t74Var = t74Var;
                    xsfVar = xsfVar;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    str = (String) h13VarC.y(i9eVar, 13, ocg.a, str);
                    i |= 8192;
                    t74Var = t74Var;
                    xsfVar = xsfVar;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        t71 t71Var2 = t71Var;
        Boolean bool3 = bool2;
        h13VarC.a(i9eVar);
        return new o5b(i, bool3, t74Var, xsfVar, f, bn2Var, t11Var, l1bVar2, l1bVar, ejeVar, dl1Var, vieVar, t71Var2, e4gVar, str);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0053  */
    /* JADX WARN: Code duplicated, block: B:16:0x0067  */
    /* JADX WARN: Code duplicated, block: B:20:0x0075  */
    /* JADX WARN: Code duplicated, block: B:24:0x0083  */
    /* JADX WARN: Code duplicated, block: B:28:0x0091  */
    /* JADX WARN: Code duplicated, block: B:32:0x009f  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:40:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:60:0x0108  */
    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        String str;
        o5b o5bVar = (o5b) obj;
        o5bVar.getClass();
        String str2 = o5bVar.n;
        e4g e4gVar = o5bVar.m;
        t71 t71Var = o5bVar.l;
        vie vieVar = o5bVar.k;
        dl1 dl1Var = o5bVar.j;
        eje ejeVar = o5bVar.i;
        l1b l1bVar = o5bVar.h;
        l1b l1bVar2 = o5bVar.g;
        t11 t11Var = o5bVar.f;
        bn2 bn2Var = o5bVar.e;
        Float f = o5bVar.d;
        xsf xsfVar = o5bVar.c;
        t74 t74Var = o5bVar.b;
        Boolean bool = o5bVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = o5b.o;
        if (!i13VarC.f(i9eVar)) {
            str = str2;
            if (!e77.i(bool, Boolean.TRUE)) {
            }
            if (i13VarC.f(i9eVar) || t74Var != null) {
                i13VarC.z(i9eVar, 1, (id7) zj7VarArr[1].getValue(), t74Var);
            }
            if (i13VarC.f(i9eVar) || xsfVar != null) {
                i13VarC.z(i9eVar, 2, usf.a, xsfVar);
            }
            if (i13VarC.f(i9eVar) || f != null) {
                i13VarC.z(i9eVar, 3, mg5.a, f);
            }
            if (i13VarC.f(i9eVar) || bn2Var != null) {
                i13VarC.z(i9eVar, 4, zm2.a, bn2Var);
            }
            if (i13VarC.f(i9eVar) || t11Var != null) {
                i13VarC.z(i9eVar, 5, w11.f, t11Var);
            }
            if (i13VarC.f(i9eVar) || l1bVar2 != null) {
                i13VarC.z(i9eVar, 6, i1b.a, l1bVar2);
            }
            if (i13VarC.f(i9eVar) || l1bVar != null) {
                i13VarC.z(i9eVar, 7, i1b.a, l1bVar);
            }
            if (i13VarC.f(i9eVar) || ejeVar != null) {
                i13VarC.z(i9eVar, 8, hje.f, ejeVar);
            }
            if (i13VarC.f(i9eVar) || dl1Var != null) {
                i13VarC.z(i9eVar, 9, bl1.a, dl1Var);
            }
            if (i13VarC.f(i9eVar) || vieVar != null) {
                i13VarC.z(i9eVar, 10, tie.a, vieVar);
            }
            if (i13VarC.f(i9eVar) || t71Var != null) {
                i13VarC.z(i9eVar, 11, p71.a, t71Var);
            }
            if (i13VarC.f(i9eVar) || e4gVar != 0) {
                i13VarC.z(i9eVar, 12, hka.a, e4gVar);
            }
            if (i13VarC.f(i9eVar) || str != null) {
                i13VarC.z(i9eVar, 13, ocg.a, str);
            }
            i13VarC.a(i9eVar);
        }
        str = str2;
        i13VarC.z(i9eVar, 0, al1.a, bool);
        if (i13VarC.f(i9eVar)) {
            i13VarC.z(i9eVar, 1, (id7) zj7VarArr[1].getValue(), t74Var);
        } else {
            i13VarC.z(i9eVar, 1, (id7) zj7VarArr[1].getValue(), t74Var);
        }
        if (i13VarC.f(i9eVar)) {
            i13VarC.z(i9eVar, 2, usf.a, xsfVar);
        } else {
            i13VarC.z(i9eVar, 2, usf.a, xsfVar);
        }
        if (i13VarC.f(i9eVar)) {
            i13VarC.z(i9eVar, 3, mg5.a, f);
        } else {
            i13VarC.z(i9eVar, 3, mg5.a, f);
        }
        if (i13VarC.f(i9eVar)) {
            i13VarC.z(i9eVar, 4, zm2.a, bn2Var);
        } else {
            i13VarC.z(i9eVar, 4, zm2.a, bn2Var);
        }
        if (i13VarC.f(i9eVar)) {
            i13VarC.z(i9eVar, 5, w11.f, t11Var);
        } else {
            i13VarC.z(i9eVar, 5, w11.f, t11Var);
        }
        if (i13VarC.f(i9eVar)) {
            i13VarC.z(i9eVar, 6, i1b.a, l1bVar2);
        } else {
            i13VarC.z(i9eVar, 6, i1b.a, l1bVar2);
        }
        if (i13VarC.f(i9eVar)) {
            i13VarC.z(i9eVar, 7, i1b.a, l1bVar);
        } else {
            i13VarC.z(i9eVar, 7, i1b.a, l1bVar);
        }
        if (i13VarC.f(i9eVar)) {
            i13VarC.z(i9eVar, 8, hje.f, ejeVar);
        } else {
            i13VarC.z(i9eVar, 8, hje.f, ejeVar);
        }
        if (i13VarC.f(i9eVar)) {
            i13VarC.z(i9eVar, 9, bl1.a, dl1Var);
        } else {
            i13VarC.z(i9eVar, 9, bl1.a, dl1Var);
        }
        if (i13VarC.f(i9eVar)) {
            i13VarC.z(i9eVar, 10, tie.a, vieVar);
        } else {
            i13VarC.z(i9eVar, 10, tie.a, vieVar);
        }
        if (i13VarC.f(i9eVar)) {
            i13VarC.z(i9eVar, 11, p71.a, t71Var);
        } else {
            i13VarC.z(i9eVar, 11, p71.a, t71Var);
        }
        if (i13VarC.f(i9eVar)) {
            i13VarC.z(i9eVar, 12, hka.a, e4gVar);
        } else {
            i13VarC.z(i9eVar, 12, hka.a, e4gVar);
        }
        if (i13VarC.f(i9eVar)) {
            i13VarC.z(i9eVar, 13, ocg.a, str);
        } else {
            i13VarC.z(i9eVar, 13, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
