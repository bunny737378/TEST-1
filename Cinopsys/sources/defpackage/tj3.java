package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tj3 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt5 t;
    public final /* synthetic */ String u;
    public final /* synthetic */ e4a v;

    public /* synthetic */ tj3(gt5 gt5Var, String str, e4a e4aVar, byte b) {
        this.q = b;
        this.t = gt5Var;
        this.u = str;
        this.v = e4aVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.v;
        String str = this.u;
        gt5 gt5Var = this.t;
        switch (b) {
            case 0:
                gt5Var.j(str);
                e4aVar.setValue(Boolean.FALSE);
                break;
            default:
                e4aVar.setValue(Boolean.FALSE);
                gt5Var.j(str);
                break;
        }
        return woiVar;
    }
}
