package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ow6 implements gt5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ c30 u;

    public /* synthetic */ ow6(c30 c30Var, boolean z) {
        this.u = c30Var;
        this.t = z;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        c30 c30Var = this.u;
        boolean z = this.t;
        xcd xcdVar = (xcd) obj;
        switch (b) {
            case 0:
                xcdVar.getClass();
                xcdVar.o(((Number) c30Var.t.getValue()).floatValue());
                xcdVar.p(((Number) c30Var.t.getValue()).floatValue());
                xcdVar.c(z ? 1.0f : 0.38f);
                break;
            default:
                xcdVar.getClass();
                xcdVar.o(((Number) c30Var.t.getValue()).floatValue());
                xcdVar.p(((Number) c30Var.t.getValue()).floatValue());
                xcdVar.c(z ? 1.0f : 0.38f);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ ow6(boolean z, c30 c30Var) {
        this.t = z;
        this.u = c30Var;
    }
}
