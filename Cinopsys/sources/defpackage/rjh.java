package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class rjh {
    public static final qjh Companion = new qjh();
    public static final zj7[] b = {e77.H(ip7.t, new bdh(27))};
    public final List a;

    public /* synthetic */ rjh(int i, List list) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rjh) && e77.i(this.a, ((rjh) obj).a);
    }

    public final int hashCode() {
        List list = this.a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        return bvc.i("TmdbKeywordsResultResponse(results=", ")", this.a);
    }
}
