package defpackage;

import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class iq4 extends t {
    public final String v;
    public final String w;

    public iq4(String str, String str2) {
        super("/v1/receipts/amazon/%s/%s", "get_amazon_receipt", null);
        this.v = str;
        this.w = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iq4)) {
            return false;
        }
        iq4 iq4Var = (iq4) obj;
        return this.v.equals(iq4Var.v) && this.w.equals(iq4Var.w);
    }

    @Override // defpackage.t
    public final String f(boolean z) {
        return String.format((String) this.q, Arrays.copyOf(new Object[]{Uri.encode(this.v), this.w}, 2));
    }

    public final int hashCode() {
        return this.w.hashCode() + (this.v.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GetAmazonReceipt(userId=");
        sb.append(this.v);
        sb.append(", receiptId=");
        return tb2.p(sb, this.w, ')');
    }
}
