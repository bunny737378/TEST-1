package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fn4 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ e4a t;
    public final /* synthetic */ ut5 u;

    public /* synthetic */ fn4(ut5 ut5Var, e4a e4aVar, byte b) {
        this.q = b;
        this.u = ut5Var;
        this.t = e4aVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        Integer numB;
        String str;
        Integer numB2;
        Integer numW;
        String str2;
        Integer numW2;
        byte b = this.q;
        String str3 = "";
        woi woiVar = woi.a;
        e4a e4aVar = this.t;
        ut5 ut5Var = this.u;
        switch (b) {
            case 0:
                ut5Var.p(Float.valueOf(((ti2) e4aVar.getValue()).a), Float.valueOf(((ti2) e4aVar.getValue()).b));
                break;
            case 1:
                nv9 nv9Var = ((nz9) e4aVar.getValue()).d;
                if (nv9Var != null && (numB = gk7.B(nv9Var)) != null) {
                    Integer numValueOf = Integer.valueOf(numB.intValue());
                    nv9 nv9Var2 = ((nz9) e4aVar.getValue()).d;
                    if (nv9Var2 != null && (str = nv9Var2.b) != null) {
                        str3 = str;
                    }
                    ut5Var.p(numValueOf, str3);
                }
                break;
            case 2:
                nv9 nv9Var3 = ((nz9) e4aVar.getValue()).d;
                if (nv9Var3 != null && (numB2 = gk7.B(nv9Var3)) != null) {
                    ut5Var.p(numB2, wh9.t);
                }
                break;
            case 3:
                cte cteVar = ((nxe) e4aVar.getValue()).d;
                if (cteVar != null && (numW = h7e.W(cteVar)) != null) {
                    Integer numValueOf2 = Integer.valueOf(numW.intValue());
                    cte cteVar2 = ((nxe) e4aVar.getValue()).d;
                    if (cteVar2 != null && (str2 = cteVar2.b) != null) {
                        str3 = str2;
                    }
                    ut5Var.p(numValueOf2, str3);
                }
                break;
            default:
                cte cteVar3 = ((nxe) e4aVar.getValue()).d;
                if (cteVar3 != null && (numW2 = h7e.W(cteVar3)) != null) {
                    ut5Var.p(numW2, wh9.u);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ fn4(e4a e4aVar, ut5 ut5Var, byte b) {
        this.q = b;
        this.t = e4aVar;
        this.u = ut5Var;
    }
}
