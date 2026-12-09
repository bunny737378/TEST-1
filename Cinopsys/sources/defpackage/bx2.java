package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class bx2 {
    public final <T> id7 serializer(final id7 id7Var) {
        id7Var.getClass();
        return new sv5() { // from class: yw2
            private final i9e descriptor;

            {
                zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.common.ComponentOverride", this, 2);
                zlbVar.l("conditions", false);
                zlbVar.l("properties", false);
                this.descriptor = zlbVar;
            }

            @Override // defpackage.sv5
            public final id7[] a() {
                return new id7[]{id7Var};
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.sv5
            public final id7[] b() {
                return new id7[]{ny2.c[0].getValue(), id7Var};
            }

            @Override // defpackage.id7
            public final Object c(jv3 jv3Var) {
                i9e i9eVar = this.descriptor;
                h13 h13VarC = jv3Var.c(i9eVar);
                zj7[] zj7VarArr = ny2.c;
                boolean z = true;
                int i = 0;
                List list = null;
                c5b c5bVar = null;
                while (z) {
                    int iK = h13VarC.k(i9eVar);
                    if (iK == -1) {
                        z = false;
                    } else if (iK == 0) {
                        list = (List) h13VarC.s(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list);
                        i |= 1;
                    } else {
                        if (iK != 1) {
                            qp3.d(iK);
                            return null;
                        }
                        c5bVar = (c5b) h13VarC.s(i9eVar, 1, id7Var, c5bVar);
                        i |= 2;
                    }
                }
                h13VarC.a(i9eVar);
                return new ny2(i, list, c5bVar);
            }

            @Override // defpackage.id7
            public final void d(yp4 yp4Var, Object obj) {
                ny2 ny2Var = (ny2) obj;
                ny2Var.getClass();
                i9e i9eVar = this.descriptor;
                i13 i13VarC = yp4Var.c(i9eVar);
                i13VarC.o(i9eVar, 0, (id7) ny2.c[0].getValue(), ny2Var.a);
                i13VarC.o(i9eVar, 1, id7Var, ny2Var.b);
                i13VarC.a(i9eVar);
            }

            @Override // defpackage.id7
            public final i9e e() {
                return this.descriptor;
            }
        };
    }
}
