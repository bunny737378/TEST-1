package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fi1 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ qe8 t;
    public final /* synthetic */ ki1 u;

    public /* synthetic */ fi1(qe8 qe8Var, ki1 ki1Var, byte b) {
        this.q = b;
        this.t = qe8Var;
        this.u = ki1Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        xg1 xg1Var;
        xg1 xg1Var2;
        switch (this.q) {
            case 0:
                StringBuilder sb = new StringBuilder(ql2.R0(this.t.a(), "", null, null, null, 62));
                sb.append(' ');
                ki1 ki1Var = this.u;
                synchronized (ki1Var) {
                    xg1Var = ki1Var.F;
                }
                return tb2.r(new Object[]{xg1Var != null ? xg1Var.toString() : null}, 1, "Billing Service disconnected for %s", sb);
            case 1:
                StringBuilder sb2 = new StringBuilder(ql2.R0(this.t.a(), "", null, null, null, 62));
                sb2.append(' ');
                ki1 ki1Var2 = this.u;
                synchronized (ki1Var2) {
                    xg1Var2 = ki1Var2.F;
                }
                return tb2.r(new Object[]{xg1Var2 != null ? xg1Var2.toString() : null}, 1, "Billing Service Setup finished for %s", sb2);
            default:
                StringBuilder sb3 = new StringBuilder(ql2.R0(this.t.a(), "", null, null, null, 62));
                sb3.append(' ');
                return tb2.r(new Object[]{Long.valueOf(this.u.I)}, 1, "Retrying BillingClient connection after backoff of %s milliseconds.", sb3);
        }
    }
}
