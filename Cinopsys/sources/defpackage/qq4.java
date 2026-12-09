package defpackage;

import android.net.Uri;
import java.util.Arrays;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class qq4 extends t {
    public final String v;
    public final Set w;

    public qq4(String str, Set set) {
        super("/rcbilling/v1/subscribers/%s/products?id=%s", "web_billing_get_products", null);
        this.v = str;
        this.w = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qq4)) {
            return false;
        }
        qq4 qq4Var = (qq4) obj;
        return this.v.equals(qq4Var.v) && this.w.equals(qq4Var.w);
    }

    @Override // defpackage.t
    public final String f(boolean z) {
        return String.format((String) this.q, Arrays.copyOf(new Object[]{Uri.encode(this.v), ql2.R0(this.w, "&id=", null, null, new d24((byte) 22), 30)}, 2));
    }

    public final int hashCode() {
        return this.w.hashCode() + (this.v.hashCode() * 31);
    }

    public final String toString() {
        return "WebBillingGetProducts(userId=" + this.v + ", productIds=" + this.w + ')';
    }
}
