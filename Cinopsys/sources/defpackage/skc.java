package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class skc implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ qe8 t;

    public /* synthetic */ skc(qe8 qe8Var, byte b) {
        this.q = b;
        this.t = qe8Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        qe8 qe8Var = this.t;
        switch (b) {
            case 0:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" Restoring purchases");
            case 1:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" allowSharingPlayStoreAccount is set to false and restorePurchases has been called. This will 'alias' any app user id's sharing the same receipt. Are you sure you want to do this? More info here: https://errors.rev.cat/allowsSharingPlayStoreAccount");
            case 2:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" Restoring purchases not available in test store. Returning current CustomerInfo.");
            case 3:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" No purchases found to restore. This will happen if the user does not have any active subscriptions or unconsumed one-time products.Please make sure you're using the correct Store account (Google/Amazon) and that you have configured your one-time products correctly as either consumables (that can be purchased multiple times) or non-consumables (that can only be purchased one by each user) in the RevenueCat dashboard. This will return the current CustomerInfo.");
            case 4:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" Automatic syncing of purchases has been disabled. \nRevenueCat won’t observe the new purchases from the store, and it will not sync any purchase \nautomatically. Call syncPurchases whenever a new transaction is completed so the \nreceipt is sent to RevenueCat’s backend. Consumables disappear from the receipt \nafter the transaction is finished, so make sure purchases are synced before \nfinishing any consumable transaction, otherwise RevenueCat won’t register the \npurchase.");
            case 5:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" finishTransactions is set to false and a purchase has been started. Are you sure you want to do this? More info here: https://errors.rev.cat/finishTransactions");
            case 6:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" finishTransactions is set to false and a purchase has been started. Are you sure you want to do this? More info here: https://errors.rev.cat/finishTransactions");
            case 7:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" Syncing purchases not available in test store. Returning current CustomerInfo.");
            case 8:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" productId list is empty, skipping queryProductDetailsAsync call");
            case 9:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" Purchase history is empty.");
            case 10:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" Starting shared preferences migration from legacy to RevenueCat-specific preferences");
            case 11:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" Finished shared preferences migration from legacy to RevenueCat-specific preferences");
            default:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" No subscriber attributes to synchronize.");
        }
    }
}
