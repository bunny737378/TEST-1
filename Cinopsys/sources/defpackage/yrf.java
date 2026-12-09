package defpackage;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Handler;
import android.util.Log;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class yrf extends vg1 {
    public final u54 v;
    public final Handler w;
    public final vv0 x;

    public yrf(u54 u54Var, Handler handler, zkc zkcVar, vv0 vv0Var) {
        super(zkcVar);
        this.v = u54Var;
        this.w = handler;
        this.x = vv0Var;
    }

    @Override // defpackage.vg1
    public final void i() {
        se8 se8Var = se8.DEBUG;
        se8 se8Var2 = m23.a;
        if (m23.a.compareTo(se8Var) <= 0) {
            q8k.i(se8Var, new StringBuilder("[Purchases] - "), "SimulatedStoreBillingAbstract: Ending connection");
        }
    }

    @Override // defpackage.vg1
    public final void m(Activity activity, String str, blc blcVar, k9d k9dVar, hqb hqbVar, Boolean bool) throws yjc {
        activity.getClass();
        blcVar.getClass();
        se8 se8Var = se8.DEBUG;
        if (m23.a.compareTo(se8Var) <= 0) {
            Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), "SimulatedStoreBillingAbstract: makePurchaseAsync for product: " + blcVar.a());
        }
        zrf zrfVar = blcVar instanceof zrf ? (zrf) blcVar : null;
        if (zrfVar == null) {
            throw new yjc(new ujc(wjc.ProductNotAvailableForPurchaseError, "Purchasing data is not a valid SimulatedStorePurchasingData: " + blcVar.a()), null);
        }
        uyg uygVar = zrfVar.c;
        StringBuilder sb = new StringBuilder("This is a test purchase and should only be used during development. In production, use a Google/Amazon API key from RevenueCat.\n\n");
        StringBuilder sb2 = new StringBuilder("Product: ");
        sb2.append(uygVar.a);
        byte b = 10;
        sb2.append('\n');
        sb.append(sb2.toString());
        sb.append("Price: " + uygVar.e.q + '\n');
        dfg dfgVarE = uygVar.e();
        if (dfgVarE != null) {
            for (uqb uqbVar : dfgVarE.d()) {
                sb.append("Phase: " + uqbVar.v.q + " for " + uqbVar.q.u + '\n');
            }
        }
        String string = sb.toString();
        etd etdVar = new etd(this, uygVar, hqbVar, b);
        xrf xrfVar = new xrf(this, (byte) 0);
        final xrf xrfVar2 = new xrf(this, (byte) 1);
        new AlertDialog.Builder(activity).setTitle("Test Store Purchase").setMessage(string).setPositiveButton("Test valid purchase", new jw3(etdVar, (byte) 0)).setNegativeButton("Test failed purchase", new jw3(xrfVar, (byte) 1)).setNeutralButton("Cancel", new jw3(xrfVar2, (byte) 2)).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: kw3
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                xrfVar2.b();
            }
        }).show();
    }

    @Override // defpackage.vg1
    public final void o(ntb ntbVar, Set set, gt5 gt5Var, gt5 gt5Var2) {
        ntbVar.getClass();
        se8 se8Var = se8.DEBUG;
        if (m23.a.compareTo(se8Var) <= 0) {
            Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), "SimulatedStoreBillingAbstract: queryProductDetailsAsync for products: " + set);
        }
        vv0 vv0Var = this.x;
        String strK = this.v.k();
        if (strK == null) {
            strK = "";
        }
        wrf wrfVar = new wrf(gt5Var, gt5Var2, (byte) 0);
        qq4 qq4Var = new qq4(strK, set);
        String strF = qq4Var.f((3 & 1) == 0);
        pv0 pv0Var = new pv0(vv0Var, qq4Var, strK, strF);
        synchronized (vv0Var) {
            vv0Var.b(vv0Var.n, pv0Var, vv0Var.b, strF, new k3b(wrfVar, gt5Var2), lz3.NONE);
        }
    }

    @Override // defpackage.vg1
    public final void q(Activity activity, List list, qs7 qs7Var) {
        se8 se8Var = se8.DEBUG;
        if (m23.a.compareTo(se8Var) <= 0) {
            q8k.i(se8Var, new StringBuilder("[Purchases] - "), "SimulatedStoreBillingAbstract: showInAppMessagesIfNeeded - no-op for test store");
        }
    }

    @Override // defpackage.vg1
    public final void r(long j) {
        this.w.postDelayed(new cf(this, (byte) 9), 0L);
    }
}
