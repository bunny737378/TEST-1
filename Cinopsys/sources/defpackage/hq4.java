package defpackage;

import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class hq4 extends t {
    public final String v;

    public hq4(String str) {
        super("/v1/subscribers/%s/alias", "alias_users", null);
        this.v = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof hq4) && this.v.equals(((hq4) obj).v);
        }
        return true;
    }

    @Override // defpackage.t
    public final String f(boolean z) {
        return String.format((String) this.q, Arrays.copyOf(new Object[]{Uri.encode(this.v)}, 1));
    }

    public final int hashCode() {
        return this.v.hashCode();
    }

    public final String toString() {
        return tb2.p(new StringBuilder("AliasUsers(userId="), this.v, ')');
    }
}
