package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class pe0 extends kz6 {
    public final /* synthetic */ byte v = 0;
    public final /* synthetic */ Object w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pe0(xe0 xe0Var) {
        super(xe0Var.u);
        this.w = xe0Var;
    }

    @Override // defpackage.kz6
    public final Object a(int i) {
        byte b = this.v;
        Object obj = this.w;
        switch (b) {
            case 0:
                return ((ve0) obj).f(i);
            default:
                return ((xe0) obj).t[i];
        }
    }

    @Override // defpackage.kz6
    public final void b(int i) {
        byte b = this.v;
        Object obj = this.w;
        switch (b) {
            case 0:
                ((ve0) obj).g(i);
                break;
            default:
                ((xe0) obj).b(i);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pe0(ve0 ve0Var) {
        super(ve0Var.u);
        this.w = ve0Var;
    }
}
