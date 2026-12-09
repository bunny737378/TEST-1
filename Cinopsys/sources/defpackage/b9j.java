package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b9j implements sv5 {
    public static final b9j a;
    private static final i9e descriptor;

    static {
        b9j b9jVar = new b9j();
        a = b9jVar;
        zlb zlbVar = new zlb("web_view", b9jVar, 7);
        zlbVar.l("url", false);
        zlbVar.l("id", false);
        zlbVar.l("name", true);
        zlbVar.l("visible", true);
        zlbVar.l("protocol_version", false);
        zlbVar.l("size", false);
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
        zj7[] zj7VarArr = d9j.h;
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, ocgVar, rn3.C(ocgVar), rn3.C(al1.a), y47.a, usf.a, zj7VarArr[6].getValue()};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = d9j.h;
        Object obj = null;
        boolean z = true;
        int i = 0;
        int iT = 0;
        String strO = null;
        String strO2 = null;
        String str = null;
        Boolean bool = null;
        xsf xsfVar = null;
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
                    strO2 = h13VarC.o(i9eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    str = (String) h13VarC.y(i9eVar, 2, ocg.a, str);
                    i |= 4;
                    break;
                case 3:
                    bool = (Boolean) h13VarC.y(i9eVar, 3, al1.a, bool);
                    i |= 8;
                    break;
                case 4:
                    iT = h13VarC.t(i9eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    xsfVar = (xsf) h13VarC.s(i9eVar, 5, usf.a, xsfVar);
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
        return new d9j(i, strO, strO2, str, bool, iT, xsfVar, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        d9j d9jVar = (d9j) obj;
        d9jVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = d9j.h;
        String str = d9jVar.a;
        List list = d9jVar.g;
        Boolean bool = d9jVar.d;
        String str2 = d9jVar.c;
        i13VarC.w(i9eVar, 0, str);
        i13VarC.w(i9eVar, 1, d9jVar.b);
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 3, al1.a, bool);
        }
        i13VarC.v(4, d9jVar.e, i9eVar);
        i13VarC.o(i9eVar, 5, usf.a, d9jVar.f);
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
