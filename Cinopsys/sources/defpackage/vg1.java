package defpackage;

import android.app.Activity;
import android.util.Log;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class vg1 {
    public final zkc q;
    public volatile ehd t;
    public volatile p26 u;

    public vg1(zkc zkcVar) {
        this.q = zkcVar;
    }

    public void g() {
        this.u = null;
        i();
    }

    public void h(boolean z, wag wagVar, boolean z2, kob kobVar) {
        wagVar.getClass();
        kobVar.getClass();
        se8 se8Var = se8.DEBUG;
        se8 se8Var2 = m23.a;
        if (m23.a.compareTo(se8Var) <= 0) {
            q8k.i(se8Var, new StringBuilder("[Purchases] - "), "SimulatedStoreBillingAbstract: consumeAndSave - no-op for test store");
        }
    }

    public void j(String str, ntb ntbVar, String str2, gt5 gt5Var, gt5 gt5Var2) {
        ntbVar.getClass();
        str2.getClass();
        se8 se8Var = se8.DEBUG;
        if (m23.a.compareTo(se8Var) <= 0) {
            Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), "SimulatedStoreBillingAbstract: findPurchaseInPurchaseHistory for product: " + str2 + " will always fail");
        }
        ((xva) gt5Var2).j(new ujc(wjc.PurchaseNotAllowedError, "No active purchase found for product: ".concat(str2)));
    }

    public final synchronized p26 k() {
        return this.u;
    }

    public void l(gt5 gt5Var, gt5 gt5Var2) {
        se8 se8Var = se8.DEBUG;
        if (m23.a.compareTo(se8Var) <= 0) {
            q8k.i(se8Var, new StringBuilder("[Purchases] - "), "SimulatedStoreBillingAbstract: getStorefront - returning US by default");
        }
        gt5Var.j("US");
    }

    public abstract void m(Activity activity, String str, blc blcVar, k9d k9dVar, hqb hqbVar, Boolean bool);

    public void n(gt5 gt5Var, gt5 gt5Var2, String str) {
        se8 se8Var = se8.DEBUG;
        if (m23.a.compareTo(se8Var) <= 0) {
            q8k.i(se8Var, new StringBuilder("[Purchases] - "), "SimulatedStoreBillingAbstract: queryAllPurchases - returning empty list");
        }
        gt5Var.j(mp4.q);
    }

    public abstract void o(ntb ntbVar, Set set, gt5 gt5Var, gt5 gt5Var2);

    public void p(gt5 gt5Var, gt5 gt5Var2, String str) {
        str.getClass();
        se8 se8Var = se8.DEBUG;
        if (m23.a.compareTo(se8Var) <= 0) {
            q8k.i(se8Var, new StringBuilder("[Purchases] - "), "SimulatedStoreBillingAbstract: queryPurchases - returning empty map");
        }
        gt5Var.j(np4.q);
    }

    public abstract void r(long j);

    public void i() {
    }

    public void q(Activity activity, List list, qs7 qs7Var) {
    }
}
