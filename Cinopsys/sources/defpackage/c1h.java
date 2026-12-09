package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c1h implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ h1h t;

    public /* synthetic */ c1h(h1h h1hVar, byte b) {
        this.q = b;
        this.t = h1hVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        byte b2 = 1;
        woi woiVar = woi.a;
        h1h h1hVar = this.t;
        switch (b) {
            case 0:
                if (!((Boolean) obj).booleanValue()) {
                    h1hVar.x1();
                    egi egiVar = h1hVar.I;
                    y3h y3hVar = egiVar.a;
                    uq3 uq3Var = egiVar.b;
                    y3hVar.b.a().r();
                    q0h q0hVar = y3hVar.b;
                    q0hVar.f(null);
                    egiVar.o(q0hVar);
                    y3hVar.b(uq3Var, true, l1h.q);
                    y3hVar.f(true);
                    y3hVar.e(y3hVar.b.w);
                    h1hVar.I.a();
                } else if (((l27) ((n27) ((m27) bki.p(h1hVar, x13.i))).a.getValue()).a != 1) {
                    h1hVar.K.x(false);
                }
                ual.T(h1hVar, new b1h(h1hVar, b2));
                return woiVar;
            case 1:
                lyb.u(h1hVar);
                return woiVar;
            case 2:
                if4 if4Var = new if4();
                h1hVar.O.c(if4Var);
                h1hVar.S = if4Var;
                lyb.u(h1hVar);
                return woiVar;
            case 3:
                w4h w4hVar = h1hVar.J;
                long jK = ((rma) obj).a;
                dh7 dh7VarC = w4hVar.c();
                if (dh7VarC != null && dh7VarC.w()) {
                    jK = dh7VarC.K(jK);
                }
                int iE = h1hVar.J.e(jK, true);
                if (iE >= 0) {
                    h1hVar.I.m(ual.c(iE, iE));
                }
                h1hVar.K.C(y66.q, jK);
                return woiVar;
            case 4:
                h1hVar.y1();
                h1hVar.K.b();
                lyb.u(h1hVar);
                return woiVar;
            case 5:
                h1hVar.y1();
                return woiVar;
            case 6:
                List list = (List) obj;
                u4h u4hVarD = h1hVar.J.d();
                return Boolean.valueOf(u4hVarD != null ? list.add(u4hVarD) : false);
            default:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                h1hVar.K.k.setValue(bool);
                return woiVar;
        }
    }
}
