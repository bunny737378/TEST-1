package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class n3k {
    public static final m3k Companion = new m3k();
    public static final zj7[] b = {e77.H(ip7.t, new o2k((byte) 4))};
    public final List a;

    public /* synthetic */ n3k(int i, List list) {
        if (1 == (i & 1)) {
            this.a = list;
        } else {
            n7b.c0(i, 1, l3k.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n3k) && e77.i(this.a, ((n3k) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return bvc.i("WetrakrTracklogIds(ids=", ")", this.a);
    }

    public n3k(List list) {
        this.a = list;
    }
}
