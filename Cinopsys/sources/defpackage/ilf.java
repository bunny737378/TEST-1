package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ilf {
    public static final hlf Companion = new hlf();
    public static final zj7[] c;
    public final List a;
    public final List b;

    static {
        b4f b4fVar = new b4f((byte) 24);
        ip7 ip7Var = ip7.t;
        c = new zj7[]{e77.H(ip7Var, b4fVar), e77.H(ip7Var, new b4f((byte) 25))};
    }

    public /* synthetic */ ilf(int i, List list, List list2) {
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
        if (!(obj instanceof ilf)) {
            return false;
        }
        ilf ilfVar = (ilf) obj;
        return e77.i(this.a, ilfVar.a) && e77.i(this.b, ilfVar.b);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List list2 = this.b;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        return "SimklRatingsWriteRequest(shows=" + this.a + ", movies=" + this.b + ")";
    }

    public ilf(ArrayList arrayList, ArrayList arrayList2) {
        this.a = arrayList;
        this.b = arrayList2;
    }
}
