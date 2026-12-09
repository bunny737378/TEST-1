package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class v11 {
    public final List a;
    public final boolean b;

    public v11(List list, boolean z) {
        this.a = list;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v11)) {
            return false;
        }
        v11 v11Var = (v11) obj;
        return this.a.equals(v11Var.a) && this.b == v11Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackgroundAwareCallbackCacheKey(cacheKey=");
        sb.append(this.a);
        sb.append(", appInBackground=");
        return bvc.l(sb, this.b, ')');
    }
}
