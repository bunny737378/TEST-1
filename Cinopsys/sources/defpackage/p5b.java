package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p5b implements sv5 {
    public static final p5b a;
    private static final i9e descriptor;

    static {
        p5b p5bVar = new p5b();
        a = p5bVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.PartialTabsComponent", p5bVar, 9);
        zlbVar.l("visible", true);
        zlbVar.l("size", true);
        zlbVar.l("padding", true);
        zlbVar.l("margin", true);
        zlbVar.l("background_color", true);
        zlbVar.l("background", true);
        zlbVar.l("shape", true);
        zlbVar.l("border", true);
        zlbVar.l("shadow", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C(al1.a);
        id7 id7VarC2 = rn3.C(usf.a);
        i1b i1bVar = i1b.a;
        return new id7[]{id7VarC, id7VarC2, rn3.C(i1bVar), rn3.C(i1bVar), rn3.C(zm2.a), rn3.C(w11.f), rn3.C(hje.f), rn3.C(bl1.a), rn3.C(tie.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Object obj = null;
        boolean z = true;
        vie vieVar = null;
        Boolean bool = null;
        xsf xsfVar = null;
        l1b l1bVar = null;
        l1b l1bVar2 = null;
        bn2 bn2Var = null;
        t11 t11Var = null;
        eje ejeVar = null;
        dl1 dl1Var = null;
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
                    xsfVar = (xsf) h13VarC.y(i9eVar, 1, usf.a, xsfVar);
                    i |= 2;
                    break;
                case 2:
                    l1bVar = (l1b) h13VarC.y(i9eVar, 2, i1b.a, l1bVar);
                    i |= 4;
                    break;
                case 3:
                    l1bVar2 = (l1b) h13VarC.y(i9eVar, 3, i1b.a, l1bVar2);
                    i |= 8;
                    break;
                case 4:
                    bn2Var = (bn2) h13VarC.y(i9eVar, 4, zm2.a, bn2Var);
                    i |= 16;
                    break;
                case 5:
                    t11Var = (t11) h13VarC.y(i9eVar, 5, w11.f, t11Var);
                    i |= 32;
                    break;
                case 6:
                    ejeVar = (eje) h13VarC.y(i9eVar, 6, hje.f, ejeVar);
                    i |= 64;
                    break;
                case 7:
                    dl1Var = (dl1) h13VarC.y(i9eVar, 7, bl1.a, dl1Var);
                    i |= 128;
                    break;
                case 8:
                    vieVar = (vie) h13VarC.y(i9eVar, 8, tie.a, vieVar);
                    i |= 256;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new r5b(i, bool, xsfVar, l1bVar, l1bVar2, bn2Var, t11Var, ejeVar, dl1Var, vieVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        r5b r5bVar = (r5b) obj;
        r5bVar.getClass();
        vie vieVar = r5bVar.i;
        dl1 dl1Var = r5bVar.h;
        eje ejeVar = r5bVar.g;
        t11 t11Var = r5bVar.f;
        bn2 bn2Var = r5bVar.e;
        l1b l1bVar = r5bVar.d;
        l1b l1bVar2 = r5bVar.c;
        xsf xsfVar = r5bVar.b;
        Boolean bool = r5bVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || !e77.i(bool, Boolean.TRUE)) {
            i13VarC.z(i9eVar, 0, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || xsfVar != null) {
            i13VarC.z(i9eVar, 1, usf.a, xsfVar);
        }
        if (i13VarC.f(i9eVar) || l1bVar2 != null) {
            i13VarC.z(i9eVar, 2, i1b.a, l1bVar2);
        }
        if (i13VarC.f(i9eVar) || l1bVar != null) {
            i13VarC.z(i9eVar, 3, i1b.a, l1bVar);
        }
        if (i13VarC.f(i9eVar) || bn2Var != null) {
            i13VarC.z(i9eVar, 4, zm2.a, bn2Var);
        }
        if (i13VarC.f(i9eVar) || t11Var != null) {
            i13VarC.z(i9eVar, 5, w11.f, t11Var);
        }
        if (i13VarC.f(i9eVar) || ejeVar != null) {
            i13VarC.z(i9eVar, 6, hje.f, ejeVar);
        }
        if (i13VarC.f(i9eVar) || dl1Var != null) {
            i13VarC.z(i9eVar, 7, bl1.a, dl1Var);
        }
        if (i13VarC.f(i9eVar) || vieVar != null) {
            i13VarC.z(i9eVar, 8, tie.a, vieVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
