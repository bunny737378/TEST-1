package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class di1 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ qe8 t;
    public final /* synthetic */ yhc u;

    public /* synthetic */ di1(qe8 qe8Var, yhc yhcVar, byte b) {
        this.q = b;
        this.t = qe8Var;
        this.u = yhcVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        yhc yhcVar = this.u;
        qe8 qe8Var = this.t;
        switch (b) {
            case 0:
                StringBuilder sb = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb.append(' ');
                return tb2.r(new Object[]{vbb.a1(yhcVar)}, 1, "BillingWrapper purchases updated: %s", sb);
            default:
                StringBuilder sb2 = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb2.append(' ');
                yhcVar.getClass();
                return tb2.r(new Object[]{vbb.a1(yhcVar)}, 1, "Purchase history retrieved %s", sb2);
        }
    }
}
