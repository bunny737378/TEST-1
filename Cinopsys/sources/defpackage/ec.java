package defpackage;

import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes2.dex */
public final class ec implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ qe8 t;

    public ec(qe8 qe8Var, ki1 ki1Var) {
        this.q = (byte) 9;
        this.t = qe8Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        qe8 qe8Var = this.t;
        switch (b) {
            case 0:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" Couldn't acknowledge purchase after restoring it, this most likely means the subscription has expired already or the product has already been acknowledged.");
            case 1:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" Amazon doesn't support product changes");
            case 2:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" Attempting to interact with the Amazon App Store while RevenueCat is configured not to complete purchases won't do anything. (See AmazonConfiguration.Builder.purchasesAreCompletedBy().) Please use syncAmazonPurchase to send purchases to RevenueCat instead.");
            case 3:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" Couldn't find sku for token %s");
            case 4:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" Billing Service disconnected");
            case 5:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" Not consuming in-app purchase according to server configuration. This is expected for non-consumable products. The user won't be able to purchase this product again.");
            case 6:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" Timed out waiting for the billing service to connect.");
            case 7:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" Activity passed into launchBillingFlow has a null intent, which may cause a crash. See https://github.com/RevenueCat/purchases-android/issues/381 for more information.");
            case 8:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" BillingClient connection retry already scheduled. Ignoring");
            case 9:
                StringBuilder sb = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb.append(' ');
                StringWriter stringWriter = new StringWriter();
                new Throwable().printStackTrace(new PrintWriter(stringWriter));
                String string = stringWriter.toString();
                string.getClass();
                return tb2.r(new Object[]{string}, 1, "Billing is disconnected and purchase methods won't work. Stacktrace: %s", sb);
            case 10:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" Couldn't consume purchase after restoring it, this most likely means the product has already been consumed.");
            case 11:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" Vending CustomerInfo from cache.");
            case 12:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" Vending CustomerInfo from cache.");
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" No cached CustomerInfo, fetching from network.");
            case 14:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" CustomerInfo updated from network.");
            case 15:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" CustomerInfo updated from syncing pending purchases.");
            case 16:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" Cleaning previously sent tokens");
            case 17:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" We were expecting to be able to return a cached response, but we can't find it. Retrying call with a new ETag");
            case 18:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" Configuring with UI preview mode user ID");
            case 19:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" Identifying with empty App User ID will be treated as anonymous.");
            case 20:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" The App User ID passed to configure differs from the cached App User ID. This does not automatically log in or alias the cached user. Call logIn with the new App User ID to transfer purchases and attributes.");
            case 21:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" Setting new anonymous App User ID - %s");
            case 22:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" No pending purchases to sync");
            case 23:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" Skipping automatic synchronization.");
            case 24:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" No pending purchases to sync");
            case 25:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" No pending purchases to sync");
            case 26:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" Product data is empty");
            case 27:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" Debug logging enabled");
            case 28:
                StringBuilder sb2 = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb2.append(' ');
                y9e y9eVar = pjc.u;
                return tb2.r(new Object[]{"11.3.0"}, 1, "SDK Version - %s", sb2);
            default:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" App backgrounded");
        }
    }

    public /* synthetic */ ec(qe8 qe8Var, byte b) {
        this.q = b;
        this.t = qe8Var;
    }
}
