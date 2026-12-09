package defpackage;

import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class kq4 extends t {
    public final String v;

    public kq4(String str) {
        super("/v1/subscribers/%s/offerings", "get_offerings", "/v1/offerings");
        this.v = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof kq4) && this.v.equals(((kq4) obj).v);
        }
        return true;
    }

    @Override // defpackage.t
    public final String f(boolean z) {
        String str;
        return (!z || (str = (String) this.u) == null) ? String.format((String) this.q, Arrays.copyOf(new Object[]{Uri.encode(this.v)}, 1)) : str;
    }

    public final int hashCode() {
        return this.v.hashCode();
    }

    public final String toString() {
        return tb2.p(new StringBuilder("GetOfferings(userId="), this.v, ')');
    }
}
