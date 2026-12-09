package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class xnb {
    public static final wnb Companion = new wnb();
    public static final zj7[] f;
    public final List a;
    public final List b;
    public final List c;
    public final List d;
    public final List e;

    static {
        ngb ngbVar = new ngb((byte) 13);
        ip7 ip7Var = ip7.t;
        f = new zj7[]{e77.H(ip7Var, ngbVar), e77.H(ip7Var, new ngb((byte) 14)), e77.H(ip7Var, new ngb((byte) 15)), e77.H(ip7Var, new ngb((byte) 16)), e77.H(ip7Var, new ngb((byte) 17))};
    }

    public /* synthetic */ xnb(int i, List list, List list2, List list3, List list4, List list5) {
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
        if (!(obj instanceof xnb)) {
            return false;
        }
        xnb xnbVar = (xnb) obj;
        return e77.i(this.a, xnbVar.a) && e77.i(this.b, xnbVar.b) && e77.i(this.c, xnbVar.c) && e77.i(this.d, xnbVar.d) && e77.i(this.e, xnbVar.e);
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
        StringBuilder sbK = ee6.k("PostMedia(movies=", ", shows=", ", seasons=", this.a, this.b);
        b3.y(sbK, this.c, ", episodes=", this.d, ", ids=");
        return ee6.i(")", sbK, this.e);
    }

    public xnb(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, int i) {
        arrayList = (i & 1) != 0 ? null : arrayList;
        arrayList2 = (i & 2) != 0 ? null : arrayList2;
        arrayList3 = (i & 16) != 0 ? null : arrayList3;
        this.a = arrayList;
        this.b = arrayList2;
        this.c = null;
        this.d = null;
        this.e = arrayList3;
    }
}
