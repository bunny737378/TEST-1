package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class tfh {
    public static final sfh Companion = new sfh();
    public static final zj7[] c = {null, e77.H(ip7.t, new bdh(12))};
    public final String a;
    public final List b;

    public /* synthetic */ tfh(int i, String str, List list) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, rfh.a.e());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tfh)) {
            return false;
        }
        tfh tfhVar = (tfh) obj;
        return e77.i(this.a, tfhVar.a) && e77.i(this.b, tfhVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        List list = this.b;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        return "TmdbCountryReleaseDates(iso31661=" + this.a + ", releaseDates=" + this.b + ")";
    }
}
