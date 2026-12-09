package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ojh {
    public static final njh Companion = new njh();
    public static final zj7[] b = {e77.H(ip7.t, new bdh(26))};
    public final List a;

    public /* synthetic */ ojh(int i, List list) {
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
        return (obj instanceof ojh) && e77.i(this.a, ((ojh) obj).a);
    }

    public final int hashCode() {
        List list = this.a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        return bvc.i("TmdbKeywordsResponse(keywords=", ")", this.a);
    }
}
