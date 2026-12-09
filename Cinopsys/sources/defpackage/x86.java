package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x86 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ei7 t;

    public /* synthetic */ x86(ei7 ei7Var, b1d b1dVar, foe foeVar) {
        this.q = (byte) 2;
        this.t = ei7Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) throws Exception {
        byte b = this.q;
        woi woiVar = woi.a;
        ei7 ei7Var = this.t;
        ph4 ph4Var = (ph4) obj;
        switch (b) {
            case 0:
                ph4Var.getClass();
                s06.J(ei7Var);
                break;
            case 1:
                ph4Var.getClass();
                ei7Var.a();
                break;
            case 2:
                ei7Var.a();
                break;
            default:
                ph4Var.getClass();
                ei7Var.a();
                break;
        }
        return woiVar;
    }

    public /* synthetic */ x86(ei7 ei7Var, byte b) {
        this.q = b;
        this.t = ei7Var;
    }
}
