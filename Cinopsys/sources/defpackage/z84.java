package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z84 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ea4 t;

    public /* synthetic */ z84(ea4 ea4Var, byte b) {
        this.q = b;
        this.t = ea4Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        r84 r84Var = r84.a;
        woi woiVar = woi.a;
        ea4 ea4Var = this.t;
        switch (b) {
            case 0:
                ea4Var.p(r84Var);
                break;
            case 1:
                ea4Var.p(r84Var);
                break;
            case 2:
                ea4Var.p(s84.a);
                break;
            default:
                ea4Var.p(p84.a);
                break;
        }
        return woiVar;
    }
}
