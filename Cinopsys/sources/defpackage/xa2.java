package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xa2 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt5 t;
    public final /* synthetic */ j27 u;

    public /* synthetic */ xa2(gt5 gt5Var, j27 j27Var, byte b) {
        this.q = b;
        this.t = gt5Var;
        this.u = j27Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        j27 j27Var = this.u;
        gt5 gt5Var = this.t;
        int iIntValue = ((Integer) obj).intValue();
        switch (b) {
            case 0:
                lie lieVarQ = j27Var.Q(iIntValue);
                gt5Var.j(Boolean.valueOf(lieVarQ != null && lieVarQ.c));
                break;
            case 1:
                lie lieVarQ2 = j27Var.Q(iIntValue);
                gt5Var.j(Boolean.valueOf(lieVarQ2 != null && lieVarQ2.c));
                break;
            case 2:
                lie lieVarQ3 = j27Var.Q(iIntValue);
                gt5Var.j(Boolean.valueOf(lieVarQ3 != null && lieVarQ3.c));
                break;
            case 3:
                lie lieVarQ4 = j27Var.Q(iIntValue);
                gt5Var.j(Boolean.valueOf(lieVarQ4 != null && lieVarQ4.c));
                break;
            default:
                lie lieVarQ5 = j27Var.Q(iIntValue);
                gt5Var.j(Boolean.valueOf(lieVarQ5 != null && lieVarQ5.c));
                break;
        }
        return woiVar;
    }
}
