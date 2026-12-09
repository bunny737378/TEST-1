package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class yd6 {
    public static final xd6 Companion = new xd6();
    public static final zj7[] d;
    public final List a;
    public final List b;
    public final List c;

    static {
        rm5 rm5Var = new rm5((byte) 6);
        ip7 ip7Var = ip7.t;
        d = new zj7[]{e77.H(ip7Var, rm5Var), e77.H(ip7Var, new rm5((byte) 7)), e77.H(ip7Var, new rm5((byte) 8))};
    }

    public /* synthetic */ yd6(int i, List list, List list2, List list3) {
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
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = list3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yd6)) {
            return false;
        }
        yd6 yd6Var = (yd6) obj;
        return e77.i(this.a, yd6Var.a) && e77.i(this.b, yd6Var.b) && e77.i(this.c, yd6Var.c);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List list2 = this.b;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List list3 = this.c;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    public final String toString() {
        return ee6.i(")", ee6.k("HiddenItemsRequest(movies=", ", shows=", ", seasons=", this.a, this.b), this.c);
    }

    public yd6(ArrayList arrayList, ArrayList arrayList2) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = null;
    }
}
