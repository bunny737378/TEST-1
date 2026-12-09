package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rf0 implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ dw6 t;

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        dw6 dw6Var = this.t;
        switch (b) {
            case 0:
                ((Integer) obj).intValue();
                ejh ejhVar = (ejh) obj2;
                ejhVar.getClass();
                return cg5.m(dw6Var.name(), "_", ejhVar.e);
            default:
                ((Integer) obj2).getClass();
                lt4.l(dw6Var, (uu5) obj, nal.K(1));
                return woi.a;
        }
    }

    public /* synthetic */ rf0(dw6 dw6Var, int i) {
        this.t = dw6Var;
    }
}
