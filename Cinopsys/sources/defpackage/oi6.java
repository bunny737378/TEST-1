package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class oi6 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ qt5 t;
    public final /* synthetic */ int u;

    public /* synthetic */ oi6(int i, et5 et5Var) {
        this.q = (byte) 2;
        this.u = i;
        this.t = et5Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        qt5 qt5Var = this.t;
        int i = this.u;
        switch (b) {
            case 0:
                ((gt5) qt5Var).j(Integer.valueOf(i));
                return woiVar;
            case 1:
                ((gt5) qt5Var).j(Integer.valueOf(i));
                return woiVar;
            default:
                return new qx3(0.0f, i, (et5) qt5Var);
        }
    }

    public /* synthetic */ oi6(gt5 gt5Var, int i, byte b) {
        this.q = b;
        this.t = gt5Var;
        this.u = i;
    }
}
