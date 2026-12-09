package defpackage;

import java.util.Date;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t9b implements sv5 {
    public static final t9b a;
    private static final i9e descriptor;

    static {
        t9b t9bVar = new t9b();
        a = t9bVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.events.PaywallEvent.CreationData", t9bVar, 2);
        zlbVar.l("id", false);
        zlbVar.l("date", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{wli.a, xs3.b};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        UUID uuid = null;
        Date date = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                uuid = (UUID) h13VarC.s(i9eVar, 0, wli.a, uuid);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                date = (Date) h13VarC.s(i9eVar, 1, xs3.b, date);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new v9b(i, uuid, date);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        v9b v9bVar = (v9b) obj;
        v9bVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.o(i9eVar, 0, wli.a, v9bVar.a);
        i13VarC.o(i9eVar, 1, xs3.b, v9bVar.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
