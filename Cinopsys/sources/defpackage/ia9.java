package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ia9 {
    public static final ha9 Companion = new ha9();
    public static final zj7[] e;
    public final List a;
    public final List b;
    public final List c;
    public final List d;

    static {
        d79 d79Var = new d79((byte) 10);
        ip7 ip7Var = ip7.t;
        e = new zj7[]{e77.H(ip7Var, d79Var), e77.H(ip7Var, new d79((byte) 11)), e77.H(ip7Var, new d79((byte) 12)), e77.H(ip7Var, new d79((byte) 13))};
    }

    public /* synthetic */ ia9(int i, List list, List list2, List list3, List list4) {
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
    }

    public final ArrayList a() {
        List list = mp4.q;
        List list2 = this.a;
        if (list2 == null) {
            list2 = list;
        }
        List list3 = this.b;
        if (list3 == null) {
            list3 = list;
        }
        ArrayList arrayListF1 = ql2.f1(list2, list3);
        List list4 = this.c;
        if (list4 == null) {
            list4 = list;
        }
        ArrayList arrayListF2 = ql2.f1(arrayListF1, list4);
        List list5 = this.d;
        if (list5 != null) {
            list = list5;
        }
        return ql2.f1(arrayListF2, list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ia9)) {
            return false;
        }
        ia9 ia9Var = (ia9) obj;
        return e77.i(this.a, ia9Var.a) && e77.i(this.b, ia9Var.b) && e77.i(this.c, ia9Var.c) && e77.i(this.d, ia9Var.d);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List list2 = this.b;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List list3 = this.c;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List list4 = this.d;
        return iHashCode3 + (list4 != null ? list4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbK = ee6.k("MdblistWriteNotFound(movies=", ", shows=", ", seasons=", this.a, this.b);
        sbK.append(this.c);
        sbK.append(", episodes=");
        sbK.append(this.d);
        sbK.append(")");
        return sbK.toString();
    }
}
