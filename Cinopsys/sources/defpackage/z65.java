package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z65 implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt5 t;
    public final /* synthetic */ e4a u;

    public z65(e4a e4aVar, gt5 gt5Var) {
        this.q = (byte) 0;
        this.u = e4aVar;
        this.t = gt5Var;
    }

    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        byte b = this.q;
        woi woiVar = woi.a;
        gt5 gt5Var = this.t;
        e4a e4aVar = this.u;
        switch (b) {
            case 0:
                g75 g75Var = (g75) ql2.N0(((Number) obj).intValue(), (mx6) e4aVar.getValue());
                if (g75Var != null) {
                    gt5Var.j(new e55(g75Var));
                }
                break;
            case 1:
                int iIntValue = ((Number) obj).intValue();
                zk4 zk4Var = a18.a;
                z68 z68Var = (z68) ql2.N0(iIntValue, (mx6) e4aVar.getValue());
                if (z68Var != null) {
                    gt5Var.j(z68Var);
                }
                break;
            default:
                int iIntValue2 = ((Number) obj).intValue();
                if (iIntValue2 != ((Number) e4aVar.getValue()).intValue()) {
                    gt5Var.j(new Integer(iIntValue2));
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ z65(gt5 gt5Var, e4a e4aVar, byte b) {
        this.q = b;
        this.t = gt5Var;
        this.u = e4aVar;
    }
}
