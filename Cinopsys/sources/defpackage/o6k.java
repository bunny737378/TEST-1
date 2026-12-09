package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class o6k {
    public static final n6k Companion = new n6k();
    public static final zj7[] g;
    public final List a;
    public final List b;
    public final List c;
    public final List d;
    public final List e;
    public final Boolean f;

    static {
        o2k o2kVar = new o2k((byte) 7);
        ip7 ip7Var = ip7.t;
        g = new zj7[]{e77.H(ip7Var, o2kVar), e77.H(ip7Var, new o2k((byte) 8)), e77.H(ip7Var, new o2k((byte) 9)), e77.H(ip7Var, new o2k((byte) 10)), e77.H(ip7Var, new o2k((byte) 11)), null};
    }

    public /* synthetic */ o6k(int i, List list, List list2, List list3, List list4, List list5, Boolean bool) {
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
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = bool;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o6k)) {
            return false;
        }
        o6k o6kVar = (o6k) obj;
        return e77.i(this.a, o6kVar.a) && e77.i(this.b, o6kVar.b) && e77.i(this.c, o6kVar.c) && e77.i(this.d, o6kVar.d) && e77.i(this.e, o6kVar.e) && e77.i(this.f, o6kVar.f);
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
        int iHashCode5 = (iHashCode4 + (list5 == null ? 0 : list5.hashCode())) * 31;
        Boolean bool = this.f;
        return iHashCode5 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbK = ee6.k("WetrakrWriteBody(movies=", ", shows=", ", seasons=", this.a, this.b);
        b3.y(sbK, this.c, ", episodes=", this.d, ", people=");
        sbK.append(this.e);
        sbK.append(", allowRewatch=");
        sbK.append(this.f);
        sbK.append(")");
        return sbK.toString();
    }

    public o6k(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, ArrayList arrayList5, Boolean bool, int i) {
        arrayList3 = (i & 4) != 0 ? null : arrayList3;
        arrayList4 = (i & 8) != 0 ? null : arrayList4;
        arrayList5 = (i & 16) != 0 ? null : arrayList5;
        bool = (i & 32) != 0 ? null : bool;
        this.a = arrayList;
        this.b = arrayList2;
        this.c = arrayList3;
        this.d = arrayList4;
        this.e = arrayList5;
        this.f = bool;
    }
}
