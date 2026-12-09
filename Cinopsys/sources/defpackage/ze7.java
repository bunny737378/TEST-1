package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ze7 {
    public final <T> id7 serializer(final id7 id7Var) {
        id7Var.getClass();
        return new sv5() { // from class: ye7
            private final i9e descriptor;

            {
                zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.klipy.KlipyResponse", this, 3);
                zlbVar.l("result", true);
                zlbVar.l("data", true);
                zlbVar.l("message", true);
                this.descriptor = zlbVar;
            }

            @Override // defpackage.sv5
            public final id7[] a() {
                return new id7[]{id7Var};
            }

            @Override // defpackage.sv5
            public final id7[] b() {
                return new id7[]{al1.a, rn3.C(id7Var), rn3.C(ocg.a)};
            }

            @Override // defpackage.id7
            public final Object c(jv3 jv3Var) {
                i9e i9eVar = this.descriptor;
                h13 h13VarC = jv3Var.c(i9eVar);
                boolean z = true;
                int i = 0;
                boolean z2 = false;
                Object objY = null;
                String str = null;
                while (z) {
                    int iK = h13VarC.k(i9eVar);
                    if (iK == -1) {
                        z = false;
                    } else if (iK == 0) {
                        z2 = h13VarC.z(i9eVar, 0);
                        i |= 1;
                    } else if (iK == 1) {
                        objY = h13VarC.y(i9eVar, 1, id7Var, objY);
                        i |= 2;
                    } else {
                        if (iK != 2) {
                            qp3.d(iK);
                            return null;
                        }
                        str = (String) h13VarC.y(i9eVar, 2, ocg.a, str);
                        i |= 4;
                    }
                }
                h13VarC.a(i9eVar);
                return new af7(i, objY, str, z2);
            }

            @Override // defpackage.id7
            public final void d(yp4 yp4Var, Object obj) {
                af7 af7Var = (af7) obj;
                af7Var.getClass();
                String str = af7Var.c;
                Object obj2 = af7Var.b;
                boolean z = af7Var.a;
                i9e i9eVar = this.descriptor;
                i13 i13VarC = yp4Var.c(i9eVar);
                if (i13VarC.f(i9eVar) || z) {
                    i13VarC.n(i9eVar, 0, z);
                }
                if (i13VarC.f(i9eVar) || obj2 != null) {
                    i13VarC.z(i9eVar, 1, id7Var, obj2);
                }
                if (i13VarC.f(i9eVar) || str != null) {
                    i13VarC.z(i9eVar, 2, ocg.a, str);
                }
                i13VarC.a(i9eVar);
            }

            @Override // defpackage.id7
            public final i9e e() {
                return this.descriptor;
            }
        };
    }
}
