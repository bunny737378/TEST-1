package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a1b implements sv5 {
    public static final a1b a;
    private static final i9e descriptor;

    static {
        a1b a1bVar = new a1b();
        a = a1bVar;
        zlb zlbVar = new zlb("package", a1bVar, 7);
        zlbVar.l("package_id", false);
        zlbVar.l("is_selected_by_default", false);
        zlbVar.l("stack", false);
        zlbVar.l("play_store_offer", true);
        zlbVar.l("name", true);
        zlbVar.l("visible", true);
        zlbVar.l("overrides", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = c1b.h;
        ocg ocgVar = ocg.a;
        al1 al1Var = al1.a;
        return new id7[]{ocgVar, al1Var, b4g.a, rn3.C(nad.c), rn3.C(ocgVar), rn3.C(al1Var), zj7VarArr[6].getValue()};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = c1b.h;
        Object obj = null;
        boolean z = true;
        int i = 0;
        boolean z2 = false;
        String strO = null;
        f4g f4gVar = null;
        jfc jfcVar = null;
        String str = null;
        Boolean bool = null;
        List list = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    strO = h13VarC.o(i9eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    z2 = h13VarC.z(i9eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    f4gVar = (f4g) h13VarC.s(i9eVar, 2, b4g.a, f4gVar);
                    i |= 4;
                    break;
                case 3:
                    jfcVar = (jfc) h13VarC.y(i9eVar, 3, nad.c, jfcVar);
                    i |= 8;
                    break;
                case 4:
                    str = (String) h13VarC.y(i9eVar, 4, ocg.a, str);
                    i |= 16;
                    break;
                case 5:
                    bool = (Boolean) h13VarC.y(i9eVar, 5, al1.a, bool);
                    i |= 32;
                    break;
                case 6:
                    list = (List) h13VarC.s(i9eVar, 6, (id7) zj7VarArr[6].getValue(), list);
                    i |= 64;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new c1b(i, strO, z2, f4gVar, jfcVar, str, bool, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        c1b c1bVar = (c1b) obj;
        c1bVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = c1b.h;
        String str = c1bVar.a;
        List list = c1bVar.g;
        Boolean bool = c1bVar.f;
        String str2 = c1bVar.e;
        jfc jfcVar = c1bVar.d;
        i13VarC.w(i9eVar, 0, str);
        i13VarC.n(i9eVar, 1, c1bVar.b);
        i13VarC.o(i9eVar, 2, b4g.a, c1bVar.c);
        if (i13VarC.f(i9eVar) || jfcVar != null) {
            i13VarC.z(i9eVar, 3, nad.c, jfcVar);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 5, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || !e77.i(list, mp4.q)) {
            i13VarC.o(i9eVar, 6, (id7) zj7VarArr[6].getValue(), list);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
