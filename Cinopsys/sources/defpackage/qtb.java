package defpackage;

import com.amazon.device.iap.model.ProductType;

/* JADX INFO: loaded from: classes3.dex */
public abstract class qtb {
    public static final ntb a(ProductType productType) {
        int i = ptb.a[productType.ordinal()];
        if (i == 1) {
            return ntb.INAPP;
        }
        if (i == 2) {
            return ntb.INAPP;
        }
        if (i == 3) {
            return ntb.SUBS;
        }
        qp3.c();
        return null;
    }
}
