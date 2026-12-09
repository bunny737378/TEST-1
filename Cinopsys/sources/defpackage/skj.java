package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class skj implements a67 {
    public static final ef8 a = new ef8("WetrakrHttp");
    public static final ef8 b = new ef8("WetrakrQuota");

    public skj(String str) {
    }

    @Override // defpackage.a67
    public final obd a(dzc dzcVar) throws IOException {
        ef8 ef8Var = a;
        bad badVar = dzcVar.e;
        String str = badVar.b;
        badVar.a.b();
        try {
            obd obdVarB = dzcVar.b(badVar);
            pa6 pa6Var = obdVarB.x;
            ef8Var.getClass();
            String strB = pa6Var.b("X-Quota-Remaining");
            if (strB == null) {
                strB = null;
            }
            if (strB != null) {
                pa6Var.b("X-Quota-Limit");
                pa6Var.b("X-Quota-Reset");
                b.getClass();
            }
            return obdVarB;
        } catch (IOException e) {
            r1d.a(e.getClass()).d();
            ef8Var.getClass();
            throw e;
        }
    }
}
