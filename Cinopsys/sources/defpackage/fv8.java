package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class fv8 {
    public static final ev8 Companion = new ev8();
    public static final zj7[] c;
    public final List a;
    public final List b;

    static {
        cl8 cl8Var = new cl8((byte) 16);
        ip7 ip7Var = ip7.t;
        c = new zj7[]{e77.H(ip7Var, cl8Var), e77.H(ip7Var, new cl8((byte) 17))};
    }

    public /* synthetic */ fv8(int i, List list, List list2) {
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

    public final boolean a() {
        List list = this.a;
        if (list != null && !list.isEmpty()) {
            return false;
        }
        List list2 = this.b;
        return list2 == null || list2.isEmpty();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fv8)) {
            return false;
        }
        fv8 fv8Var = (fv8) obj;
        return e77.i(this.a, fv8Var.a) && e77.i(this.b, fv8Var.b);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List list2 = this.b;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        return "MdblistListItemsWriteRequest(movies=" + this.a + ", shows=" + this.b + ")";
    }

    public fv8(ArrayList arrayList, ArrayList arrayList2) {
        this.a = arrayList;
        this.b = arrayList2;
    }
}
