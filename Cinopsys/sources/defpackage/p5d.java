package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p5d implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ j56 t;

    public /* synthetic */ p5d(j56 j56Var, byte b) {
        this.q = b;
        this.t = j56Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        j56 j56Var = this.t;
        switch (b) {
            case 0:
                ph4 ph4Var = (ph4) obj;
                ph4Var.getClass();
                qt.t(ph4Var, j56Var);
                break;
            case 1:
                ph4 ph4Var2 = (ph4) obj;
                ph4Var2.getClass();
                if (j56Var != null) {
                    qt.t(ph4Var2, j56Var);
                }
                break;
            default:
                ei7 ei7Var = (ei7) obj;
                ei7Var.getClass();
                ei7Var.A(d26.O(ei7Var.i()), new x86(ei7Var, (byte) 1), j56Var);
                qt.t(ei7Var, j56Var);
                break;
        }
        return woiVar;
    }
}
