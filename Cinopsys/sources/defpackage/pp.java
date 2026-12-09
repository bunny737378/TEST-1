package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class pp implements gq {
    public final String a;
    public final String b;
    public final zi8 c;

    public pp(String str, String str2) {
        str.getClass();
        this.a = str;
        this.b = str2;
        zi8 zi8Var = new zi8();
        zi8Var.put("product_id", str);
        if (str2 != null) {
            zi8Var.put("source", str2);
        }
        this.c = zi8Var.b();
    }

    @Override // defpackage.gq
    public final Map a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pp)) {
            return false;
        }
        pp ppVar = (pp) obj;
        return e77.i(this.a, ppVar.a) && e77.i(this.b, ppVar.b);
    }

    @Override // defpackage.gq
    public final String getName() {
        return "subscription_purchase_completed";
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return bjb.q("SubscriptionPurchaseCompleted(productId=", this.a, ", source=", this.b, ")");
    }
}
