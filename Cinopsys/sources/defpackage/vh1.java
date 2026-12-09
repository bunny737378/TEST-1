package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vh1 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ zh1 t;

    public /* synthetic */ vh1(zh1 zh1Var, byte b) {
        this.q = b;
        this.t = zh1Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        zh1 zh1Var = this.t;
        switch (b) {
            case 0:
                if (!((Boolean) obj).booleanValue()) {
                    zh1Var.j(ntb.UNKNOWN);
                } else {
                    zh1Var.j(ntb.INAPP);
                }
                break;
            default:
                ((ujc) obj).getClass();
                zh1Var.j(ntb.UNKNOWN);
                break;
        }
        return woiVar;
    }
}
