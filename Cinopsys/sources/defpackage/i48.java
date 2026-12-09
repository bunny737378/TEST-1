package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class i48 {
    public static final h48 Companion = new h48();
    public static final zj7[] f;
    public final List a;
    public final List b;
    public final List c;
    public final List d;
    public final List e;

    static {
        n08 n08Var = new n08((byte) 6);
        ip7 ip7Var = ip7.t;
        f = new zj7[]{e77.H(ip7Var, n08Var), e77.H(ip7Var, new n08((byte) 7)), e77.H(ip7Var, new n08((byte) 8)), e77.H(ip7Var, new n08((byte) 9)), e77.H(ip7Var, new n08((byte) 10))};
    }

    public /* synthetic */ i48(int i, List list, List list2, List list3, List list4, List list5) {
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
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = list4;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = list5;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i48)) {
            return false;
        }
        i48 i48Var = (i48) obj;
        return e77.i(this.a, i48Var.a) && e77.i(this.b, i48Var.b) && e77.i(this.c, i48Var.c) && e77.i(this.d, i48Var.d) && e77.i(this.e, i48Var.e);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List list2 = this.b;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List list3 = this.c;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List list4 = this.d;
        int iHashCode4 = (iHashCode3 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List list5 = this.e;
        return iHashCode4 + (list5 != null ? list5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbK = ee6.k("ListItemsRequest(movies=", ", shows=", ", seasons=", this.a, this.b);
        b3.y(sbK, this.c, ", episodes=", this.d, ", people=");
        return ee6.i(")", sbK, this.e);
    }

    public i48(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = arrayList3;
        this.d = arrayList4;
        this.e = arrayList5;
    }
}
