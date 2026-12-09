package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class jcf {
    public static final icf Companion = new icf();
    public static final zj7[] c;
    public final List a;
    public final List b;

    static {
        b4f b4fVar = new b4f((byte) 15);
        ip7 ip7Var = ip7.t;
        c = new zj7[]{e77.H(ip7Var, b4fVar), e77.H(ip7Var, new b4f((byte) 16))};
    }

    public /* synthetic */ jcf(int i, List list, List list2) {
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
        if (!(obj instanceof jcf)) {
            return false;
        }
        jcf jcfVar = (jcf) obj;
        return e77.i(this.a, jcfVar.a) && e77.i(this.b, jcfVar.b);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List list2 = this.b;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        return "SimklListItemsRequest(movies=" + this.a + ", shows=" + this.b + ")";
    }

    public jcf(ArrayList arrayList, ArrayList arrayList2) {
        this.a = arrayList;
        this.b = arrayList2;
    }
}
