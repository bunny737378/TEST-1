package defpackage;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.ResultReceiver;
import com.amazon.device.iap.model.RequestId;
import com.revenuecat.purchases.amazon.purchasing.ProxyAmazonBillingActivity;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class tgc {
    public /* synthetic */ q70 a;
    public final IntentFilter b;

    public tgc() {
        int i = q70.c;
        this.b = new IntentFilter("com.revenuecat.purchases.purchase_finished");
    }

    public final void a(ProxyAmazonBillingActivity proxyAmazonBillingActivity, Bundle bundle) {
        RequestId requestIdE;
        q70 q70Var = new q70(proxyAmazonBillingActivity);
        this.a = q70Var;
        int i = Build.VERSION.SDK_INT;
        IntentFilter intentFilter = this.b;
        if (i >= 33) {
            proxyAmazonBillingActivity.registerReceiver(q70Var, intentFilter, 2);
        } else {
            proxyAmazonBillingActivity.registerReceiver(q70Var, intentFilter);
        }
        if (bundle == null) {
            Intent intent = proxyAmazonBillingActivity.getIntent();
            intent.getClass();
            String stringExtra = intent.getStringExtra("sku");
            ResultReceiver resultReceiver = (ResultReceiver) intent.getParcelableExtra("result_receiver");
            clc clcVar = (clc) intent.getParcelableExtra("purchasing_service_provider");
            if (stringExtra == null || resultReceiver == null || clcVar == null) {
                ayc.w(new ujc(wjc.PurchaseInvalidError, String.format("Failed to make purchase. Arguments are invalid. \n Intent: %s", Arrays.copyOf(new Object[]{intent.toUri(0)}, 1))));
                requestIdE = null;
            } else {
                requestIdE = ((tx3) clcVar).e(stringExtra);
                Bundle bundle2 = new Bundle();
                bundle2.putParcelable("request_id", (Parcelable) requestIdE);
                resultReceiver.send(0, bundle2);
            }
            if (requestIdE == null) {
                proxyAmazonBillingActivity.finish();
            }
        }
    }
}
