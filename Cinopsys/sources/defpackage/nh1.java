package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nh1 extends ph1 {
    public final String a;
    public final boolean b;

    public nh1(String str, boolean z) {
        str.getClass();
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nh1)) {
            return false;
        }
        nh1 nh1Var = (nh1) obj;
        return e77.i(this.a, nh1Var.a) && this.b == nh1Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "PurchaseSuccess(productId=" + this.a + ", isSubscription=" + this.b + ")";
    }
}
