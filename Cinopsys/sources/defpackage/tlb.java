package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class tlb {
    public static final slb Companion = new slb();
    public static final zj7[] b = {e77.H(ip7.t, new ngb(12))};
    public final List a;

    public /* synthetic */ tlb(int i, List list) {
        if ((i & 1) == 0) {
            this.a = mp4.q;
        } else {
            this.a = list;
        }
    }

    public final List a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof tlb) && e77.i(this.a, ((tlb) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return bvc.i("PlexSearchResults(searchResult=", ")", this.a);
    }
}
