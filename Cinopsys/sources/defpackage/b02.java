package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b02 implements sv5 {
    public static final b02 a;
    private static final i9e descriptor;

    static {
        b02 b02Var = new b02();
        a = b02Var;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.CarouselComponent.PageControl", b02Var, 10);
        zlbVar.l("position", false);
        zlbVar.l("spacing", true);
        zlbVar.l("padding", true);
        zlbVar.l("margin", true);
        zlbVar.l("background_color", true);
        zlbVar.l("shape", true);
        zlbVar.l("border", true);
        zlbVar.l("shadow", true);
        zlbVar.l("active", false);
        zlbVar.l("default", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C(y47.a);
        id7 id7VarC2 = rn3.C(zm2.a);
        id7 id7VarC3 = rn3.C(hje.f);
        id7 id7VarC4 = rn3.C(bl1.a);
        id7 id7VarC5 = rn3.C(tie.a);
        i1b i1bVar = i1b.a;
        d02 d02Var = d02.a;
        return new id7[]{k02.e, id7VarC, i1bVar, i1bVar, id7VarC2, id7VarC3, id7VarC4, id7VarC5, d02Var, d02Var};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        f02 f02Var = null;
        boolean z = true;
        f02 f02Var2 = null;
        int i = 0;
        h02 h02Var = null;
        Integer num = null;
        l1b l1bVar = null;
        l1b l1bVar2 = null;
        bn2 bn2Var = null;
        eje ejeVar = null;
        dl1 dl1Var = null;
        vie vieVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    h02Var = (h02) h13VarC.s(i9eVar, 0, k02.e, h02Var);
                    i |= 1;
                    break;
                case 1:
                    num = (Integer) h13VarC.y(i9eVar, 1, y47.a, num);
                    i |= 2;
                    break;
                case 2:
                    l1bVar = (l1b) h13VarC.s(i9eVar, 2, i1b.a, l1bVar);
                    i |= 4;
                    break;
                case 3:
                    l1bVar2 = (l1b) h13VarC.s(i9eVar, 3, i1b.a, l1bVar2);
                    i |= 8;
                    break;
                case 4:
                    bn2Var = (bn2) h13VarC.y(i9eVar, 4, zm2.a, bn2Var);
                    i |= 16;
                    break;
                case 5:
                    ejeVar = (eje) h13VarC.y(i9eVar, 5, hje.f, ejeVar);
                    i |= 32;
                    break;
                case 6:
                    dl1Var = (dl1) h13VarC.y(i9eVar, 6, bl1.a, dl1Var);
                    i |= 64;
                    break;
                case 7:
                    vieVar = (vie) h13VarC.y(i9eVar, 7, tie.a, vieVar);
                    i |= 128;
                    break;
                case 8:
                    f02Var2 = (f02) h13VarC.s(i9eVar, 8, d02.a, f02Var2);
                    i |= 256;
                    break;
                case 9:
                    f02Var = (f02) h13VarC.s(i9eVar, 9, d02.a, f02Var);
                    i |= 512;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new i02(i, h02Var, num, l1bVar, l1bVar2, bn2Var, ejeVar, dl1Var, vieVar, f02Var2, f02Var);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0042  */
    /* JADX WARN: Code duplicated, block: B:15:0x0059  */
    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        i02 i02Var = (i02) obj;
        i02Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        k02 k02Var = k02.e;
        h02 h02Var = i02Var.a;
        vie vieVar = i02Var.h;
        dl1 dl1Var = i02Var.g;
        eje ejeVar = i02Var.f;
        bn2 bn2Var = i02Var.e;
        l1b l1bVar = i02Var.d;
        l1b l1bVar2 = i02Var.c;
        Integer num = i02Var.b;
        i13VarC.o(i9eVar, 0, k02Var, h02Var);
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 1, y47.a, num);
        }
        boolean zF = i13VarC.f(i9eVar);
        l1b l1bVar3 = l1b.e;
        if (zF) {
            i13VarC.o(i9eVar, 2, i1b.a, l1bVar2);
        } else {
            l1b.Companion.getClass();
            if (!e77.i(l1bVar2, l1bVar3)) {
                i13VarC.o(i9eVar, 2, i1b.a, l1bVar2);
            }
        }
        if (i13VarC.f(i9eVar)) {
            i13VarC.o(i9eVar, 3, i1b.a, l1bVar);
        } else {
            l1b.Companion.getClass();
            if (!e77.i(l1bVar, l1bVar3)) {
                i13VarC.o(i9eVar, 3, i1b.a, l1bVar);
            }
        }
        if (i13VarC.f(i9eVar) || bn2Var != null) {
            i13VarC.z(i9eVar, 4, zm2.a, bn2Var);
        }
        if (i13VarC.f(i9eVar) || ejeVar != null) {
            i13VarC.z(i9eVar, 5, hje.f, ejeVar);
        }
        if (i13VarC.f(i9eVar) || dl1Var != null) {
            i13VarC.z(i9eVar, 6, bl1.a, dl1Var);
        }
        if (i13VarC.f(i9eVar) || vieVar != null) {
            i13VarC.z(i9eVar, 7, tie.a, vieVar);
        }
        d02 d02Var = d02.a;
        i13VarC.o(i9eVar, 8, d02Var, i02Var.i);
        i13VarC.o(i9eVar, 9, d02Var, i02Var.j);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
