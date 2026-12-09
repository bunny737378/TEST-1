package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y86 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ c96 t;

    public /* synthetic */ y86(c96 c96Var, byte b) {
        this.q = b;
        this.t = c96Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        c96 c96Var = this.t;
        switch (b) {
            case 0:
                return c96Var.x0;
            case 1:
                e96 e96Var = c96Var.H0;
                if (e96Var instanceof h16) {
                    return (h16) e96Var;
                }
                return null;
            case 2:
                return (w86) c96Var.z0.getValue();
            case 3:
                c96Var.I |= 4;
                c96Var.Q1(true);
                return woi.a;
            case 4:
                return new w86(c96Var);
            default:
                return new voa(new y86(c96Var, (byte) 0), new z86(c96Var, (byte) 0));
        }
    }
}
