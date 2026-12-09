package defpackage;

import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class jq4 extends t {
    public final String v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jq4(String str) {
        super("/v1/subscribers/%s", "get_customer", null);
        str.getClass();
        this.v = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof jq4) && e77.i(this.v, ((jq4) obj).v);
    }

    @Override // defpackage.t
    public final String f(boolean z) {
        return String.format((String) this.q, Arrays.copyOf(new Object[]{Uri.encode(this.v)}, 1));
    }

    public final int hashCode() {
        return this.v.hashCode();
    }

    public final String toString() {
        return tb2.p(new StringBuilder("GetCustomerInfo(userId="), this.v, ')');
    }
}
