package defpackage;

import com.amazon.device.iap.model.Product;

/* JADX INFO: loaded from: classes3.dex */
public final class pag implements et5 {
    public final /* synthetic */ qe8 q;
    public final /* synthetic */ Product t;

    public pag(qe8 qe8Var, Product product) {
        this.q = qe8Var;
        this.t = product;
    }

    @Override // defpackage.et5
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String b() {
        StringBuilder sb = new StringBuilder(ql2.R0(this.q.a(), "", null, null, null, 62));
        sb.append(' ');
        return tb2.r(new Object[]{this.t.getSku()}, 1, "Product %s is missing a price. This is common if you're trying to load a product SKU instead of a subscription term SKU. Make sure you configure the subscription term SKUs in the RevenueCat dashboard.", sb);
    }
}
