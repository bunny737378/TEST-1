package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xw5 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ v2 t;
    public final /* synthetic */ gt5 u;

    public /* synthetic */ xw5(v2 v2Var, gt5 gt5Var, byte b) {
        this.q = b;
        this.t = v2Var;
        this.u = gt5Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        gt5 gt5Var = this.u;
        v2 v2Var = this.t;
        mn7 mn7Var = (mn7) obj;
        switch (b) {
            case 0:
                mn7Var.getClass();
                mn7Var.u0(v2Var.size(), new gl5(new sp5((byte) 5), v2Var, (byte) 4), new zb(v2Var, (byte) 5), new cz2(802480018, true, new tb(v2Var, gt5Var, (byte) 5)));
                break;
            default:
                mn7Var.getClass();
                mn7Var.u0(v2Var.b(), new pyd(new ryi((byte) 2), v2Var, (byte) 24), new jne(v2Var, (byte) 15), new cz2(802480018, true, new u21(v2Var, gt5Var, (byte) 9)));
                break;
        }
        return woiVar;
    }
}
