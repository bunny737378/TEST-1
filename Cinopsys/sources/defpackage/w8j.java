package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class w8j {
    public static final v8j Companion = new v8j();
    public static final zj7[] b = {e77.H(ip7.t, new avi(11))};
    public final List a;

    public /* synthetic */ w8j(int i, List list) {
        if (1 == (i & 1)) {
            this.a = list;
        } else {
            n7b.c0(i, 1, u8j.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w8j) && e77.i(this.a, ((w8j) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "WebBillingProductsResponse(productDetails=" + this.a + ')';
    }
}
