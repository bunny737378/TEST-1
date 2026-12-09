package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class adj {
    public static final zcj Companion = new zcj();
    public static final zj7[] c;
    public final List a;
    public final List b;

    static {
        avi aviVar = new avi((byte) 17);
        ip7 ip7Var = ip7.t;
        c = new zj7[]{e77.H(ip7Var, aviVar), e77.H(ip7Var, new avi((byte) 18))};
    }

    public /* synthetic */ adj(int i, List list, List list2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = list;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = list2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof adj)) {
            return false;
        }
        adj adjVar = (adj) obj;
        return e77.i(this.a, adjVar.a) && e77.i(this.b, adjVar.b);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List list2 = this.b;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        return "WetrakrCollectionParts(movies=" + this.a + ", shows=" + this.b + ")";
    }
}
