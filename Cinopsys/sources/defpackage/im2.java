package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class im2 implements sv5 {
    public static final im2 a;
    private static final i9e descriptor;

    static {
        im2 im2Var = new im2();
        a = im2Var;
        zlb zlbVar = new zlb("linear", im2Var, 2);
        zlbVar.l("degrees", false);
        zlbVar.l("points", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{mg5.a, km2.c[1].getValue()};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = km2.c;
        float fJ = 0.0f;
        boolean z = true;
        int i = 0;
        List list = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                fJ = h13VarC.j(i9eVar, 0);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                list = (List) h13VarC.s(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new km2(i, fJ, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        km2 km2Var = (km2) obj;
        km2Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = km2.c;
        i13VarC.E(i9eVar, 0, km2Var.a);
        i13VarC.o(i9eVar, 1, (id7) zj7VarArr[1].getValue(), km2Var.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
