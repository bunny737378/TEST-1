package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class y65 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ a6a t;
    public final /* synthetic */ ut5 u;
    public final /* synthetic */ ut5 v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ qt5 x;
    public final /* synthetic */ qt5 y;

    public /* synthetic */ y65(Object obj, a6a a6aVar, ut5 ut5Var, ut5 ut5Var2, qt5 qt5Var, qt5 qt5Var2, byte b) {
        this.q = b;
        this.w = obj;
        this.t = a6aVar;
        this.u = ut5Var;
        this.v = ut5Var2;
        this.x = qt5Var;
        this.y = qt5Var2;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        qt5 qt5Var = this.y;
        qt5 qt5Var2 = this.x;
        ut5 ut5Var = this.v;
        Object obj = this.w;
        ut5 ut5Var2 = this.u;
        switch (b) {
            case 0:
                w35 w35Var = (w35) obj;
                gt5 gt5Var = (gt5) qt5Var2;
                gt5 gt5Var2 = (gt5) qt5Var;
                wh9 wh9Var = w35Var.c;
                String str = w35Var.a;
                int iOrdinal = wh9Var.ordinal();
                a6a a6aVar = this.t;
                if (iOrdinal == 0) {
                    cs4.e0(a6aVar, w35Var, wh9.t);
                    ut5Var2.p(str, null);
                } else if (iOrdinal == 1) {
                    cs4.e0(a6aVar, w35Var, wh9.u);
                    ut5Var.p(str, null);
                } else if (iOrdinal == 2 || iOrdinal == 3) {
                    exd exdVarO = lt4.O(w35Var);
                    if (exdVarO != null) {
                        gt5Var.j(exdVarO);
                    }
                } else if (iOrdinal == 6) {
                    gt5Var2.j(str);
                }
                return woiVar;
            default:
                src srcVar = (src) obj;
                if (srcVar instanceof orc) {
                    orc orcVar = (orc) srcVar;
                    rh9.a(this.t, orcVar.c, wh9.t, orcVar.d, false, orcVar.e, orcVar.f, orcVar.g, null, orcVar.h, null, null, null, null, null, null, orcVar.i, null, null, true, 229000);
                    ut5Var2.p(orcVar.c, null);
                    return woiVar;
                }
                if (srcVar instanceof qrc) {
                    qrc qrcVar = (qrc) srcVar;
                    String str2 = qrcVar.c;
                    boolean z = qrcVar.l;
                    rh9.a(this.t, str2, z ? wh9.t : wh9.u, qrcVar.d, z, qrcVar.e, qrcVar.f, qrcVar.g, null, qrcVar.h, null, null, null, null, null, null, qrcVar.i, null, null, true, 228992);
                    if (qrcVar.l) {
                        ut5Var2.p(str2, Boolean.TRUE);
                        return woiVar;
                    }
                    ut5Var.p(str2, null);
                    return woiVar;
                }
                if (srcVar instanceof prc) {
                    prc prcVar = (prc) srcVar;
                    ((vt5) qt5Var2).g(prcVar.c, Integer.valueOf(prcVar.d), prcVar.i);
                    return woiVar;
                }
                if (!(srcVar instanceof nrc)) {
                    qp3.c();
                    return null;
                }
                nrc nrcVar = (nrc) srcVar;
                ((wt5) qt5Var).n(nrcVar.c, Integer.valueOf(nrcVar.d), Integer.valueOf(nrcVar.e), nrcVar.l);
                return woiVar;
        }
    }
}
