package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class v5b implements sv5 {
    public static final v5b a;
    private static final i9e descriptor;

    static {
        v5b v5bVar = new v5b();
        a = v5bVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.PartialTimelineComponent", v5bVar, 8);
        zlbVar.l("visible", true);
        zlbVar.l("item_spacing", true);
        zlbVar.l("text_spacing", true);
        zlbVar.l("column_gutter", true);
        zlbVar.l("icon_alignment", true);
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
        y47 y47Var = y47.a;
        id7 id7VarC2 = rn3.C(y47Var);
        id7 id7VarC3 = rn3.C(y47Var);
        id7 id7VarC4 = rn3.C(y47Var);
        id7 id7VarC5 = rn3.C(ibh.e);
        id7 id7VarC6 = rn3.C(usf.a);
        i1b i1bVar = i1b.a;
        return new id7[]{id7VarC, id7VarC2, id7VarC3, id7VarC4, id7VarC5, id7VarC6, rn3.C(i1bVar), rn3.C(i1bVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Object obj = null;
        boolean z = true;
        int i = 0;
        Boolean bool = null;
        Integer num = null;
        Integer num2 = null;
        Integer num3 = null;
        cbh cbhVar = null;
        xsf xsfVar = null;
        l1b l1bVar = null;
        l1b l1bVar2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    bool = (Boolean) h13VarC.y(i9eVar, 0, al1.a, bool);
                    i |= 1;
                    break;
                case 1:
                    num = (Integer) h13VarC.y(i9eVar, 1, y47.a, num);
                    i |= 2;
                    break;
                case 2:
                    num2 = (Integer) h13VarC.y(i9eVar, 2, y47.a, num2);
                    i |= 4;
                    break;
                case 3:
                    num3 = (Integer) h13VarC.y(i9eVar, 3, y47.a, num3);
                    i |= 8;
                    break;
                case 4:
                    cbhVar = (cbh) h13VarC.y(i9eVar, 4, ibh.e, cbhVar);
                    i |= 16;
                    break;
                case 5:
                    xsfVar = (xsf) h13VarC.y(i9eVar, 5, usf.a, xsfVar);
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
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new x5b(i, bool, num, num2, num3, cbhVar, xsfVar, l1bVar, l1bVar2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        x5b x5bVar = (x5b) obj;
        x5bVar.getClass();
        l1b l1bVar = x5bVar.h;
        l1b l1bVar2 = x5bVar.g;
        xsf xsfVar = x5bVar.f;
        cbh cbhVar = x5bVar.e;
        Integer num = x5bVar.d;
        Integer num2 = x5bVar.c;
        Integer num3 = x5bVar.b;
        Boolean bool = x5bVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 0, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 1, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 2, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 3, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || cbhVar != null) {
            i13VarC.z(i9eVar, 4, ibh.e, cbhVar);
        }
        if (i13VarC.f(i9eVar) || xsfVar != null) {
            i13VarC.z(i9eVar, 5, usf.a, xsfVar);
        }
        if (i13VarC.f(i9eVar) || l1bVar2 != null) {
            i13VarC.z(i9eVar, 6, i1b.a, l1bVar2);
        }
        if (i13VarC.f(i9eVar) || l1bVar != null) {
            i13VarC.z(i9eVar, 7, i1b.a, l1bVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
