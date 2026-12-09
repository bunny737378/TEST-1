package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class a7d {
    public static final z6d Companion = new z6d();
    public static final zj7[] c = {null, e77.H(ip7.t, new noc(19))};
    public final Integer a;
    public final List b;

    public /* synthetic */ a7d(int i, Integer num, List list) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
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
        if (!(obj instanceof a7d)) {
            return false;
        }
        a7d a7dVar = (a7d) obj;
        return e77.i(this.a, a7dVar.a) && e77.i(this.b, a7dVar.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List list = this.b;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "ReorderListItemsResponse(updated=" + this.a + ", skippedIds=" + this.b + ")";
    }
}
