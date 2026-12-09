package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z86 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ c96 t;

    public /* synthetic */ z86(c96 c96Var, byte b) {
        this.q = b;
        this.t = c96Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        c96 c96Var = this.t;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    c96Var.b0++;
                }
                if (!c96Var.Q) {
                    c96Var.Q = true;
                    leg.u0(c96Var);
                    c96Var.e0.getClass();
                }
                break;
            default:
                obj.getClass();
                c96Var.I |= 16;
                if (c96Var.F) {
                    c96Var.I0();
                }
                break;
        }
        return woiVar;
    }
}
