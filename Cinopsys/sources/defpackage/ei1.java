package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ei1 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ qe8 t;
    public final /* synthetic */ ih1 u;

    public /* synthetic */ ei1(qe8 qe8Var, ih1 ih1Var, byte b) {
        this.q = b;
        this.t = qe8Var;
        this.u = ih1Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        ih1 ih1Var = this.u;
        qe8 qe8Var = this.t;
        switch (b) {
            case 0:
                StringBuilder sb = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb.append(' ');
                return tb2.r(new Object[]{ick.E0(ih1Var)}, 1, "Failed to launch billing intent. %s", sb);
            case 1:
                StringBuilder sb2 = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb2.append(' ');
                return tb2.r(new Object[]{ick.E0(ih1Var)}, 1, "Billing Service Setup finished with error code: %s", sb2);
            case 2:
                StringBuilder sb3 = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb3.append(' ');
                return tb2.r(new Object[]{ick.E0(ih1Var)}, 1, "Billing Service Setup finished with error code: %s", sb3);
            case 3:
                StringBuilder sb4 = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb4.append(' ');
                return tb2.r(new Object[]{Integer.valueOf(ih1Var.a)}, 1, "BillingClient getBillingConfigAsync has returned more than once, with result: %s.", sb4);
            case 4:
                StringBuilder sb5 = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb5.append(' ');
                return tb2.r(new Object[]{Integer.valueOf(ih1Var.a)}, 1, "BillingClient queryProductDetails has returned more than once, with result: %s. More info here: https://rev.cat/google-duplicated-listener-timeouts", sb5);
            case 5:
                StringBuilder sb6 = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb6.append(' ');
                return tb2.r(new Object[]{Integer.valueOf(ih1Var.a)}, 1, "BillingClient queryPurchaseHistory has returned more than once, with result: %s. More info here: https://rev.cat/google-duplicated-listener-timeouts", sb6);
            default:
                StringBuilder sb7 = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb7.append(' ');
                return tb2.r(new Object[]{Integer.valueOf(ih1Var.a)}, 1, "BillingClient queryPurchases has returned more than once, with result: %s.", sb7);
        }
    }
}
